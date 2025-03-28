# Importação de bibliotecas
import streamlit as st
import pandas as pd

# Configuração da página Streamlit (layout largo)
st.set_page_config(
    layout="wide",
)

# Função que carrega o CSS do arquivo styles.css e aplica no app
def carregar_css():
    with open("styles.css", "r") as f:
        css = f.read()
    st.markdown(f"<style>{css}</style>", unsafe_allow_html=True)

# Chamada da função para aplicar o CSS
carregar_css()

# Criação do container principal, já estilizado pelo CSS
with st.container(border=False, key="dashboard_container"):
    st.title("📊 Dashboard de Alocação de Gasistas")  # Título do dashboard
    
    # Divisão da tela em 3 colunas de proporção 8:2:3
    col1, col2, col3 = st.columns([8, 2, 3])

    # Primeira coluna: campo de pesquisa
    with col1:
        search_query = st.text_input(label="", placeholder="Pesquisar Gasista...")

    # Segunda coluna: botão de filtro (alinha verticalmente com o input)
    with col2:
        st.markdown("<div style='height: 28px;'></div>", unsafe_allow_html=True)
        filtro = st.button("Filtro")

    # Terceira coluna: botão de gerar alocação
    with col3:
        st.markdown("<div style='height: 28px;'></div>", unsafe_allow_html=True)
        gerar_aloc = st.button("Gerar Alocação")

    # Dados de exemplo (simulando uma base de gasistas)
    data = [
        {"Gasista": "Cleiton", "Zona": "023", "Home Base": "Rua M.M.D.C", "Status": "OCUPADO", "Chamado": "0987653"},
        {"Gasista": "Vitor", "Zona": "030", "Home Base": "Rua ali", "Status": "LIVRE", "Chamado": "---"},
        {"Gasista": "Roberto", "Zona": "010", "Home Base": "Rua paca", "Status": "OCUPADO", "Chamado": "0986888"},
        {"Gasista": "Guilherme", "Zona": "078", "Home Base": "Rua pequepe", "Status": "LIVRE", "Chamado": "---"},
    ]

    # Criação do DataFrame e padronização das colunas para maiúsculas
    df = pd.DataFrame(data)
    df.columns = [c.upper() for c in df.columns]

    # Filtro simples baseado no campo de pesquisa
    if filtro and search_query.strip():  # Se o botão "Filtro" for clicado e houver texto
        mask = df.apply(lambda row: search_query.lower() in row.astype(str).str.lower().to_string(), axis=1)
        df = df[mask]  # Atualiza o dataframe apenas com as linhas que atendem ao filtro

    # Função para colorir células da coluna "STATUS"
    def color_status(val):
        if val == "OCUPADO":
            return "background-color: #DB504A; color: white;"  # Vermelho
        elif val == "LIVRE":
            return "background-color: #69B44A; color: white;"  # Verde
        return ""

    # Aplica o destaque de cores apenas na coluna STATUS
    styled_df = df.style.applymap(color_status, subset=["STATUS"])

    # Exibe a tabela estilizada na interface
    st.dataframe(styled_df, use_container_width=True)

    # Prepara os dados para exportação em CSV
    csv_data = df.to_csv(index=False).encode("utf-8")

    # Botão para baixar o CSV da alocação
    st.download_button(
        label="Exportar Alocação",
        data=csv_data,
        file_name="alocacao.csv",
        mime="text/csv"
    )
