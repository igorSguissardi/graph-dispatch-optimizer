#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""
Aplicação Streamlit para gerenciamento de alocações de gasistas.

Funcionalidades:
    - Interface gráfica com campo de pesquisa e botões para aplicar filtro e gerar alocação.
    - Exibição de dados de alocação em uma tabela com destaque de status ("OCUPADO" e "LIVRE").
    - Exportação dos dados filtrados para um arquivo CSV.
    - Customização do layout com aplicação de CSS para definir um fundo com degradê e fonte personalizada.

Requisitos:
    - streamlit
    - pandas
"""

import streamlit as st
import pandas as pd

# Aplicação de CSS customizado para a interface do Streamlit
st.markdown("""
<link href="https://fonts.googleapis.com/css2?family=Roboto+Mono:wght@300;400;700&display=swap" rel="stylesheet">
<style>
/* Aplica o degradê no fundo do site */
.stApp {
    background: linear-gradient(117deg, #004B87 -6.26%, #001221 171.2%) !important;
}
</style>
""", unsafe_allow_html=True)

def color_status(val):
    """
    Define a formatação de cores para a coluna de status na tabela.

    Parâmetros:
        val (str): Valor do status ("OCUPADO", "LIVRE", ou outro).

    Retorna:
        str: Estilo CSS a ser aplicado.
    """
    if val == "OCUPADO":
        return "background-color: #DB504A; color: white;"
    elif val == "LIVRE":
        return "background-color: #69B44A; color: white;"
    return ""

def main():
    """
    Função principal que organiza a interface e a lógica da aplicação Streamlit.

    - Define o layout com container e colunas.
    - Permite a entrada de uma consulta de pesquisa e aplicação de filtro.
    - Exibe os dados de alocação com formatação condicional e possibilita a exportação em CSV.
    """
    with st.container():
        # Definição das colunas para pesquisa e botões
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
    
        # Exemplo de dados de alocação
        data = [
            {"Gasista": "Cleiton", "Zona": "023", "Home Base": "Rua M.M.D.C", "Status": "OCUPADO", "Chamado": "0987653"},
            {"Gasista": "Cleiton", "Zona": "023", "Home Base": "Rua M.M.D.C", "Status": "LIVRE",   "Chamado": "---"},
            {"Gasista": "Cleiton", "Zona": "023", "Home Base": "Rua M.M.D.C", "Status": "OCUPADO", "Chamado": "0988888"},
            {"Gasista": "Cleiton", "Zona": "023", "Home Base": "Rua M.M.D.C", "Status": "LIVRE",   "Chamado": "---"},
        ]
        df = pd.DataFrame(data)
        # Converte os nomes das colunas para letras maiúsculas
        df.columns = [c.upper() for c in df.columns]
    
        # Aplica filtro de pesquisa se o botão "Filtro" for acionado e o campo de pesquisa não estiver vazio
        if filtro and search_query.strip():
            mask = df.apply(lambda row: search_query.lower() in row.astype(str).str.lower().to_string(), axis=1)
            df = df[mask]
    
        # Aplica formatação condicional para destacar o status de cada registro
        styled_df = df.style.applymap(color_status, subset=["STATUS"])
    
        # Exibe o DataFrame estilizado na interface do Streamlit
        st.dataframe(styled_df, use_container_width=True)
    
        # Permite a exportação dos dados para CSV
        csv_data = df.to_csv(index=False).encode("utf-8")
        st.download_button(
            label="Exportar Alocação",
            data=csv_data,
            file_name="alocacao.csv",
            mime="text/csv"
        )

if __name__ == "__main__":
    main()
