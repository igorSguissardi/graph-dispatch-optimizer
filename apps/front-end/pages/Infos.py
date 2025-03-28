import streamlit as st
import plotly.graph_objects as go

# Configuração da página do Streamlit para layout largo (mais espaço na tela)
st.set_page_config(layout="wide")

# Simulação de dados por zona, contendo informações sobre gasistas e chamados
dados_por_zona = {
    "Geral": {"gasistas_livres": 30, "gasistas_ocupados": 20, "chamados_atendimento": 12, "chamados_pendentes": 7},
    "Zona 1": {"gasistas_livres": 15, "gasistas_ocupados": 8, "chamados_atendimento": 8, "chamados_pendentes": 3},
    "Zona 2": {"gasistas_livres": 10, "gasistas_ocupados": 11, "chamados_atendimento": 5, "chamados_pendentes": 4},
    "Zona 3": {"gasistas_livres": 5, "gasistas_ocupados": 11, "chamados_atendimento": 10, "chamados_pendentes": 5},
}

# Função para carregar e aplicar o CSS global ao aplicativo
def carregar_css():
    with open("styles.css", "r") as f:
        css = f.read()
    st.markdown(f"<style>{css}</style>", unsafe_allow_html=True)

# Aplica o CSS global na página
carregar_css()

# Container principal que contém os elementos da interface
with st.container(border=False, key="info_container"):
    
    # Dropdown para seleção da zona a ser visualizada
    zona_selecionada = st.selectbox("Selecione a Zona:", list(dados_por_zona.keys()))

    # Obtém os dados da zona selecionada
    dados = dados_por_zona[zona_selecionada]

    # Função para criar gráficos de barras horizontais
    def criar_grafico(valor1, valor2, label1, label2, cor1, cor2):
        fig = go.Figure()

        # Barra 1 para o primeiro valor
        fig.add_trace(go.Bar(
            y=["Status"],
            x=[valor1],
            name=label1,
            orientation='h',  # Barra horizontal
            marker=dict(color=cor1),  # Cor da barra
            text=str(valor1),  # Valor exibido dentro da barra
            textposition='inside',  # Posiciona o texto dentro da barra
            textfont=dict(size=18)  # Tamanho da fonte do texto
        ))

        # Barra 2 para o segundo valor (empilhada)
        fig.add_trace(go.Bar(
            y=["Status"],
            x=[valor2],
            name=label2,
            orientation='h',
            marker=dict(color=cor2),
            text=str(valor2),
            textposition='inside',
            textfont=dict(size=18)
        ))

        # Configuração do layout do gráfico
        fig.update_layout(
            barmode='stack',  # Empilhar as barras
            showlegend=False,  # Desativa a legenda
            xaxis=dict(showticklabels=False),  # Desativa os rótulos do eixo X
            yaxis=dict(showticklabels=False),  # Desativa os rótulos do eixo Y
            height=80,  # Altura do gráfico
            margin=dict(l=0, r=0, t=0, b=0),  # Margens do gráfico
            dragmode=False  # Desativa a interatividade do gráfico
        )

        return fig

    # Exibe a seção para o status dos gasistas
    st.subheader("Status dos Gasistas")
    
    # Criação do gráfico de barras para gasistas livres e ocupados
    fig_gasistas = criar_grafico(dados["gasistas_livres"], dados["gasistas_ocupados"], "Livres", "Ocupados", "lightgreen", "darkred")
    st.plotly_chart(fig_gasistas, use_container_width=True, config={'staticPlot': True})

    # Exibe a legenda para o status dos gasistas
    col1, col2 = st.columns(2)
    with col1:
        st.markdown(f"<span style='color: lightgreen; font-weight: bold;'>⬤ Gasistas Livres: {dados['gasistas_livres']}</span>", unsafe_allow_html=True)
    with col2:
        st.markdown(f"<span style='color: darkred; font-weight: bold;'>⬤ Gasistas Ocupados: {dados['gasistas_ocupados']}</span>", unsafe_allow_html=True)

    # Exibe a seção para o status dos chamados
    st.subheader("Status dos Chamados")
    
    # Criação do gráfico de barras para chamados em atendimento e pendentes
    fig_chamados = criar_grafico(dados["chamados_atendimento"], dados["chamados_pendentes"], "Atendimento", "Pendentes", "lightgreen", "darkred")
    st.plotly_chart(fig_chamados, use_container_width=True, config={'staticPlot': True})

    # Exibe a legenda para o status dos chamados
    col1, col2 = st.columns(2)
    with col1:
        st.markdown(f"<span style='color: lightgreen; font-weight: bold;'>⬤ Chamados em Atendimento: {dados['chamados_atendimento']}</span>", unsafe_allow_html=True)
    with col2:

        st.markdown(f"<span style='color: darkred; font-weight: bold;'>⬤ Chamados Pendentes: {dados['chamados_pendentes']}</span>", unsafe_allow_html=True)
