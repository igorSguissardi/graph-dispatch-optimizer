import streamlit as st
import folium
from streamlit_folium import st_folium
import pandas as pd
import os

# Importações para clusterização e geração de homebases
from sklearn.cluster import HDBSCAN, KMeans
from sklearn.neighbors import KNeighborsClassifier

# Configura a página do Streamlit para layout largo
st.set_page_config(layout="wide")

# Função para carregar o CSS global
def carregar_css():
    # Lê o arquivo CSS e aplica no Streamlit
    with open("styles.css", "r") as f:
        css = f.read()
    st.markdown(f"<style>{css}</style>", unsafe_allow_html=True)

# Aplica o CSS
carregar_css()

# Função que gera as homebases e retorna o DataFrame resultante
@st.cache_data(ttl=3600*24)
def gerar_homebases():
    # Lê os dados históricos de um arquivo CSV
    df = pd.read_csv('../data-engineering/data/t_notas_um_ano.csv')
    
    # Remove algumas colunas desnecessárias
    df = df.drop(columns=['Gravidade', 'IDNota', 'DatadaNota', 'DS_RUA', 'CD_ZONA_ATENDIMENTO', '#'])
    st.write("Dados carregados com sucesso.")

    # Filtra os dados para a Região Metropolitana de São Paulo
    df_RMS = df.where(df['Regio'] == 'Região Metropolitana de São Paulo').dropna()
    df_RMS = df_RMS.drop(columns=['Regio'])
    
    # Realiza a clusterização utilizando HDBSCAN
    hdb = HDBSCAN(min_cluster_size=500, min_samples=7)
    hdb.fit(df_RMS)
    df_RMS['cluster'] = hdb.labels_
    st.write("Clusterização com HDBSCAN concluída.")

    # Aplica a filtragem geográfica para garantir que os dados estejam na região correta
    df_RMS = df_RMS[df_RMS['LATITUDE'] < 23.2]
    df_RMS = df_RMS[df_RMS['LONGITUDE'] < -46.1]
    df_RMS = df_RMS[df_RMS['LONGITUDE'] > -47]
    df_RMS = df_RMS[df_RMS['LATITUDE'] > -23.8]
    st.write("Filtragem geográfica aplicada.")

    # Filtra os dados sem ruído (cluster != -1) e com ruído (cluster == -1) e realiza atribuição de ruídos via KNN
    df_RMS_sem_ruido = df_RMS.where(df_RMS['cluster'] != -1).dropna()
    df_RMS_ruido = df_RMS.where(df_RMS['cluster'] == -1).dropna()

    knn = KNeighborsClassifier(n_neighbors=5)
    knn.fit(df_RMS_sem_ruido[['LATITUDE', 'LONGITUDE']], df_RMS_sem_ruido['cluster'])
    df_RMS_ruido['cluster'] = knn.predict(df_RMS_ruido[['LATITUDE', 'LONGITUDE']])
    df_RMS = pd.concat([df_RMS_sem_ruido, df_RMS_ruido])
    st.write("Atribuição de ruídos via KNN concluída.")

    # Calcula a proporção de gasistas por zona (cluster)
    proporcao_clusters = []
    cluster_min = int(df_RMS['cluster'].min())
    cluster_max = int(df_RMS['cluster'].max())
    for i in range(cluster_min, cluster_max):
        proporcao = df_RMS.where(df_RMS['cluster'] == i).dropna().shape[0] / df_RMS.shape[0]
        proporcao_clusters.append(proporcao)
    proporcao_gasistas = [int(round(160 * p)) for p in proporcao_clusters]

    # Gera os centroides (homebases) usando KMeans para cada cluster
    centroides = []
    for cluster in range(cluster_min, cluster_max):
        df_cluster = df_RMS[df_RMS['cluster'] == cluster]
        n_clusters = proporcao_gasistas[cluster - cluster_min]
        if n_clusters < 1:
            n_clusters = 1  # Garante pelo menos um centroide
        kmeans = KMeans(n_clusters=n_clusters, random_state=42)
        kmeans.fit(df_cluster[['LATITUDE', 'LONGITUDE']])
        for centroide in kmeans.cluster_centers_:
            centroides.append({
                'latitude': centroide[0],
                'longitude': centroide[1],
                'zona': cluster
            })

    # Cria um DataFrame com os centroides gerados
    df_homebases = pd.DataFrame(centroides)
    st.write("Homebases geradas com sucesso!")
    return df_homebases

# Interface no Streamlit para exibir o mapa e controlar a geração de homebases
with st.container(key="map_container"):
    st.title("Mapa de Homebases")

    # Função para adicionar marcadores ao mapa
    def add_marker(map_object, loc, nome, homebase):
        icon_path = "assets/marker.png"  # Caminho para o ícone customizado
        custom_icon = folium.CustomIcon(icon_image=icon_path, icon_size=(30, 30))
        folium.Marker(
            location=loc,
            icon=custom_icon,
            tooltip=nome,
            popup=homebase
        ).add_to(map_object)

    # Verifica se as variáveis de estado (markers e df_homebases) já existem no session state
    if "markers" not in st.session_state:
        st.session_state.markers = []

    if "df_homebases" not in st.session_state:
        st.session_state.df_homebases = pd.DataFrame()

    # Criação dos botões de controle: Gerar, Limpar, e Baixar
    gerar, limpar, salvar = st.columns(3)

    # Se o botão "GERAR HOMEBASES" for clicado
    if gerar.button("GERAR HOMEBASES"):
        try:
            # Chama a função para gerar as homebases e armazena no session state
            df_homebases = gerar_homebases()
            st.session_state.df_homebases = df_homebases
            st.success("Homebases geradas com sucesso!")

            # Atualiza os marcadores com os dados do DataFrame gerado
            markers = []
            for i, (_, row) in enumerate(df_homebases.iterrows(), start=1):
                markers.append({
                    "loc": [row["latitude"], row["longitude"]],
                    "nome": f"gasista {i}",
                    "homebase": f"Zona {row['zona']}"
                })
            st.session_state.markers = markers
            st.success("Markers atualizados com os dados do DataFrame!")
        except Exception as e:
            st.error("Erro ao gerar homebases: " + str(e))

    # Se o botão "LIMPAR HOMEBASES" for clicado
    if limpar.button("LIMPAR HOMEBASES"):
        st.session_state.markers = []  # Limpa os marcadores
        st.session_state.df_homebases = pd.DataFrame()  # Limpa os dados das homebases
        st.success("Homebases limpas com sucesso!")

    # Botão de download para salvar os dados das homebases em formato CSV
    salvar.download_button(
        label="BAIXAR HOMEBASES",
        data=st.session_state.df_homebases.to_csv(index=False),
        file_name="homebases.csv",
        mime="text/csv"
    )        

    # Criação do mapa base utilizando Folium, centrado na Região Metropolitana de São Paulo
    m = folium.Map(location=[-23.55, -46.63], zoom_start=10)
    bounds = []

    # Adiciona os marcadores no mapa com base nos dados armazenados
    for marker in st.session_state.markers:
        add_marker(m, marker["loc"], marker["nome"], marker["homebase"])
        bounds.append(marker["loc"])

    # Ajusta a visão do mapa para se ajustar aos marcadores
    if bounds:
        m.fit_bounds(bounds)

    # Exibe o mapa no Streamlit
    st_folium(m, width=0, height=600, use_container_width=True)