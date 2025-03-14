import streamlit as st
import folium
from streamlit_folium import st_folium

# Configurações iniciais de página
st.set_page_config(
    layout="wide",
)

st.markdown("""
<style>
            
    /* Aplica o degradê no fundo do site */
    .stApp {
        background: linear-gradient(117deg, #004B87 -6.26%, #001221 171.2%) !important;
    }
    /* Remove fundo do cabeçalho do Streamlit */
    [data-testid="stHeader"] {
        background: none !important;
    }
</style>
            
""", unsafe_allow_html=True)



# Botão para 'Gerar Homebases'
if st.button("GERAR HOMEBASES"):
    st.success("Homebases geradas com sucesso! (Exemplo)")

# Cria um mapa com Folium
# Ajuste latitude/longitude para sua região de interesse
m = folium.Map(location=[-23.55, -46.63], zoom_start=12)

# Exemplo de marcador com tooltip e popup
folium.Marker(
    location=[-23.55, -46.63],
    tooltip="Cleiton",
    popup="Rua Abubble"
).add_to(m)

# Caso você tenha dados de vários pontos ou bairros,
# pode adicionar múltiplos marcadores ou até polígonos
# Exemplo (mais um marcador):
folium.Marker(
    location=[-23.56, -46.65],
    tooltip="Exemplo",
    popup="Outro lugar"
).add_to(m)

# Exibe o mapa no Streamlit
st_map = st_folium(m, width=700, height=500)
