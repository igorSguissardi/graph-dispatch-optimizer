import streamlit as st
import folium
from streamlit_folium import st_folium

st.set_page_config( layout="wide")

if st.button("GERAR HOMEBASES"):
  st.success("Homebases geradas com sucesso! (Exemplo)")
m = folium.Map(location=[-23.55, -46.63], zoom_start=12)

folium.Marker(
    location=[-23.55, -46.63],
    tooltip="Cleiton",
    popup="Rua Abubble"
).add_to(m)

folium.Marker(
    location=[-23.56, -46.65],
    tooltip="Exemplo",
    popup="Outro lugar"
).add_to(m)

st_map = st_folium(m, width=1200, height=500)
