import streamlit as st
import pandas as pd
from pages import Homebase, infos, Gasistas
# Configura a página para modo "wide"
st.set_page_config(page_title="Gasista", layout="wide", initial_sidebar_state="collapsed")

# Carrega a fonte Roboto Mono e injeta CSS para:
# - Fundo azul (#004b87)
# - Texto branco fora da tabela
# - Tabela translúcida
st.markdown("""
<link href="https://fonts.googleapis.com/css2?family=Roboto+Mono:wght@300;400;700&display=swap" rel="stylesheet">

<style>
/* Aplica fonte Roboto Mono e texto branco no app */
[data-testid="stAppViewContainer"] {
    background-color: #004b87 !important; /* Fundo azul */
    color: white !important;             /* Texto fora da tabela em branco */
    font-family: 'Roboto Mono', monospace !important;
}
/*Oculta completamente a barra lateral*/
[data-testid="stSidebar"][aria-expanded="true"] {
    display: none !important;
}

[data-testid="stSidebarContent"][aria-expanded="false"] {
    display: none !important;
}

/* Remove o botão de expansão da barra lateral*/
    [data-testid="collapsedControl"] {
        display: none
}
            
/* Remove fundo do cabeçalho do Streamlit */
[data-testid="stHeader"] {
    background: none !important;
}
/* Barra lateral também azul */
[data-testid="stSidebar"] {
    background-color: #004b87 !important;
}
/* Reduz padding superior */
.block-container {
    padding-top: 1rem;
}
/* Tabela translúcida: container do st.dataframe */
[data-testid="stDataFrameContainer"] {
    background-color: rgba(255,255,255,0.2) !important; /* fundo semi-transparente */
    color: #0D0A0B !important; /* texto dentro da tabela em cor escura */       
}
</style>
""", unsafe_allow_html=True)



# --------------------- ABA GASISTA ---------------------
def show():
    # Ocultamos o label do text_input para alinhá-lo na mesma linha dos botões
    col1, col2, col3 = st.columns([3, 1, 1])

    with col1:
        search_query = st.text_input(
            label="", 
            placeholder="Pesquisar Gasista..."  # aparece dentro do input
        )
    with col2:
        filtro = st.button("Filtro")
    with col3:
        gerar_aloc = st.button("Gerar Alocação")

    # Dados mock
    data = [
        {"Gasista": "Cleiton", "Zona": "023", "Home Base": "Rua M.M.D.C", "Status": "ocupado", "Chamado": "0987653"},
        {"Gasista": "Cleiton", "Zona": "023", "Home Base": "Rua M.M.D.C", "Status": "livre",   "Chamado": "---"},
        {"Gasista": "Cleiton", "Zona": "023", "Home Base": "Rua M.M.D.C", "Status": "ocupado", "Chamado": "0988888"},
        {"Gasista": "Cleiton", "Zona": "023", "Home Base": "Rua M.M.D.C", "Status": "livre",   "Chamado": "---"},
    ]
    df = pd.DataFrame(data)

    # Deixa títulos das colunas em maiúsculo
    df.columns = [c.upper() for c in df.columns]

    # Filtro simples: se clicou em "Filtro" e digitou algo
    if filtro and search_query.strip():
        mask = df.apply(lambda row: search_query.lower() in row.astype(str).str.lower().to_string(), axis=1)
        df = df[mask]

    # Destaca status "ocupado" (vermelho) e "livre" (verde)
    def color_status(val):
        if val == "ocupado":
            return "background-color: #DB504A; color: white;"
        elif val == "livre":
            return "background-color: #69B44A; color: white;"
        return ""

    styled_df = df.style.applymap(color_status, subset=["STATUS"])

    # Exibe tabela (translúcida, pois estilizamos via CSS)
    st.dataframe(styled_df, use_container_width=True)

    # Botão "Exportar Alocação"
    st.write("")
    csv_data = df.to_csv(index=False).encode("utf-8")
    st.download_button(
        label="Exportar Alocação",
        data=csv_data,
        file_name="alocacao.csv",
        mime="text/csv"
    )
#---------------------------------------------------------
# Cria abas de navegação

#tabs = st.tabs(["Gasista", "Home Base", "Infos"])
def main():
    tab1, tab2, tab3 = st.tabs(["Gasista", "Home Base", "Infos"])

    with tab1:
        Gasistas.show()

    with tab2:
        Homebase.show()

    with tab3:
        infos.show()

if __name__ == "__main__":
    main()



