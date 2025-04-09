"""
Módulo de visualização de alocações via Streamlit e Folium.

Este módulo recupera dados de alocações de dois endpoints diferentes (Hungarian e Gale-Shapley) e
exibe-os em mapas interativos. Utiliza a biblioteca Streamlit para a interface web e Folium para a criação
dos mapas. Os dados das alocações são obtidos através de requisições HTTP e os marcadores nos mapas são
personalizados com base em uma paleta de cores definida aleatoriamente.
"""

import streamlit as st
import folium
import requests
import random
from streamlit_folium import st_folium

# Configuração da página Streamlit para layout widescreen
st.set_page_config(layout="wide")

# URL base para as requisições de alocações
url = 'http://localhost:8080'

# Seleção do tempo de atualização das alocações, em minutos.
refresh_time = st.selectbox(
    "Atualizar alocações a cada:",
    options=[1, 5, 10, 30],
    format_func=lambda x: f"{x} minuto(s)"
)

@st.cache_data(ttl=refresh_time * 60)
def get_allocations(endpoint):
    """
    Recupera as alocações do endpoint especificado e ajusta as coordenadas.

    A função faz uma requisição HTTP GET para o endpoint de alocações, processa os dados 
    convertendo as coordenadas de localização (latitude e longitude) dividindo-as por 10^6 e
    retorna a lista de alocações. Caso ocorra algum erro na requisição ou no processamento dos dados,
    uma mensagem de erro é exibida no Streamlit e a função retorna uma lista vazia.

    Parameters:
        endpoint (str): O endpoint específico para o qual as alocações serão recuperadas.

    Returns:
        list: Lista de dicionários representando as alocações, ou uma lista vazia em caso de erro.
    """
    response = requests.get(f"{url}/allocations/{endpoint}")
    if response.status_code != 200:
        st.error(f"Erro ao buscar dados: {response.status_code}")
        return []
    
    allocations = response.json()
    
    for alloc in allocations:
        try:
            alloc["workerLocation"]["latitude"] /= 10**6
            alloc["workerLocation"]["longitude"] /= 10**6
            alloc["noteLocation"]["latitude"] /= 10**6
            alloc["noteLocation"]["longitude"] /= 10**6
        except KeyError:
            st.error("Erro ao processar coordenadas.")
            return []
    
    return allocations

def get_total_cost(allocations):
    """
    Calcula o custo total das alocações fornecidas.

    Esta função percorre a lista de alocações e soma os valores associados à chave "cost".
    Se uma alocação não contiver a chave "cost", é considerado 0.

    Parameters:
        allocations (list): Lista de dicionários de alocações.

    Returns:
        float: Custo total calculado a partir das alocações.
    """
    return sum(alloc.get("cost", 0) for alloc in allocations)

def get_color_map(allocations):
    """
    Cria um mapeamento de cores para as alocações com base na latitude do local de trabalho.

    Se o mapeamento de cores não existir na sessão do Streamlit, a função inicializa-o. 
    Em seguida, embaralha uma lista predefinida de cores e associa cada alocação a uma cor única,
    baseada na latitude do local do trabalhador.

    Parameters:
        allocations (list): Lista de dicionários de alocações.
    """
    if "color_map" not in st.session_state:
        st.session_state.color_map = {}

    colors = [
        "red", "blue", "green", "purple", "darkred", "lightred", 
        "darkblue", "darkgreen", "cadetblue", "darkpurple", "pink", "lightblue"
    ]
    random.shuffle(colors)

    for alloc in allocations:
        key = alloc["workerLocation"]["latitude"]
        if key not in st.session_state.color_map:
            index = len(st.session_state.color_map) % len(colors)
            st.session_state.color_map[key] = colors[index]

def plot_map(allocations):
    """
    Plota um mapa interativo com as alocações utilizando o Folium.

    A função cria um mapa centralizado em uma localização fixa, obtém ou atualiza o mapeamento
    de cores para os trabalhadores e adiciona marcadores para as localizações dos trabalhadores e das notas.
    Cada marcador exibe um popup com informações sobre o tipo (Trabalhador ou Nota) e o custo associado.

    Parameters:
        allocations (list): Lista de dicionários contendo as informações de alocações.

    Returns:
        folium.Map: Objeto do mapa com os marcadores das alocações adicionados.
    """
    # Cria o mapa com localização central fixa e nível de zoom inicial
    m = folium.Map(location=[-23.571257, -46.637728], zoom_start=10)

    get_color_map(allocations)

    for alloc in allocations:
        pair_color = st.session_state.color_map[alloc["workerLocation"]["latitude"]]

        # Adiciona marcador para a localização do trabalhador
        folium.Marker(
            [alloc["workerLocation"]["latitude"], alloc["workerLocation"]["longitude"]],
            popup=f"Trabalhador<br>Custo: {alloc.get('cost', 0)}",
            icon=folium.Icon(color=pair_color, icon="user")
        ).add_to(m)

        # Adiciona marcador para a localização da nota
        folium.Marker(
            [alloc["noteLocation"]["latitude"], alloc["noteLocation"]["longitude"]],
            popup=f"Nota<br>Custo: {alloc.get('cost', 0)}",
            icon=folium.Icon(color=pair_color, icon="info-sign")
        ).add_to(m)

    return m

# Botão para recarregar os dados manualmente.
if st.button("🔄 Recarregar Agora"):
    # Limpa o cache da função get_allocations
    get_allocations.clear()  
    st.session_state.color_map = {}  

# Título principal da aplicação
st.title("Mapa de Alocações")

# Recupera as alocações utilizando os dois algoritmos
allocations_hungarian = get_allocations("hungarian-algorithm")
allocations_gale_shapley = get_allocations("gale-shapley")

# Calcula o custo total para cada conjunto de alocações
cost_hungarian = get_total_cost(allocations_hungarian)
cost_gale_shapley = get_total_cost(allocations_gale_shapley)

# Cria duas colunas para exibir os mapas dos dois algoritmos
col1, col2 = st.columns(2)

with col1:
    st.header(f"Hungarian Algorithm - Custo Total: {cost_hungarian}")
    map1 = plot_map(allocations_hungarian)
    st_folium(map1, width=725, zoom=11)

with col2:
    st.header(f"Gale-Shapley - Custo Total: {cost_gale_shapley}")
    map2 = plot_map(allocations_gale_shapley)
    st_folium(map2, width=725, zoom=11)
