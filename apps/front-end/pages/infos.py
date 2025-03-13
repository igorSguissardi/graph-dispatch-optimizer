import streamlit as st
import pandas as pd
import matplotlib.pyplot as plt
import numpy as np


st.set_page_config(
    page_title="GASISTA Dashboard",
    layout="wide",
    initial_sidebar_state="collapsed"
)


st.markdown("""
<style>
    /* Main background and text colors */
    .stApp {
        background: linear-gradient(117deg, #004B87 -6.26%, #001221 171.2%);
        color: white;
    }
    
    /* Header styling */
    .nav-container {
        display: flex;
        justify-content: space-between;
        margin-bottom: 20px;
    }
    .nav-button {
        background-color: #022132;
        color: white;
        padding: 10px 30px;
        text-align: center;
        border-radius: 5px;
        font-weight: bold;
        font-size: 20px;
        width: 200px;
    }
    
    /* Section title styling */
    .section-title {
        color: white;
        text-align: left;
        font-size: 24px;
        font-weight: bold;
        margin: 15px 0;
        letter-spacing: 2px;
    }
    
    /* Panel styling */
    .panel-container {
        background-color: rgba(214, 224, 241, 0.3);
        border-radius: 10px;
        margin-bottom: 15px;
        padding: 5px;
    }
    .content-panel {
        background-color: #F8F9FA;
        border-radius: 8px;
        padding: 10px;
        margin: 5px 0;
    }
    
    /* Dropdown styling */
    .dropdown {
        background-color: #022132;
        color: white;
        border-radius: 5px;
        padding: 8px;
        margin: 5px 0;
        text-align: center;
        position: relative;
    }
    .dropdown-icon {
        position: absolute;
        right: 10px;
        top: 50%;
        transform: translateY(-50%);
    }
    
    /* Status box styling */
    .status-box {
        background-color: #F8F9FA;
        border-radius: 5px;
        padding: 8px;
        margin: 10px 0;
        text-align: center;
    }
    .status-label {
        font-weight: bold;
        margin-bottom: 10px;
    }
    .time-indicator {
        border-radius: 10px;
        padding: 5px 10px;
        display: inline-block;
        font-weight: bold;
    }
    .red-time {
        background-color: #82213A;
        color: white;
    }
    .green-time {
        background-color: #7EE954;
        color: black;
    }
    
    /* Progress bar styling */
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
        text-align: center;
        line-height: 30px;
        font-weight: bold;
    }
    .progress-red {
        background-color: #82213A;
        color: white;
        text-align: center;
        line-height: 30px;
        font-weight: bold;
    }
    
    /* Status indicators */
    .status-indicators {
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
    }
    .green-dot {
        background-color: #7EE954;
    }
    .red-dot {
        background-color: #82213A;
    }
    
    /* Chart container */
    .chart-container {
        background-color: #F8F9FA;
        border-radius: 8px;
        padding: 10px;
        margin-top: 5px;
        height: 300px;
    }
    
    /* Hide default streamlit elements */
    #MainMenu {visibility: hidden;}
    footer {visibility: hidden;}
    .stDeployButton {display:none;}
    
    /* Override Streamlit's default padding */
    .appview-container .main .block-container {
        padding-top: 1rem;
        padding-left: 1rem;
        padding-right: 1rem;
        padding-bottom: 1rem;
    }
</style>
""", unsafe_allow_html=True)


st.markdown("""
<div class="nav-container">
    <div class="nav-button">GASISTA</div>
    <div class="nav-button">HOME BASE</div>
    <div class="nav-button">INFOS</div>
</div>
""", unsafe_allow_html=True)


col1, col2, col3 = st.columns(3)

# TAE ESPECÍFICO
with col1:
    st.markdown('<div class="section-title">TAE ESPECÍFICO</div>', unsafe_allow_html=True)
    st.markdown('<div class="panel-container">', unsafe_allow_html=True)
    st.markdown("""
        <div class="dropdown">
            Zona 01 <span class="dropdown-icon">▼</span>
        </div>
    """, unsafe_allow_html=True)
    
    # Create two columns for the status boxes
    col1_1, col1_2 = st.columns(2)
    
    with col1_1:
        st.markdown("""
            <div class="status-box">
                <div class="status-label">VAZAMENTO</div>
                <div class="time-indicator red-time">3h 46m</div>
            </div>
        """, unsafe_allow_html=True)
    
    with col1_2:
        st.markdown("""
            <div class="status-box">
                <div class="status-label">FALTA DE GÁS</div>
                <div class="time-indicator green-time">3h 45m</div>
            </div>
        """, unsafe_allow_html=True)
    
    st.markdown('</div>', unsafe_allow_html=True)

# GASISTAS
with col2:
    st.markdown('<div class="section-title">GASISTAS</div>', unsafe_allow_html=True)
    st.markdown('<div class="panel-container">', unsafe_allow_html=True)
    st.markdown("""
        <div class="dropdown">
            Todas as zonas <span class="dropdown-icon">▼</span>
        </div>
    """, unsafe_allow_html=True)
    
  
    st.markdown("""
        <div class="progress-container">
            <div class="progress-green" style="width: 75%;">30</div>
            <div class="progress-red" style="width: 25%;">10</div>
        </div>
    """, unsafe_allow_html=True)
    
    # Status indicators
    st.markdown("""
        <div class="status-indicators">
            <div class="status-item">
                <div class="status-dot green-dot"></div>
                <div>Livres</div>
            </div>
            <div class="status-item">
                <div class="status-dot red-dot"></div>
                <div>Ocupados</div>
            </div>
        </div>
    """, unsafe_allow_html=True)
    
    st.markdown('</div>', unsafe_allow_html=True)

# TAE GERAL
with col3:
    st.markdown('<div class="section-title">TAE GERAL</div>', unsafe_allow_html=True)
    st.markdown('<div class="panel-container">', unsafe_allow_html=True)
    

    col3_1, col3_2 = st.columns(2)
    
    with col3_1:
        st.markdown("""
            <div class="content-panel">
                <div class="status-label">VAZAMENTO</div>
                <div style="text-align: center;">
                    <div class="time-indicator red-time">3h 46m</div>
                </div>
            </div>
        """, unsafe_allow_html=True)
    
    with col3_2:
        st.markdown("""
            <div class="content-panel">
                <div class="status-label">FALTA DE GÁS</div>
                <div style="text-align: center;">
                    <div class="time-indicator green-time">3h 45m</div>
                </div>
            </div>
        """, unsafe_allow_html=True)
    
    st.markdown('</div>', unsafe_allow_html=True)


chart_col1, chart_col2 = st.columns(2)

# CHAMADOS POR ZONA
with chart_col1:
    st.markdown('<div class="section-title">CHAMADOS POR ZONA</div>', unsafe_allow_html=True)
    st.markdown('<div class="panel-container">', unsafe_allow_html=True)
    

    fig1, ax1 = plt.subplots(figsize=(10, 6))

    labels = ['Total', '01', '03', '03']
    values = [80, 20, 30, 30]
    

    bars = ax1.bar(labels, values, color='#006AA7', width=0.6)
    

    for bar in bars:
        height = bar.get_height()
        ax1.text(bar.get_x() + bar.get_width()/2., height + 1,
                 f'{int(height)}', ha='center', va='bottom', fontsize=10)
    

    ax1.spines['top'].set_visible(False)
    ax1.spines['right'].set_visible(False)
    ax1.set_ylabel('Número de Chamados', fontsize=10)
    ax1.set_ylim(0, max(values) * 1.15)  
    ax1.grid(False)

    st.pyplot(fig1)
    
    st.markdown('</div>', unsafe_allow_html=True)

# CHAMADOS EM ANDAMENTO
with chart_col2:
    st.markdown('<div class="section-title">CHAMADOS EM ANDAMENTO</div>', unsafe_allow_html=True)
    st.markdown('<div class="panel-container">', unsafe_allow_html=True)
    
    
    st.markdown("""
        <div class="dropdown">
            Todas as zonas <span class="dropdown-icon">▼</span>
        </div>
    """, unsafe_allow_html=True)

    fig2, ax2 = plt.subplots(figsize=(10, 6))

    categories = ['Total', 'Falta de gás', 'Vazamento']
    atendimento = [50, 30, 20]  # "Em atendimento" - in service
    pendentes = [40, 30, 10]    # "Pendentes" - pending

    x = np.arange(len(categories))
    width = 0.35

    bars1 = ax2.bar(x - width/2, atendimento, width, label='Em atendimento', color='#7EE954')
    bars2 = ax2.bar(x + width/2, pendentes, width, label='Pendentes', color='#82213A')
    

    for bars in [bars1, bars2]:
        for bar in bars:
            height = bar.get_height()
            ax2.text(bar.get_x() + bar.get_width()/2., height + 1,
                    f'{int(height)}', ha='center', va='bottom', fontsize=10)
    

    ax2.set_xticks(x)
    ax2.set_xticklabels(categories)
    ax2.set_ylabel('Número de Chamados', fontsize=10)
    ax2.set_ylim(0, max(max(atendimento), max(pendentes)) * 1.15)
    ax2.spines['top'].set_visible(False)
    ax2.spines['right'].set_visible(False)
    ax2.grid(False)
    

    ax2.legend(loc='upper right')
    

    st.pyplot(fig2)
    

    st.markdown("""
        <div class="status-indicators">
            <div class="status-item">
                <div class="status-dot red-dot"></div>
                <div>Pendentes</div>
            </div>
            <div class="status-item">
                <div class="status-dot green-dot"></div>
                <div>Em atendimento</div>
            </div>
        </div>
    """, unsafe_allow_html=True)
    
    st.markdown('</div>', unsafe_allow_html=True)