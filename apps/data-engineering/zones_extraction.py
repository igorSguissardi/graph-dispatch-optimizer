#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""
Script para processamento dos dados de zonas e fronteiras de atendimento.

Este script realiza as seguintes tarefas:
1. Leitura e filtragem de um arquivo CSV com informações de notas de um ano para
   extrair as zonas de atendimento da Região Metropolitana de São Paulo.
2. Exporta as zonas únicas para um novo arquivo CSV.
3. Define relações de fronteira entre zonas a partir de uma tabela de dados e exporta
   o resultado em formato JSON.

Requisitos:
    - pandas
    - json (módulo padrão do Python)
"""

import pandas as pd
import json

def processar_zonas():
    """
    Processa o arquivo CSV com dados de notas de um ano e extrai as zonas de atendimento 
    pertencentes à Região Metropolitana de São Paulo.
    
    O arquivo CSV de entrada deve conter, no mínimo, as colunas 'Regio' e 'CD_ZONA_ATENDIMENTO'.
    
    A função realiza as seguintes operações:
      - Leitura do arquivo CSV.
      - Filtragem dos registros da Região Metropolitana de São Paulo.
      - Extração e remoção de duplicatas das zonas de atendimento.
      - Exportação das zonas únicas para um novo arquivo CSV.
    
    Returns:
        pd.Series: Série contendo as zonas de atendimento extraídas.
    """
    # Leitura do arquivo CSV com as notas do ano
    df = pd.read_csv("./data/t_notas_um_ano.csv")
    
    # Filtra os registros para a Região Metropolitana de São Paulo
    df = df.query('Regio == "Região Metropolitana de São Paulo"')
    
    # Extrai a coluna de zonas de atendimento e remove duplicatas
    zonas = df["CD_ZONA_ATENDIMENTO"].drop_duplicates()
    
    # Exporta as zonas para um novo arquivo CSV
    pd.DataFrame(zonas).to_csv("./data/zonas.csv", index=False)
    
    return zonas

def gerar_fronteiras():
    """
    Cria um dicionário que representa as relações de fronteira entre zonas de atendimento.
    
    A partir de uma tabela de dados, onde cada linha contém um número representando a zona principal 
    seguido pelos números das zonas adjacentes, o dicionário é preenchido de forma que cada zona esteja 
    associada às suas zonas vizinhas e vice-versa.
    
    Returns:
        dict: Dicionário onde cada chave é o número de uma zona e o valor é uma lista das zonas 
              adjacentes.
    """
    # Tabela de dados: cada linha possui a zona principal seguida pelas zonas adjacentes
    tabela = [
        [47, 52, 53, 54, 49, 48, 55],
        [23, 27, 25, 17, 16, 29],
        [20, 34, 43, 9, 8],
        [38, 45, 22, 42, 41, 124],
        [4, 5, 6, 2, 3, 12],
        [53, 47, 48, 52, 34, 36],
        [41, 21, 13, 28, 44, 38],
        [124, 117, 45, 38],
        [18, 19, 24, 11, 6, 9],
        [22, 3, 41, 21, 2, 38],
        [30, 63, 39, 10, 9, 43],
        [32, 29, 35, 27, 37],
        [24, 19, 17, 25, 18],
        [31, 40, 1, 55, 36, 51],
        [51, 54, 31, 62],
        [1, 40, 42, 2, 5, 31],
        [28, 35, 37, 44, 41, 111],
        [8, 7, 6, 9, 20, 33, 5],
        [37, 64, 39, 29, 32, 28],
        [34, 53, 33, 20, 48],
        [52, 47, 53, 55, 36],
        [10, 30, 39, 25, 19, 9],
        [15, 16, 14, 12, 26],
        [13, 14, 4, 3, 21, 12],
        [12, 11, 4, 6, 15, 14],
        [44, 41, 28],
        [39, 29, 37, 64, 30, 10, 25],
        [42, 1, 38, 2, 110],
        [63, 59, 30, 43],
        [40, 31, 7, 33, 36, 1],
        [64, 37, 30, 39],
        [59, 61, 49, 63, 43],
        [36, 53, 52],
        [7, 8, 40, 33, 5, 1],
        [110, 45, 116, 42],
        [45, 117, 124, 110, 38, 116],
        [14, 12, 13, 26, 28],
        [9, 20, 10, 19, 8, 43],
        [43, 48, 49, 63, 59, 20, 9],
        [29, 39, 32, 23, 37, 30, 34],
        [35, 32, 28],
        [3, 4, 2, 13, 21, 22],
        [26, 27, 16, 15, 14, 28, 23],
        [17, 24, 11, 16, 23, 25],
        [11, 18, 12, 6, 16, 17],
        [49, 47],
        [6, 8, 5, 4, 12, 11, 18],
        [33, 14, 16, 40, 7, 8],
        [16, 11, 15, 17, 23, 26],
        [55, 47, 52],
        [27, 23, 26, 32, 35],
        [21, 13, 3, 22, 41],
        [25, 23, 24, 17, 19, 39, 10],
        [111, 44, 28],
        [19, 10, 25, 24, 18, 9],
        [2, 4, 3, 1, 22, 42],
        [48, 47, 53, 49, 43, 34],
        [5, 4, 7, 1, 6],
        [61, 59, 49, 62],
        [116, 117, 45, 110],
        [117, 116, 124, 45],
        [62, 61, 51],
        [54, 55, 51, 47, 49]
    ]
    
    # Inicializa um dicionário para armazenar as relações de fronteira
    fronteiras = {}
    
    # Preenche o dicionário com as relações de fronteira entre as zonas
    for linha in tabela:
        # O primeiro elemento da linha é a zona principal
        zona_principal = linha[0]
        # Os demais elementos são as zonas adjacentes
        zonas_adjacentes = linha[1:]
        
        # Se a zona principal ainda não estiver no dicionário, inicializa com um conjunto vazio
        if zona_principal not in fronteiras:
            fronteiras[zona_principal] = set()
        
        # Adiciona cada zona adjacente à zona principal e garante a relação bidirecional
        for zona in zonas_adjacentes:
            fronteiras[zona_principal].add(zona)
            if zona not in fronteiras:
                fronteiras[zona] = set()
            fronteiras[zona].add(zona_principal)
    
    # Converte os conjuntos para listas para facilitar a serialização em JSON
    fronteiras_json = {zona: list(adjacentes) for zona, adjacentes in fronteiras.items()}
    
    # Serializa o dicionário para uma string JSON formatada
    json_output = json.dumps(fronteiras_json, indent=4, ensure_ascii=False)
    print(json_output)
    
    return fronteiras_json

def main():
    """
    Função principal que orquestra o processamento dos dados de zonas e fronteiras.
    
    Executa as seguintes etapas:
      1. Processa e exporta as zonas de atendimento a partir de um arquivo CSV.
      2. Gera as relações de fronteira entre zonas e imprime o resultado em formato JSON.
    """
    # Processa as zonas e exporta para CSV
    zonas = processar_zonas()
    
    # Gera e imprime as relações de fronteira entre as zonas
    fronteiras = gerar_fronteiras()

if __name__ == "__main__":
    main()
