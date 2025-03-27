#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""
Aplicação Streamlit para visualização de alocações em mapas.

Funcionalidades:
    - Configuração de atualização dos dados a cada X minutos.
    - Requisição de dados de alocações de endpoints via API.
    - Processamento e ajuste das coordenadas para visualização.
    - Geração de um mapa interativo utilizando Folium, com marcações coloridas 
      para diferenciar alocações.
    - Exibição dos mapas com os algoritmos "Hungarian Algorithm" e "Gale-Shapley",
      juntamente com o custo total de cada alocação.
    - Botão para recarregar os dados e limpar o cache de cores.

Requisitos:
    - streamlit
    - folium
    - requests
    - streamlit_folium
    - random
"""

import streamlit as st
import folium
import requests
import random
from streamlit_folium import st_folium

# Configuração da página para layout "wide"
st.set_page_config(layout="wide")

# URL base da API
url = 'http://localhost:8080'

# Seletor para definir o tempo de atualização (em minutos)
refresh_time = st.selectbox(
    "Atualizar alocações a cada:",
    options=[1, 5, 10, 30],
    format_func=lambda x: f"{x} minuto(s)"
)

@st.cache_data(ttl=refresh_time * 60)
def get_allocations(endpoint):
    """
    Busca as alocações do endpoint especificado e ajusta as coordenadas.

    Requisições são armazenadas em cache por um período definido pelo refresh_time.
    
    Parameters:
        endpoint (str): Endpoint da API para buscar as alocações (ex: "hungarian-algorithm").
    
    Returns:
        list: Lista de alocações, onde cada alocação contém dados de localização e custo.
    """
    response = requests.get(f"{url}/allocations/{endpoint}")
    if response.status_code != 200:
        st.error(f"Erro ao buscar dados: {response.status_code}")
        return []
    
    allocations = response.json()
    
    # Ajusta as coordenadas, dividindo por 10^6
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
    Calcula o custo total das alocações.

    Parameters:
        allocations (list): Lista de dicionários de alocação.
    
    Returns:
        float: Soma dos custos de todas as alocações.
    """
    return sum(alloc.get("cost", 0) for alloc in allocations)

def get_color_map(allocations):
    """
    Cria ou atualiza um mapeamento de cores para cada alocação com base na latitude do trabalhador.

    Utiliza st.session_state para persistir as cores atribuídas entre as chamadas.
    
    Parameters:
        allocations (list): Lista de alocações.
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
            # Atribui uma cor da lista cíclicamente
            st.session_state.color_map[key] = colors[len(st.session_state.color_map) % len(colors)]

def plot_map(allocations):
    """
    Gera um mapa Folium com marcações para as localizações do trabalhador e da nota.

    As marcações são coloridas de acordo com o mapeamento de cores definido.
    
    Parameters:
        allocations (list): Lista de alocações contendo coordenadas e custo.
    
    Returns:
        folium.Map: Mapa interativo com as marcações adicionadas.
    """
    # Cria um mapa centralizado em uma localização padrão
    m = folium.Map(location=[-23.571257, -46.637728], zoom_start=10)

    # Garante que o mapeamento de cores esteja atualizado
    get_color_map(allocations)

    for alloc in allocations:
        pair_color = st.session_state.color_map[alloc["workerLocation"]["latitude"]]

        # Marca a localização do trabalhador
        folium.Marker(
            [alloc["workerLocation"]["latitude"], alloc["workerLocation"]["longitude"]],
            popup=f"Trabalhador<br>Custo: {alloc.get('cost', 0)}",
            icon=folium.Icon(color=pair_color, icon="user")
        ).add_to(m)

        # Marca a localização da nota
        folium.Marker(
            [alloc["noteLocation"]["latitude"], alloc["noteLocation"]["longitude"]],
            popup=f"Nota<br>Custo: {alloc.get('cost', 0)}",
            icon=folium.Icon(color=pair_color, icon="info-sign")
        ).add_to(m)

    return m

# Botão para recarregar os dados imediatamente, limpando o cache e o mapeamento de cores
if st.button("🔄 Recarregar Agora"):
    get_allocations.clear()
    st.session_state.color_map = {}

st.title("Mapa de Alocações")

# Busca as alocações para os dois algoritmos
allocations_hungarian = get_allocations("hungarian-algorithm")
allocations_gale_shapley = get_allocations("gale-shapley")

# Calcula o custo total para cada conjunto de alocações
cost_hungarian = get_total_cost(allocations_hungarian)
cost_gale_shapley = get_total_cost(allocations_gale_shapley)

# Cria duas colunas para exibir os mapas lado a lado
col1, col2 = st.columns(2)

with col1:
    st.header(f"Hungarian Algorithm - Custo Total: {cost_hungarian}")
    map1 = plot_map(allocations_hungarian)
    st_folium(map1, width=725, zoom=11)

with col2:
    st.header(f"Gale-Shapley - Custo Total: {cost_gale_shapley}")
    map2 = plot_map(allocations_gale_shapley)
    st_folium(map2, width=725, zoom=11)
