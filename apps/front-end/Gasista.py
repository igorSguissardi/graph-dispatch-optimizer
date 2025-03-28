import streamlit as st
import pandas as pd

st.set_page_config(
    layout="wide",
)

# Função para carregar o CSS global
def carregar_css():
    with open("styles.css", "r") as f:
        css = f.read()
    st.markdown(f"<style>{css}</style>", unsafe_allow_html=True)

# Aplica o CSS global
carregar_css()

# Container principal estilizado via CSS
with st.container(border=False, key="dashboard_container"):
    st.title("📊 Dashboard de Alocação de Gasistas")
    
    col1, col2, col3 = st.columns([8, 2, 3])

    with col1:
        search_query = st.text_input(label="", placeholder="Pesquisar Gasista...")
    with col2:
        st.markdown("<div style='height: 28px;'></div>", unsafe_allow_html=True)
        filtro = st.button("Filtro")
    with col3:
        st.markdown("<div style='height: 28px;'></div>", unsafe_allow_html=True)
        gerar_aloc = st.button("Gerar Alocação")

    # Exemplo de dados
    data = [
        {"Gasista": "Cleiton", "Zona": "023", "Home Base": "Rua M.M.D.C", "Status": "OCUPADO", "Chamado": "0987653"},
        {"Gasista": "Vitor", "Zona": "030", "Home Base": "Rua ali", "Status": "LIVRE", "Chamado": "---"},
        {"Gasista": "Roberto", "Zona": "010", "Home Base": "Rua paca", "Status": "OCUPADO", "Chamado": "0986888"},
        {"Gasista": "Guilherme", "Zona": "078", "Home Base": "Rua pequepe", "Status": "LIVRE", "Chamado": "---"},
    ]

    df = pd.DataFrame(data)
    df.columns = [c.upper() for c in df.columns]  # Colunas em maiúsculo

    # Filtro simples
    if filtro and search_query.strip():
        mask = df.apply(lambda row: search_query.lower() in row.astype(str).str.lower().to_string(), axis=1)
        df = df[mask]

    # Destaca status
    def color_status(val):
        if val == "OCUPADO":
            return "background-color: #DB504A; color: white;"
        elif val == "LIVRE":
            return "background-color: #69B44A; color: white;"
        return ""

    styled_df = df.style.applymap(color_status, subset=["STATUS"])

    st.dataframe(styled_df, use_container_width=True)

    # Botão Exportar
    csv_data = df.to_csv(index=False).encode("utf-8")
    st.download_button(
        label="Exportar Alocação",
        data=csv_data,
        file_name="alocacao.csv",
        mime="text/csv"
    )
