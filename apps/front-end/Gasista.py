import streamlit as st
import pandas as pd


# Configura a página do Streamlit para usar o layout "wide", que ocupa toda a largura disponível na tela.
st.set_page_config(
    layout="wide",
)

# Função para carregar o CSS global
def carregar_css():
    # Lê o arquivo CSS (styles.css) que está no mesmo diretório do código
    with open("styles.css", "r") as f:
        css = f.read()
    # Aplica o CSS na página usando markdown e permitindo HTML dentro do Streamlit
    st.markdown(f"<style>{css}</style>", unsafe_allow_html=True)

# Aplica o C"SS global à página
carregar_css()

# Container principal estilizado via CSS
with st.container(border=False, key="dashboard_container"):
    # Título da página com um ícone e o nome do dashboard
    st.title("📊 Dashboard de Alocação de Gasistas")
    
    # Cria três colunas dentro do layout, com larguras proporcionais
    col1, col2, col3 = st.columns([8, 2, 3])

    # Coluna 1: Campo de texto para pesquisa de gasistas
    with col1:
        search_query = st.text_input(label="", placeholder="Pesquisar Gasista...")
    # Coluna 2: Botão para aplicar filtro
    with col2:
        st.markdown("<div style='height: 28px;'></div>", unsafe_allow_html=True)  # Adiciona um espaçamento
        filtro = st.button("Filtro")
    # Coluna 3: Botão para gerar alocação de gasistas
    with col3:
        st.markdown("<div style='height: 28px;'></div>", unsafe_allow_html=True)  # Adiciona um espaçamento
        gerar_aloc = st.button("Gerar Alocação")

    # Exemplo de dados com informações sobre gasistas
    data = [
        {"Gasista": "Cleiton", "Zona": "023", "Home Base": "Rua M.M.D.C", "Status": "OCUPADO", "Chamado": "0987653"},
        {"Gasista": "Vitor", "Zona": "030", "Home Base": "Rua ali", "Status": "LIVRE", "Chamado": "---"},
        {"Gasista": "Roberto", "Zona": "010", "Home Base": "Rua paca", "Status": "OCUPADO", "Chamado": "0986888"},
        {"Gasista": "Guilherme", "Zona": "078", "Home Base": "Rua pequepe", "Status": "LIVRE", "Chamado": "---"},
    ]

    # Cria um DataFrame com os dados
    df = pd.DataFrame(data)
    # Transforma os nomes das colunas para maiúsculo
    df.columns = [c.upper() for c in df.columns]  # Colunas em maiúsculo

    # Filtro simples baseado no campo de pesquisa
    if filtro and search_query.strip():
        # Cria uma máscara booleana para filtrar os dados
        mask = df.apply(lambda row: search_query.lower() in row.astype(str).str.lower().to_string(), axis=1)
        df = df[mask]

    # Função para destacar a célula da coluna 'Status' com cores baseadas no valor
    def color_status(val):
        if val == "OCUPADO":
            return "background-color: #DB504A; color: white;"  # Cor vermelha para "OCUPADO"
        elif val == "LIVRE":
            return "background-color: #69B44A; color: white;"  # Cor verde para "LIVRE"
        return ""  # Sem cor para outros valores

    # Aplica a formatação condicional na coluna 'Status'
    styled_df = df.style.applymap(color_status, subset=["STATUS"])

    # Exibe o DataFrame estilizado na interface do Streamlit
    st.dataframe(styled_df, use_container_width=True)

    # Cria o botão de exportação para download do DataFrame em formato CSV
    csv_data = df.to_csv(index=False).encode("utf-8")
    st.download_button(
        label="Exportar Alocação",  # Texto do botão
        data=csv_data,  # Dados do CSV a serem baixados
        file_name="alocacao.csv",  # Nome do arquivo CSV
        mime="text/csv"  # Tipo MIME para CSV
    )
