import streamlit as st
import pandas as pd

st.markdown("""
<link href="https://fonts.googleapis.com/css2?family=Roboto+Mono:wght@300;400;700&display=swap" rel="stylesheet">

<style>
/* Aplica o degradê no fundo do site */
.stApp {
    background: linear-gradient(117deg, #004B87 -6.26%, #001221 171.2%) !important;
}
</style>
""", unsafe_allow_html=True)

with st.container():
    col1, col2, col3 = st.columns([3, 1, 1])
    with col1:
        search_query = st.text_input(
            label="",
            placeholder="Pesquisar Gasista..."
        )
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