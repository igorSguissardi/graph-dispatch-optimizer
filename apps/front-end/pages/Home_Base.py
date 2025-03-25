import streamlit as st
import folium
from streamlit_folium import st_folium
import random

st.set_page_config(layout="wide")

# Função para carregar o CSS global
def carregar_css():
    with open("styles.css", "r") as f:
        css = f.read()
    st.markdown(f"<style>{css}</style>", unsafe_allow_html=True)

# Aplica o CSS global
carregar_css()

with st.container(border=False, key="map_container"):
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
        st.session_state.markers = [
            {"loc": [-23.55, -46.63], "nome": "Cleiton", "homebase": "Rua Abubble"},
            {"loc": [-23.56, -46.65], "nome": "Exemplo", "homebase": "Outro lugar"},
        ]

    if st.button("GERAR HOMEBASES"):
        st.session_state.markers = [
            {"loc": [-23.55 + random.uniform(-0.09, 0.09), -46.63 + random.uniform(-0.09, 0.09)], "nome": "gasista 1", "homebase": "rua X"},
            {"loc": [-23.57 + random.uniform(-0.09, 0.09), -46.65 + random.uniform(-0.09, 0.09)], "nome": "gasista 2", "homebase": "rua Y"},
            {"loc": [-23.54 + random.uniform(-0.09, 0.09), -46.62 + random.uniform(-0.09, 0.09)], "nome": "gasista 3", "homebase": "Rua Z"},
        ]
        st.success("Novas homebases geradas com sucesso!")

    m = folium.Map(location=[-23.55, -46.63], zoom_start=12)

    bounds = []
    for marker in st.session_state.markers:
        add_marker(m, marker["loc"], marker["nome"], marker["homebase"])
        bounds.append(marker["loc"]) 

    if bounds:
        m.fit_bounds(bounds)

    st_folium(m, width=0, height=600, use_container_width=True)