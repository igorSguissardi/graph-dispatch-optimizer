#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""
Script: definicao_novas_zonas.py
Objetivo: Otimizar o processo de atendimento de gasistas em chamados emergenciais.
Este script realiza a definição de novas zonas para alocação de gasistas,
através de clusterização e geração de homebases baseadas nos centroides dos clusters.
"""

import os
import pandas as pd

# Importa os algoritmos de clusterização e classificação
from sklearn.cluster import HDBSCAN, KMeans
from sklearn.neighbors import KNeighborsClassifier

# =========================
# Exploração de Dados
# =========================

# Lê os dados do arquivo CSV e remove colunas desnecessárias
df = pd.read_csv('../data-engineering/data/t_notas_um_ano.csv')
df = df.drop(columns=['Gravidade', 'IDNota', 'DatadaNota', 'DS_RUA', 'CD_ZONA_ATENDIMENTO', '#'])
print("Dados carregados com sucesso.")

# =========================
# Região Metropolitana de São Paulo
# =========================

# Filtra os dados para a Região Metropolitana de São Paulo e remove a coluna de região
df_RMS = df.where(df['Regio'] == 'Região Metropolitana de São Paulo').dropna()
df_RMS = df_RMS.drop(columns=['Regio'])

# Aplica o HDBSCAN para identificar clusters (com possíveis ruídos)
hdb = HDBSCAN(min_cluster_size=500, min_samples=7)
hdb.fit(df_RMS)
df_RMS['cluster'] = hdb.labels_
print("Clusterização com HDBSCAN concluída.")

# =========================
# Atribuição de pontos de ruído com KNN
# =========================

# Separa os dados sem ruído e os dados com ruído (cluster == -1)
df_RMS_sem_ruido = df_RMS.where(df_RMS['cluster'] != -1).dropna()
df_RMS_ruido = df_RMS.where(df_RMS['cluster'] == -1).dropna()

# Aplica o KNN para atribuir os pontos de ruído a um cluster existente
knn = KNeighborsClassifier(n_neighbors=5)
knn.fit(df_RMS_sem_ruido[['LATITUDE', 'LONGITUDE']], df_RMS_sem_ruido['cluster'])
df_RMS_ruido['cluster'] = knn.predict(df_RMS_ruido[['LATITUDE', 'LONGITUDE']])

# Une os dados sem ruído e os dados corrigidos
df_RMS = pd.concat([df_RMS_sem_ruido, df_RMS_ruido])
print("Atribuição de ruídos via KNN concluída.")

# =========================
# Filtragem por Região (Limites Geográficos)
# =========================

# Define os limites geográficos da área de interesse
df_RMS = df_RMS[df_RMS['LATITUDE'] < 23.2]
df_RMS = df_RMS[df_RMS['LONGITUDE'] < -46.1]
df_RMS = df_RMS[df_RMS['LONGITUDE'] > -47]
df_RMS = df_RMS[df_RMS['LATITUDE'] > -23.8]
print("Filtragem geográfica aplicada.")

# =========================
# Divisão de Gasistas por Zona
# =========================

# Calcula a proporção de cada cluster em relação ao total
proporcao_clusters = []
cluster_min = int(df_RMS['cluster'].min())
cluster_max = int(df_RMS['cluster'].max())
for i in range(cluster_min, cluster_max):
    proporcao = df_RMS.where(df_RMS['cluster'] == i).dropna().shape[0] / df_RMS.shape[0]
    proporcao_clusters.append(proporcao)

# Calcula a quantidade de gasistas (supondo total de 160) para cada cluster
proporcao_gasistas = [int(round(160 * p)) for p in proporcao_clusters]

# =========================
# Definição das Home Bases nas Novas Zonas
# =========================

# Lista para armazenar os centroides com as informações desejadas
centroides = []

# Para cada cluster, aplica o KMeans para encontrar os centroides (homebases)
for cluster in range(cluster_min, cluster_max):
    df_cluster = df_RMS[df_RMS['cluster'] == cluster]
    
    # Define o número de homebases para essa zona
    n_clusters = proporcao_gasistas[cluster - cluster_min]
    if n_clusters < 1:
        n_clusters = 1  # Garante pelo menos um centroide
    
    kmeans = KMeans(n_clusters=n_clusters, random_state=42)
    kmeans.fit(df_cluster[['LATITUDE', 'LONGITUDE']])
    
    # Adiciona cada centroide encontrado à lista de homebases
    for centroide in kmeans.cluster_centers_:
        centroides.append({
            'LATITUDE': centroide[0],
            'LONGITUDE': centroide[1],
            'zona': cluster
        })

# Cria o DataFrame final com todas as coordenadas dos centroides (homebases)
df_homebases = pd.DataFrame(centroides)

# Salva os resultados em um arquivo CSV
output_csv = '../data-engineering/data/homebases.csv'
df_homebases.to_csv(output_csv, index=False)