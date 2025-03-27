"""
Este módulo cria um aplicativo Streamlit que exibe um mapa interativo com "Homebases".
Utiliza a biblioteca folium para criar o mapa e streamlit_folium para integrá-lo na interface.
"""

import streamlit as st
import folium
from streamlit_folium import st_folium

"""Configura a página do Streamlit para o layout "wide"."""
st.set_page_config(layout="wide")

"""Exibe uma mensagem de sucesso se o botão 'GERAR HOMEBASES' for clicado."""
if st.button("GERAR HOMEBASES"):
    st.success("Homebases geradas com sucesso! (Exemplo)")

"""Cria um mapa centralizado na região de São Paulo, com zoom inicial definido em 12."""
m = folium.Map(location=[-23.55, -46.63], zoom_start=12)

"""Adiciona um marcador ao mapa para representar uma Homebase com tooltip e popup."""
folium.Marker(
    location=[-23.55, -46.63],
    tooltip="Cleiton",
    popup="Rua Abubble"
).add_to(m)

"""Adiciona outro marcador de exemplo com tooltip e popup diferentes."""
folium.Marker(
    location=[-23.56, -46.65],
    tooltip="Exemplo",
    popup="Outro lugar"
).add_to(m)

"""Exibe o mapa interativo no Streamlit com largura de 1200 pixels e altura de 500 pixels."""
st_map = st_folium(m, width=1200, height=500)
