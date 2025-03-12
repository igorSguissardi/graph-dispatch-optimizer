import streamlit as st
import pandas as pd

# Configura a página para modo "wide"
st.set_page_config(page_title="Gasista", layout="wide")

# CSS para fundo azul, texto branco fora da tabela, etc.
st.markdown("""
<link href="https://fonts.googleapis.com/css2?family=Roboto+Mono:wght@300;400;700&display=swap" rel="stylesheet">

<style>
[data-testid="stAppViewContainer"] {
    background-color: #004b87 !important; /* Fundo azul */
    color: white !important;             /* Texto fora da tabela em branco */
    font-family: 'Roboto Mono', monospace !important;
}
[data-testid="stHeader"] {
    background: none !important;         /* Remove fundo do cabeçalho do Streamlit */
}
[data-testid="stSidebar"] {
    background-color: #004b87 !important; /* Barra lateral azul */
}
.block-container {
    padding-top: 1rem; /* Reduz padding superior */
}

/* --- Estilos específicos para o DataFrame: --- */

/* 1) Títulos das colunas (thead): fundo branco quase sólido, texto escuro, fonte maior */
[data-testid="stDataFrameContainer"] thead tr th {
    background-color: rgba(255,255,255,0.95) !important; /* branco quase sólido */
    color: #0D0A0B !important;                          /* texto escuro */
    font-size: 18px !important;                          /* fonte maior */
    font-weight: 700 !important;                         /* negrito */
}

/* 2) Corpo da tabela (tbody): fundo translúcido, texto escuro */
[data-testid="stDataFrameContainer"] tbody tr td {
    background-color: rgba(255,255,255,0.2) !important;  /* translúcido */
    color: #0D0A0B !important;                           /* texto escuro */
}

/* Botões com texto preto, margem superior maior */
div.stButton > button {
    color: black !important;
    margin-top: 30px; /* Posiciona os botões mais para baixo */
}

/* Botão de download (Exportar Alocação) também com texto preto e margem */
div[data-testid="stDownloadButton"] button {
    color: black !important;
    margin-top: 30px !important;
}
</style>
""", unsafe_allow_html=True)

# Cria abas de navegação
tabs = st.tabs(["GASISTA", "HOME BASE", "INFO"])

# --------------------- ABA GASISTA ---------------------
with tabs[0]:
    with st.container():
        # Primeira linha: Barra de pesquisa + 'Filtro' + 'Gerar Alocação'
        col1, col2, col3 = st.columns([3, 1, 1])

        with col1:
            search_query = st.text_input(label="", placeholder="Pesquisar Gasista...")
        with col2:
            filtro = st.button("Filtro")
        with col3:
            gerar_aloc = st.button("Gerar Alocação")

        # Dados mock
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

        # Destaca status "OCUPADO"/"LIVRE" via Styler
        def color_status(val):
            if val == "OCUPADO":
                return "background-color: #DB504A; color: white;"
            elif val == "LIVRE":
                return "background-color: #69B44A; color: white;"
            return ""

        styled_df = df.style.applymap(color_status, subset=["STATUS"])

        # Exibe a tabela (cabeçalho branco quase sólido, corpo translúcido)
        st.dataframe(styled_df, use_container_width=True)

        # Botão "Exportar Alocação" logo abaixo da tabela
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
    st.write("Conteúdo da aba Home Base... (exemplo)")

# --------------------- ABA INFO ---------------------
with tabs[2]:
    st.subheader("Info")
    st.write("Conteúdo da aba Info... (exemplo)")
