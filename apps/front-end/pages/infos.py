import streamlit as st
import pandas as pd
import matplotlib.pyplot as plt
import numpy as np
from matplotlib.colors import LinearSegmentedColormap

# Set page configuration
st.set_page_config(
    page_title="GASISTA Dashboard",
    layout="wide",
    initial_sidebar_state="collapsed"
)

# Custom CSS to match the design
st.markdown("""
<style>
    /* Main background and text colors */
    .stApp {
        background: linear-gradient(117deg, #004B87 -6.26%, #001221 171.2%);
        color: white;
    }
    /* Header styling */
    .header-container {
        display: flex;
        justify-content: space-between;
        padding: 10px 0;
        margin-bottom: 20px;
    }
    .header-button {
        background-color: #022132;
        color: white;
        padding: 10px 30px;
        text-align: center;
        border-radius: 5px;
        font-weight: bold;
        font-size: 20px;
    }
    /* Panel styling */
    .panel {
        background-color: #D6E0F1;
        color: #0D0A0B;
        border-radius: 15px;
        padding: 15px;
        margin: 10px 0;
    }
    .panel-header {
        color: white;
        text-align: center;
        font-size: 24px;
        font-weight: bold;
        margin-bottom: 10px;
    }
    /* Status indicators */
    .status-indicator {
        display: flex;
        align-items: center;
        margin: 5px 0;
    }
    .status-dot {
        width: 20px;
        height: 20px;
        border-radius: 50%;
        margin-right: 10px;
    }
    .green-dot {
        background-color: #7EE954;
    }
    .red-dot {
        background-color: #82213A;
    }
    /* Time indicators */
    .time-box {
        background-color: #82213A;
        color: white;
        border-radius: 10px;
        padding: 10px;
        text-align: center;
        width: 70px;
        margin: 0 auto;
    }
    .time-box-green {
        background-color: #7EE954;
        color: #0D0A0B;
    }
    /* Dropdown styling */
    .dropdown {
        background-color: #022132;
        color: white;
        border-radius: 5px;
        padding: 5px 15px;
        width: 100%;
        text-align: center;
    }
    /* Chart containers */
    .chart-container {
        height: 250px;
        width: 100%;
        margin-top: 10px;
    }
    /* Status labels */
    .status-label {
        text-align: center;
        font-weight: bold;
        margin: 5px 0;
    }
    /* Progress bar styling */
    .progress-container {
        background-color: #D6E0F1;
        border-radius: 10px;
        margin: 10px 0;
        height: 25px;
        position: relative;
    }
    .progress-bar {
        height: 100%;
        border-radius: 10px;
        display: flex;
        align-items: center;
        padding-left: 10px;
    }
    .progress-green {
        background-color: #7EE954;
        width: 75%;
    }
    .progress-red {
        background-color: #82213A;
        width: 25%;
        position: absolute;
        right: 0;
        top: 0;
        height: 100%;
        border-top-left-radius: 0;
        border-bottom-left-radius: 0;
        display: flex;
        align-items: center;
        justify-content: center;
        color: white;
    }
</style>
""", unsafe_allow_html=True)

# Create header navigation
st.markdown("""
<div class="header-container">
    <div class="header-button">GASISTA</div>
    <div class="header-button">HOME BASE</div>
    <div class="header-button">INFOS</div>
</div>
""", unsafe_allow_html=True)

# Create three columns for the upper section
col1, col2, col3 = st.columns(3)

# Column 1: TAE ESPECÍFICO
with col1:
    st.markdown('<div class="panel-header">TAE ESPECÍFICO</div>', unsafe_allow_html=True)
    st.markdown('<div class="panel">', unsafe_allow_html=True)
    
    # Dropdown for zone selection
    st.markdown('<div class="dropdown">Zona 01 ▼</div>', unsafe_allow_html=True)
    
    # Create two columns for VAZAMENTO and FALTA DE GÁS
    tae_col1, tae_col2 = st.columns(2)
    
    with tae_col1:
        st.markdown('<div class="status-label">VAZAMENTO</div>', unsafe_allow_html=True)
        st.markdown('<div class="time-box">3h 46m</div>', unsafe_allow_html=True)
    
    with tae_col2:
        st.markdown('<div class="status-label">FALTA DE GÁS</div>', unsafe_allow_html=True)
        st.markdown('<div class="time-box time-box-green">3h 45m</div>', unsafe_allow_html=True)
    
    st.markdown('</div>', unsafe_allow_html=True)

# Column 2: GASISTAS
with col2:
    st.markdown('<div class="panel-header">GASISTAS</div>', unsafe_allow_html=True)
    st.markdown('<div class="panel">', unsafe_allow_html=True)
    
    # Dropdown for zone selection
    st.markdown('<div class="dropdown">Todas as zonas ▼</div>', unsafe_allow_html=True)
    
    # Progress bar
    st.markdown("""
    <div class="progress-container">
        <div class="progress-bar progress-green">30</div>
        <div class="progress-bar progress-red">10</div>
    </div>
    """, unsafe_allow_html=True)
    
    # Status indicators
    st.markdown("""
    <div class="status-indicator">
        <div class="status-dot green-dot"></div>
        <div>Livres</div>
    </div>
    <div class="status-indicator">
        <div class="status-dot red-dot"></div>
        <div>Ocupados</div>
    </div>
    """, unsafe_allow_html=True)
    
    st.markdown('</div>', unsafe_allow_html=True)

# Column 3: TAE GERAL
with col3:
    st.markdown('<div class="panel-header">TAE GERAL</div>', unsafe_allow_html=True)
    st.markdown('<div class="panel">', unsafe_allow_html=True)
    
    # Create two columns for VAZAMENTO and FALTA DE GÁS
    tae_col1, tae_col2 = st.columns(2)
    
    with tae_col1:
        st.markdown('<div class="status-label">VAZAMENTO</div>', unsafe_allow_html=True)
        st.markdown('<div class="time-box">3h 46m</div>', unsafe_allow_html=True)
    
    with tae_col2:
        st.markdown('<div class="status-label">FALTA DE GÁS</div>', unsafe_allow_html=True)
        st.markdown('<div class="time-box time-box-green">3h 45m</div>', unsafe_allow_html=True)
    
    st.markdown('</div>', unsafe_allow_html=True)

# Create two columns for the charts section
chart_col1, chart_col2 = st.columns(2)

# Column 1: CHAMADOS POR ZONA
with chart_col1:
    st.markdown('<div class="panel-header">CHAMADOS POR ZONA</div>', unsafe_allow_html=True)
    st.markdown('<div class="panel">', unsafe_allow_html=True)
    
    # Create bar chart
    fig1, ax1 = plt.subplots(figsize=(10, 6))
    
    # Sample data
    categories = ['Total', '01', '03', '03']
    values = [80, 20, 30, 30]
    
    # Create bars
    ax1.bar(categories, values, color='#006AA7')
    
    # Remove spines
    ax1.spines['top'].set_visible(False)
    ax1.spines['right'].set_visible(False)
    ax1.spines['bottom'].set_visible(True)
    ax1.spines['left'].set_visible(True)
    
    # Add title and labels
    ax1.set_title('')
    ax1.set_xlabel('')
    ax1.set_ylabel('Número de Chamados')
    
    # Customize y-axis
    ax1.yaxis.grid(False)
    
    # Add values on top of bars
    for i, v in enumerate(values):
        ax1.text(i, v + 2, str(v), ha='center')
    
    # Adjust layout
    plt.tight_layout()
    
    # Display the chart
    st.pyplot(fig1)
    
    st.markdown('</div>', unsafe_allow_html=True)

# Column 2: CHAMADOS EM ANDAMENTO
with chart_col2:
    st.markdown('<div class="panel-header">CHAMADOS EM ANDAMENTO</div>', unsafe_allow_html=True)
    st.markdown('<div class="panel">', unsafe_allow_html=True)
    
    # Dropdown for zone selection
    st.markdown('<div class="dropdown">Todas as zonas ▼</div>', unsafe_allow_html=True)
    
    # Create bar chart
    fig2, ax2 = plt.subplots(figsize=(10, 6))
    
    # Sample data
    categories = ['Total', 'Falta de gás', 'Vazamento']
    pending = [40, 30, 10]
    in_progress = [50, 30, 20]
    
    # Set position of bar on X axis
    x = np.arange(len(categories))
    width = 0.35
    
    # Create bars
    ax2.bar(x - width/2, in_progress, width, color='#7EE954', label='Em atendimento')
    ax2.bar(x + width/2, pending, width, color='#82213A', label='Pendentes')
    
    # Remove spines
    ax2.spines['top'].set_visible(False)
    ax2.spines['right'].set_visible(False)
    ax2.spines['bottom'].set_visible(True)
    ax2.spines['left'].set_visible(True)
    
    # Add title and labels
    ax2.set_title('')
    ax2.set_xlabel('')
    ax2.set_ylabel('Número de Chamados')
    ax2.set_xticks(x)
    ax2.set_xticklabels(categories)
    
    # Add values on top of bars
    for i, v in enumerate(in_progress):
        ax2.text(i - width/2, v + 2, str(v), ha='center')
    
    for i, v in enumerate(pending):
        ax2.text(i + width/2, v + 2, str(v), ha='center')
    
    # Add legend
    ax2.legend()
    
    # Adjust layout
    plt.tight_layout()
    
    # Display the chart
    st.pyplot(fig2)
    
    st.markdown('</div>', unsafe_allow_html=True)

# Add footer with color indicators for the second chart
st.markdown("""
<div style="text-align: center; margin-top: 20px;">
    <div class="status-indicator" style="display: inline-block; margin-right: 30px;">
        <div class="status-dot red-dot"></div>
        <div>Pendentes</div>
    </div>
    <div class="status-indicator" style="display: inline-block;">
        <div class="status-dot green-dot"></div>
        <div>Em atendimento</div>
    </div>
</div>
""", unsafe_allow_html=True)