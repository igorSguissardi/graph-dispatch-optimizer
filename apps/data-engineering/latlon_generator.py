#!/usr/bin/env python
# -*- coding: utf-8 -*-
"""
Módulo para geração de pontos aleatórios dentro de um triângulo definido por coordenadas geográficas.
Também integra esses pontos a um DataFrame existente e salva o resultado em um arquivo CSV.

Requisitos:
    - geopy
    - pandas
    - numpy
"""

import random
import numpy as np
import pandas as pd
from geopy.distance import geodesic  # Importado para possíveis cálculos de distância geográfica

def random_point_in_triangle(p1, p2, p3):
    """
    Gera um ponto aleatório dentro de um triângulo definido por três coordenadas geográficas.

    O método utiliza uma combinação linear das coordenadas de p1, p2 e p3,
    garantindo que o ponto esteja dentro do triângulo. Se a soma dos coeficientes 
    gerados aleatoriamente ultrapassar 1, eles são ajustados para manter o ponto no interior.

    Parameters:
        p1 (tuple): Coordenada (latitude, longitude) do primeiro vértice do triângulo.
        p2 (tuple): Coordenada (latitude, longitude) do segundo vértice do triângulo.
        p3 (tuple): Coordenada (latitude, longitude) do terceiro vértice do triângulo.

    Returns:
        tuple: Uma tupla contendo a latitude e longitude do ponto gerado.
    """
    r1, r2 = random.random(), random.random()
    if r1 + r2 > 1:
        r1, r2 = 1 - r1, 1 - r2

    lat = p1[0] + r1 * (p2[0] - p1[0]) + r2 * (p3[0] - p1[0])
    lon = p1[1] + r1 * (p2[1] - p1[1]) + r2 * (p3[1] - p1[1])
    return (lat, lon)

def generate_points_in_triangle(p1, p2, p3, num_points=10):
    """
    Gera uma lista de pontos aleatórios dentro do triângulo definido pelos vértices p1, p2 e p3.

    Parameters:
        p1 (tuple): Coordenada (latitude, longitude) do primeiro vértice.
        p2 (tuple): Coordenada (latitude, longitude) do segundo vértice.
        p3 (tuple): Coordenada (latitude, longitude) do terceiro vértice.
        num_points (int, optional): Número de pontos a serem gerados. Valor padrão é 10.

    Returns:
        list: Lista de tuplas, onde cada tupla representa um ponto (latitude, longitude) no triângulo.
    """
    return [random_point_in_triangle(p1, p2, p3) for _ in range(num_points)]

# Exemplo de uso:
if __name__ == "__main__":
    # Definição dos vértices do triângulo (coordenadas geográficas)
    p1 = (-23.486408, -46.787377)
    p2 = (-23.698379, -46.627569)
    p3 = (-23.507575, -46.443026)

    # Geração de 129 pontos aleatórios dentro do triângulo
    random_points = generate_points_in_triangle(p1, p2, p3, num_points=129)
    
    # Criação de um DataFrame com os pontos gerados
    df_points = pd.DataFrame(random_points)
    
    # Leitura de um DataFrame existente a partir de um arquivo CSV
    df = pd.read_csv("./data/home_bases.csv")
    
    # Junta os pontos gerados ao DataFrame lido (anexa as colunas de latitude e longitude)
    df = df.join(df_points)
    
    # Renomeia as colunas geradas para "latitude" e "longitude"
    df = df.rename(columns={0: "latitude", 1: "longitude"})
    
    # Salva o DataFrame resultante em um novo arquivo CSV
    df.to_csv('./data/home_bases_latlon_gen.csv', index=False)
