import streamlit as st
import folium
from streamlit_folium import st_folium
import pandas as pd
import os

# Importações para clusterização e geração de homebases
from sklearn.cluster import HDBSCAN, KMeans
from sklearn.neighbors import KNeighborsClassifier

st.set_page_config(layout="wide")

# Função para carregar o CSS global
def carregar_css():
    with open("styles.css", "r") as f:
        css = f.read()
    st.markdown(f"<style>{css}</style>", unsafe_allow_html=True)

carregar_css()

# Função que gera as homebases e retorna o DataFrame resultante
def gerar_homebases():

    # Lê os dados históricos
    df = pd.read_csv('../data-engineering/data/t_notas_um_ano.csv')
    df = df.drop(columns=['Gravidade', 'IDNota', 'DatadaNota', 'DS_RUA', 'CD_ZONA_ATENDIMENTO', '#'])
    st.write("Dados carregados com sucesso.")

    # Filtra para a Região Metropolitana de São Paulo
    df_RMS = df.where(df['Regio'] == 'Região Metropolitana de São Paulo').dropna()
    df_RMS = df_RMS.drop(columns=['Regio'])

    # Clusterização com HDBSCAN
    hdb = HDBSCAN(min_cluster_size=500, min_samples=7)
    hdb.fit(df_RMS)
    df_RMS['cluster'] = hdb.labels_
    st.write("Clusterização com HDBSCAN concluída.")

    # Filtragem geográfica
    df_RMS = df_RMS[df_RMS['LATITUDE'] < 23.2]
    df_RMS = df_RMS[df_RMS['LONGITUDE'] < -46.1]
    df_RMS = df_RMS[df_RMS['LONGITUDE'] > -47]
    df_RMS = df_RMS[df_RMS['LATITUDE'] > -23.8]
    st.write("Filtragem geográfica aplicada.")

    # Atribuição de pontos de ruído via KNN
    df_RMS_sem_ruido = df_RMS.where(df_RMS['cluster'] != -1).dropna()
    df_RMS_ruido = df_RMS.where(df_RMS['cluster'] == -1).dropna()

    knn = KNeighborsClassifier(n_neighbors=5)
    knn.fit(df_RMS_sem_ruido[['LATITUDE', 'LONGITUDE']], df_RMS_sem_ruido['cluster'])
    df_RMS_ruido['cluster'] = knn.predict(df_RMS_ruido[['LATITUDE', 'LONGITUDE']])
    df_RMS = pd.concat([df_RMS_sem_ruido, df_RMS_ruido])
    st.write("Atribuição de ruídos via KNN concluída.")

    # Cálculo da proporção de gasistas por zona
    proporcao_clusters = []
    cluster_min = int(df_RMS['cluster'].min())
    cluster_max = int(df_RMS['cluster'].max())
    for i in range(cluster_min, cluster_max):
        proporcao = df_RMS.where(df_RMS['cluster'] == i).dropna().shape[0] / df_RMS.shape[0]
        proporcao_clusters.append(proporcao)
    proporcao_gasistas = [int(round(160 * p)) for p in proporcao_clusters]

    # Definição das homebases usando KMeans para cada cluster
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

    df_homebases = pd.DataFrame(centroides)
    st.write("Homebases geradas com sucesso!")
    return df_homebases

with st.container(key="map_container"):
    st.title("🗺️ Mapa de Homebases")

    def add_marker(map_object, loc, nome, homebase):
        icon_path = "assets/marker.png"
        custom_icon = folium.CustomIcon(icon_image=icon_path, icon_size=(30, 30))
        folium.Marker(
            location=loc,
            icon=custom_icon,
            tooltip=nome,
            popup=homebase
        ).add_to(map_object)

    if "markers" not in st.session_state:
        st.session_state.markers = []

    if "df_homebases" not in st.session_state:
        st.session_state.df_homebases = pd.DataFrame()

    gerar, limpar, salvar = st.columns(3)

    if gerar.button("GERAR HOMEBASES"):
        try:
            # Gera as homebases e obtém o DataFrame diretamente
            df_homebases = gerar_homebases()
            st.session_state.df_homebases = df_homebases  # opcional, para uso futuro
            st.success("Homebases geradas com sucesso!")

            # Atualiza os markers com os dados do DataFrame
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

    if limpar.button("LIMPAR HOMEBASES"):
        st.session_state.markers = []
        st.session_state.df_homebases = pd.DataFrame()
        st.success("Homebases limpas com sucesso!")

    salvar.download_button(
        label="BAIXAR HOMEBASES",
        data=st.session_state.df_homebases.to_csv(index=False),
        file_name="homebases.csv",
        mime="text/csv"
    )        

    # Cria o mapa base
    m = folium.Map(location=[-23.55, -46.63], zoom_start=12)
    bounds = []
    for marker in st.session_state.markers:
        add_marker(m, marker["loc"], marker["nome"], marker["homebase"])
        bounds.append(marker["loc"])
    if bounds:
        m.fit_bounds(bounds)
    st_folium(m, width=0, height=600, use_container_width=True)