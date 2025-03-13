import streamlit as st
import pandas as pd

st.set_page_config(page_title="Gasista", layout="wide")

# CSS customizado
st.markdown("""
<link href="https://fonts.googleapis.com/css2?family=Roboto+Mono:wght@300;400;700&display=swap" rel="stylesheet">

<style>
/* Aplica o degradê no fundo do site */
.stApp {
    background: linear-gradient(117deg, #004B87 -6.26%, #001221 171.2%) !important;
}

/* Mantemos a cor do texto em branco e fonte Roboto Mono */
[data-testid="stAppViewContainer"] {
    background: none !important;  /* Remove background anterior */
    color: white !important;      /* Texto fora da tabela em branco */
    font-family: 'Roboto Mono', monospace !important;
}

/* Remove fundo do cabeçalho do Streamlit */
[data-testid="stHeader"] {
    background: none !important;
}

/* Se quiser customizar a barra lateral:
[data-testid="stSidebar"] {
    background-color: #004b87 !important;
}
*/

.block-container {
    padding-top: 1rem; /* Menos espaçamento no topo */
}

/* ----------- BARRA DE PESQUISA (st.text_input) ----------- */

/* O contêiner do input */
[data-testid="stTextInput"] > div > div {
    border: 1px solid black !important;
    border-radius: 4px !important;
    padding: 4px !important;    
    box-sizing: border-box !important;
    background-color: #FFFFFF !important; /* fundo claro */
}
[data-testid="stTextInput"] input {
    color: #0D0A0B !important;  
    background-color: transparent !important;
    border: none !important; 
}

/* ----------- TABELA (st.dataframe) ----------- */

/* Borda preta em volta de todo o widget da tabela */
[data-testid="stDataFrameContainer"] .stDataFrame table {
    border: 1px solid black !important;
    border-radius: 4px !important;
    border-collapse: separate !important; 
    overflow: hidden !important;
}

/* Cabeçalho: fundo quase branco, fonte maior, cor escura */
[data-testid="stDataFrameContainer"] .stDataFrame table thead th {
    background-color: rgba(255,255,255,0.9) !important;
    color: #0D0A0B !important;
    font-size: 18px !important;
    font-weight: 700 !important;
}

/* Corpo da tabela: translúcido */
[data-testid="stDataFrameContainer"] .stDataFrame table tbody td {
    background-color: rgba(255,255,255,0.2) !important;
    color: #0D0A0B !important;
}

/* ----------- BOTÕES (Filtro, Gerar Alocação, Exportar Alocação) ----------- */
div.stButton > button, div[data-testid="stDownloadButton"] button {
    color: black !important;
    margin-top: 30px !important;
    border: 1px solid black !important;
    border-radius: 4px !important;
    background-color: #FFFFFF !important; 
}
</style>
""", unsafe_allow_html=True)

tabs = st.tabs(["GASISTA", "HOME BASE", "INFO"])

# --------------------- ABA GASISTA ---------------------
with tabs[0]:
    with st.container():
        # Linha com barra de pesquisa e botões
        col1, col2, col3 = st.columns([3, 1, 1])
        with col1:
            search_query = st.text_input(label="", placeholder="Pesquisar Gasista...")
        with col2:
            filtro = st.button("Filtro")
        with col3:
            gerar_aloc = st.button("Gerar Alocação")

        # Exemplo de dados
        data = [
            {"Gasista": "Cleiton", "Zona": "023", "Home Base": "Rua M.M.D.C", "Status": "OCUPADO", "Chamado": "0987653"},
            {"Gasista": "Cleiton", "Zona": "023", "Home Base": "Rua M.M.D.C", "Status": "LIVRE",   "Chamado": "---"},
            {"Gasista": "Cleiton", "Zona": "023", "Home Base": "Rua M.M.D.C", "Status": "OCUPADO", "Chamado": "0988888"},
            {"Gasista": "Cleiton", "Zona": "023", "Home Base": "Rua M.M.D.C", "Status": "LIVRE",   "Chamado": "---"},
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

# --------------------- ABA HOME BASE ---------------------
with tabs[1]:
    st.subheader("Home Base")
    st.write("Conteúdo da aba Home Base...")

# --------------------- ABA INFO ---------------------
with tabs[2]:
    st.subheader("Info")
    st.write("Conteúdo da aba Info...")
