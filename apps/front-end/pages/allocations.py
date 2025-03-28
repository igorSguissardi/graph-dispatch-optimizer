import streamlit as st
import folium
import requests
import random
from streamlit_folium import st_folium

st.set_page_config(layout="wide")

url = 'http://localhost:8080'


refresh_time = st.selectbox(
    "Atualizar alocações a cada:",
    options=[1, 5, 10, 30],  
    format_func=lambda x: f"{x} minuto(s)"
)

@st.cache_data(ttl=refresh_time * 60)  
def get_allocations(endpoint):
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
    return sum(alloc.get("cost", 0) for alloc in allocations)

def get_color_map(allocations):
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
            st.session_state.color_map[key] = colors[len(st.session_state.color_map) % len(colors)]

def plot_map(allocations):
    m = folium.Map(location=[-23.571257, -46.637728], zoom_start=10)

    get_color_map(allocations)  

    for alloc in allocations:
        pair_color = st.session_state.color_map[alloc["workerLocation"]["latitude"]]

        folium.Marker(
            [alloc["workerLocation"]["latitude"], alloc["workerLocation"]["longitude"]],
            popup=f"Trabalhador<br>Custo: {alloc.get('cost', 0)}",
            icon=folium.Icon(color=pair_color, icon="user")
        ).add_to(m)

        folium.Marker(
            [alloc["noteLocation"]["latitude"], alloc["noteLocation"]["longitude"]],
            popup=f"Nota<br>Custo: {alloc.get('cost', 0)}",
            icon=folium.Icon(color=pair_color, icon="info-sign")
        ).add_to(m)

    return m


if st.button("🔄 Recarregar Agora"):
    get_allocations.clear()  
    st.session_state.color_map = {}  

st.title("Mapa de Alocações")


allocations_hungarian = get_allocations("hungarian-algorithm")
allocations_gale_shapley = get_allocations("gale-shapley")

cost_hungarian = get_total_cost(allocations_hungarian)
cost_gale_shapley = get_total_cost(allocations_gale_shapley)

col1, col2 = st.columns(2)

with col1:
    st.header(f"Hungarian Algorithm - Custo Total: {cost_hungarian}")
    map1 = plot_map(allocations_hungarian)
    st_folium(map1, width=725, zoom=11)

with col2:
    st.header(f"Gale-Shapley - Custo Total: {cost_gale_shapley}")
    map2 = plot_map(allocations_gale_shapley)
    st_folium(map2, width=725, zoom=11)
