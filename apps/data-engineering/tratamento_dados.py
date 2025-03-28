#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""
Script para processamento e visualização de dados de Home Bases.

Funcionalidades:
    - Leitura de um arquivo JSON contendo informações sobre as Home Bases.
    - Limpeza dos dados, removendo registros com informações ausentes ou inválidas.
    - Extração dos horários de trabalho (início e fim) a partir de uma string.
    - Normalização dos nomes das colunas, removendo caracteres especiais e espaços.
    - Conversão dos dados de latitude e longitude para formato numérico.
    - Geração e exibição de um gráfico de dispersão com a localização geográfica das Home Bases.
    - Salvamento dos dados processados em um arquivo CSV.

Requisitos:
    - pandas
    - matplotlib
"""

import pandas as pd
import matplotlib.pyplot as plt

def extrair_horarios(horario):
    """
    Extrai os horários de início e fim de uma string no formato 'HH:MM às HH:MMh'.

    A função tenta separar a string utilizando o delimitador " às " e,
    depois remove o caractere 'h' do horário de fim. Caso ocorra algum erro 
    (por exemplo, se o formato não for o esperado), retorna (None, None).

    Parameters:
        horario (str): String contendo o horário de trabalho.

    Returns:
        tuple: (hora_inicio, hora_fim) se a extração for bem-sucedida; 
               caso contrário, (None, None).
    """
    try:
        partes = horario.split(" às ")
        hora_inicio = partes[0].strip()
        # Remove o caractere 'h' do horário de fim e remove espaços em branco
        hora_fim = partes[1].replace("h", "").strip()
        return hora_inicio, hora_fim
    except Exception as e:
        # Em caso de erro, log de exceção poderia ser adicionado
        return None, None

def main():
    # Leitura do arquivo JSON contendo os dados das Home Bases
    df_hb = pd.read_json('./data/homebases-lat-lon.json')
    
    # Remover registros com valores ausentes em colunas essenciais e registros com 'N/A' em coordenadas
    df_hb = df_hb.dropna(subset=['Nome', 'Home Base', 'Horário de trabalho', 'Zona HB', 'LATITUDE', 'LONGITUDE'])
    df_hb = df_hb[df_hb['LATITUDE'] != 'N/A']
    df_hb = df_hb[df_hb['LONGITUDE'] != 'N/A']
    
    # Selecionar apenas as colunas relevantes
    df_hb = df_hb[['Nome', 'Home Base', 'Horário de trabalho', 'Zona HB', 'LATITUDE', 'LONGITUDE']]
    
    # Extrair horários de início e fim, criando novas colunas 'hora_inicio' e 'hora_fim'
    df_hb[['hora_inicio', 'hora_fim']] = df_hb['Horário de trabalho'].apply(
        lambda x: pd.Series(extrair_horarios(str(x)))
    )
    
    # Normalizar os nomes das colunas removendo caracteres especiais e espaços
    df_hb.columns = df_hb.columns.str.replace(r'[^a-zA-Z0-9_]', '', regex=True).str.replace(' ', '_')
    
    # Salvar os dados processados em um novo arquivo CSV
    df_hb.to_csv('./data/t_home_bases.csv', index=False)
    
    # Converter as colunas de LATITUDE e LONGITUDE para valores numéricos
    df_hb['LATITUDE'] = pd.to_numeric(df_hb['LATITUDE'], errors='coerce')
    df_hb['LONGITUDE'] = pd.to_numeric(df_hb['LONGITUDE'], errors='coerce')
    
    # Criação do gráfico de dispersão para visualizar a distribuição geográfica
    plt.figure(figsize=(10, 6))
    plt.scatter(df_hb['LONGITUDE'], df_hb['LATITUDE'], c='red', alpha=0.6, edgecolors='k')
    plt.xlabel("Longitude")
    plt.ylabel("Latitude")
    plt.title("Distribuição Geográfica das Home Bases")
    plt.grid()
    plt.show()
    
    # Exibe o DataFrame resultante (em ambiente interativo, como Jupyter Notebook)
    print(df_hb)

if __name__ == "__main__":
    main()
