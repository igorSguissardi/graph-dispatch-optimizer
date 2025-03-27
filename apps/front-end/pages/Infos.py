"""
Aplicação Streamlit para visualização de dados e gráficos customizados.

Este script configura a interface do usuário com um fundo gradiente, 
definindo estilos customizados para diversos elementos da página. 
Exibe informações relacionadas a zonas, gasistas e chamados, 
além de gráficos para visualização de chamados por zona e em andamento.

Requisitos:
    - streamlit
    - pandas
    - numpy
    - matplotlib
    - folium (não utilizado neste script, mas pode ser parte de outros módulos)
"""

import streamlit as st
import pandas as pd
import numpy as np
import matplotlib.pyplot as plt
from matplotlib.colors import LinearSegmentedColormap

# Configuração da página do Streamlit para layout "wide"
st.set_page_config(layout="wide")

# Aplicação de CSS customizado para a interface do Streamlit
st.markdown("""
<style>
            
    /* Remove fundo do cabeçalho do Streamlit */
    [data-testid="stHeader"] {
        background: none !important;
    }
            
    /* Main background with gradient */
    .stApp {
        background: linear-gradient(117deg, #004B87 -6.26%, #001221 171.2%);
    }
    
    /* Remove default Streamlit padding and margins */
    .appview-container .main .block-container {
        padding: 1rem;
        max-width: 100%;
    }
    #MainMenu, footer, header {display: none;}
    
    /* Typography for section titles */
    .section-title {
        color: white;
        font-size: 22px;
        font-weight: bold;
        letter-spacing: 1px;
        margin: 20px 0 10px 0;
        text-align: center;
    }
    
    /* Card styles */
    .card-container {
        background-color: rgba(214, 224, 241, 0.3);
        border-radius: 12px;
        padding: 10px;
        margin-bottom: 15px;
        height: auto;
    }
    
    /* Dropdown menu (caso utilizado em outros blocos) */
    .dropdown {
        background-color: #022132;
        color: white;
        padding: 8px 15px;
        border-radius: 6px;
        margin: 5px 0;
        font-weight: bold;
        text-align: center;
        position: relative;
    }
    
    /* Inner white panel */
    .inner-panel {
        background-color: #F8F9FA;
        border-radius: 8px;
        padding: 10px;
        margin-top: 10px;
    }
    
    /* Status label */
    .status-label {
        text-align: center;
        font-weight: bold;
        margin-bottom: 10px;
        color: #022132;
    }
    
    /* Time indicators */
    .time-box {
        border-radius: 10px;
        padding: 8px 10px;
        text-align: center;
        font-weight: bold;
        width: 80px;
        margin: 0 auto;
    }
    .red-time {
        background-color: #82213A;
        color: white;
    }
    .green-time {
        background-color: #7EE954;
        color: black;
    }
    
    /* Progress bar */
    .progress-container {
        display: flex;
        height: 30px;
        border-radius: 15px;
        overflow: hidden;
        margin: 15px 0;
    }
    .progress-green {
        background-color: #7EE954;
        color: black;
        display: flex;
        align-items: center;
        justify-content: center;
        font-weight: bold;
    }
    .progress-red {
        background-color: #82213A;
        color: white;
        display: flex;
        align-items: center;
        justify-content: center;
        font-weight: bold;
    }
    
    /* Status indicators with dots */
    .status-group {
        display: flex;
        margin: 10px 0;
    }
    .status-item {
        display: flex;
        align-items: center;
        margin-right: 20px;
    }
    .status-dot {
        width: 16px;
        height: 16px;
        border-radius: 50%;
        margin-right: 8px;
        display: inline-block;
    }
    .green-dot {
        background-color: #7EE954;
    }
    .red-dot {
        background-color: #82213A;
    }
    
    /* Chart panel */
    .chart-panel {
        background-color: #F8F9FA;
        border-radius: 8px;
        padding: 10px;
        height: 280px;
        margin-top: 10px;
    }
</style>
""", unsafe_allow_html=True)

# Dados de exemplo para as zonas, contendo tempos de "vazamento" e "falta" de gás
data_zonas = {
    "Zona 01": {"vazamento": "3h 46m", "falta": "3h 45m"},
    "Zona 02": {"vazamento": "2h 30m", "falta": "2h 15m"},
    "Zona 03": {"vazamento": "4h 10m", "falta": "4h 05m"}
}

def parse_time_string(time_str):
    """
    Converte uma string de tempo (ex: '3h 46m') em minutos.
    
    Parameters:
        time_str (str): String com o formato '<horas>h <minutos>m'.
        
    Returns:
        int: Tempo total em minutos.
    """
    parts = time_str.split()
    hours = int(parts[0].replace('h', ''))
    minutes = int(parts[1].replace('m', ''))
    return hours * 60 + minutes

def minutes_to_time_str(total_minutes):
    """
    Converte um tempo em minutos para uma string no formato '<horas>h <minutos>m'.
    
    Parameters:
        total_minutes (int): Tempo total em minutos.
        
    Returns:
        str: Tempo formatado.
    """
    h = total_minutes // 60
    m = total_minutes % 60
    return f"{h}h {m}m"

def calcular_media_geral(data_zonas):
    """
    Calcula a média geral dos tempos de vazamento e falta de gás entre as zonas.
    
    Parameters:
        data_zonas (dict): Dicionário contendo os tempos de 'vazamento' e 'falta' para cada zona.
        
    Returns:
        tuple: Duas strings representando a média de vazamento e de falta de gás, respectivamente.
    """
    total_vazamento = 0
    total_falta = 0
    n = len(data_zonas)
    for valores in data_zonas.values():
        total_vazamento += parse_time_string(valores["vazamento"])
        total_falta += parse_time_string(valores["falta"])
    media_vazamento_min = total_vazamento // n
    media_falta_min = total_falta // n
    return minutes_to_time_str(media_vazamento_min), minutes_to_time_str(media_falta_min)

# Criação de três colunas para organizar os blocos de informações na interface
col1, col2, col3 = st.columns(3)

# Bloco "TAE ESPECÍFICO"
with col1:
    st.markdown('<div class="section-title">TAE ESPECÍFICO</div>', unsafe_allow_html=True)
    st.markdown('<div class="card-container">', unsafe_allow_html=True)
    
    # Seletor para escolher a zona desejada
    zona_selecionada = st.selectbox(
        "",
        list(data_zonas.keys()),
        key="tae_especifico_zona",
        label_visibility="collapsed"
    )
    
    # Recupera os tempos de vazamento e falta da zona selecionada
    tempo_vazamento = data_zonas[zona_selecionada]["vazamento"]
    tempo_falta = data_zonas[zona_selecionada]["falta"]
    
    # Cria duas colunas para exibir os tempos de vazamento e falta separadamente
    col1_1, col1_2 = st.columns(2)
    with col1_1:
        st.markdown(f"""
            <div class="inner-panel">
                <div class="status-label">VAZAMENTO</div>
                <div class="time-box red-time">{tempo_vazamento}</div>
            </div>
        """, unsafe_allow_html=True)
    with col1_2:
        st.markdown(f"""
            <div class="inner-panel">
                <div class="status-label">FALTA DE GÁS</div>
                <div class="time-box green-time">{tempo_falta}</div>
            </div>
        """, unsafe_allow_html=True)
    
    st.markdown('</div>', unsafe_allow_html=True)

# Bloco "GASISTAS"
with col2:
    st.markdown('<div class="section-title">GASISTAS</div>', unsafe_allow_html=True)
    st.markdown('<div class="card-container">', unsafe_allow_html=True)
    
    # Dropdown de seleção (simulado) para todas as zonas
    st.markdown('<div class="dropdown">Todas as zonas ▼</div>', unsafe_allow_html=True)
    
    # Exibe uma barra de progresso dividida em "Em atendimento" e "Ocupados"
    st.markdown("""
        <div class="progress-container">
            <div class="progress-green" style="width: 75%;">30</div>
            <div class="progress-red" style="width: 25%;">10</div>
        </div>
        
        <div class="status-group">
            <div class="status-item">
                <div class="status-dot green-dot"></div>
                <span>Livres</span>
            </div>
            <div class="status-item">
                <div class="status-dot red-dot"></div>
                <span>Ocupados</span>
            </div>
        </div>
    """, unsafe_allow_html=True)
    
    st.markdown('</div>', unsafe_allow_html=True)

# Bloco "TAE GERAL"
media_vazamento_str, media_falta_str = calcular_media_geral(data_zonas)
with col3:
    st.markdown('<div class="section-title">TAE GERAL</div>', unsafe_allow_html=True)
    st.markdown('<div class="card-container">', unsafe_allow_html=True)
    
    # Cria duas colunas para exibir as médias de vazamento e falta
    col3_1, col3_2 = st.columns(2)
    with col3_1:
        st.markdown(f"""
            <div class="inner-panel">
                <div class="status-label">VAZAMENTO</div>
                <div class="time-box red-time">{media_vazamento_str}</div>
            </div>
        """, unsafe_allow_html=True)
    with col3_2:
        st.markdown(f"""
            <div class="inner-panel">
                <div class="status-label">FALTA DE GÁS</div>
                <div class="time-box green-time">{media_falta_str}</div>
            </div>
        """, unsafe_allow_html=True)
    
    st.markdown('</div>', unsafe_allow_html=True)

# Criação de duas colunas para os gráficos
chart_col1, chart_col2 = st.columns(2)

# Bloco "CHAMADOS POR ZONA"
with chart_col1:
    st.markdown('<div class="section-title">CHAMADOS POR ZONA</div>', unsafe_allow_html=True)
    st.markdown('<div class="card-container">', unsafe_allow_html=True)
    
    # Define os dados para o gráfico de barras
    labels = ['Total', '01', '02', '03']
    values = [80, 20, 30, 30]
    
    # Cria a figura e o eixo do gráfico utilizando matplotlib
    fig, ax = plt.subplots(figsize=(10, 5))
    fig.patch.set_facecolor('#F8F9FA')
    ax.set_facecolor('#F8F9FA')
    
    # Plota o gráfico de barras
    bars = ax.bar(labels, values, color='#006AA7', width=0.5)
    for bar in bars:
        height = bar.get_height()
        ax.text(bar.get_x() + bar.get_width()/2., height + 1,
                f'{int(height)}', ha='center', va='bottom', color='black')
    
    ax.set_ylabel('Número de Chamados', fontsize=10)
    ax.set_ylim(0, max(values) * 1.2)
    ax.spines['top'].set_visible(False)
    ax.spines['right'].set_visible(False)
    ax.tick_params(axis='x', colors='black')
    ax.tick_params(axis='y', colors='black')
    ax.grid(False)
    plt.tight_layout()
    
    # Exibe o gráfico no Streamlit
    st.pyplot(fig)
    st.markdown('</div>', unsafe_allow_html=True)

# Bloco "CHAMADOS EM ANDAMENTO"
with chart_col2:
    st.markdown('<div class="section-title">CHAMADOS EM ANDAMENTO</div>', unsafe_allow_html=True)
    st.markdown('<div class="card-container">', unsafe_allow_html=True)
    
    # Cria o gráfico de barras agrupadas para chamados em andamento
    fig, ax = plt.subplots(figsize=(10, 5))
    fig.patch.set_facecolor('#F8F9FA')
    ax.set_facecolor('#F8F9FA')
    
    categories = ['Total', 'Falta de gás', 'Vazamento']
    em_atendimento = [50, 30, 20]  
    pendentes = [40, 30, 10]      
    x = np.arange(len(categories))
    width = 0.35
    
    # Plota as barras para "Em atendimento" e "Pendentes"
    bars1 = ax.bar(x - width/2, em_atendimento, width, label='Em atendimento', color='#7EE954')
    bars2 = ax.bar(x + width/2, pendentes, width, label='Pendentes', color='#82213A')
    
    for bars in [bars1, bars2]:
        for bar in bars:
            height = bar.get_height()
            ax.text(bar.get_x() + bar.get_width()/2., height + 1,
                    f'{int(height)}', ha='center', va='bottom', color='black')
    
    ax.set_xticks(x)
    ax.set_xticklabels(categories)
    ax.set_ylabel('Número de Chamados', fontsize=10)
    ax.set_ylim(0, max(max(em_atendimento), max(pendentes)) * 1.2)
    ax.spines['top'].set_visible(False)
    ax.spines['right'].set_visible(False)
    ax.legend(loc='upper right')
    ax.tick_params(axis='x', colors='black')
    ax.tick_params(axis='y', colors='black')
    ax.grid(False)
    plt.tight_layout()
    
    # Exibe o gráfico no Streamlit
    st.pyplot(fig)
    
    # Exibe a legenda customizada para os status dos chamados
    st.markdown("""
        <div class="status-group">
            <div class="status-item">
                <div class="status-dot red-dot"></div>
                <span>Pendentes</span>
            </div>
            <div class="status-item">
                <div class="status-dot green-dot"></div>
                <span>Em atendimento</span>
            </div>
        </div>
    """, unsafe_allow_html=True)
    
    st.markdown('</div>', unsafe_allow_html=True)
