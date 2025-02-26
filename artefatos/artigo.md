# Artigo G3 - 100Gas
<br>

## 1. MATERIAIS E MÉTODOS

### 1.1 Materiais e Fonte de dados
<p align="justify">
Para o desenvolvimento desta solução, utilizou-se o histórico de chamados fornecido pela Comgás, contendo informações como data, horário, tipo de ocorrência, gravidade, localização (coordenadas geográficas ou endereços) e etc. Cada chamado foi previamente categorizado de acordo com a zona de atendimento, permitindo a análise estatística e geoespacial dos dados. As principais ferramentas utilizadas para o processamento e análise dos chamados foram:
</p>

- **Linguagens de Programação**: 
  - Java 11.0.26
  - JDK 21.0.6
  - Cypher 2025.01.0
  - Python 3.12.3
- **Ferramentas de Geoprocessamento**: 
  - Ferramentas para manipulação geoespaciais 
  - Ferramenta para geração de mapas interativos.  
- **Infraestrutura Computacional**: 
  - Ambiente local 
  - Nuvem
  - Google Colab
  - GitHub Codespaces
- **IDE de banco de grafos:** 
  - Neo4J 2025.01.0
- **IDE de edição de código:** 
  - Visual Studio Code 1.97.2 
  - Google Colab 1.2.0 
  - IntelliJ IDEA 2024.3.2.2

### 1.2 Métodos:

#### 1.2.1 Método de Alocação de Gasistas por Zona
<p align="justify">
Inicialmente, agregam-se os chamados por região para calcular seu total. Com base nesse total realizamos uma divisão por zona (Z) que diz a porcentagem de chamados que correspondem a cada uma delas. Como na Equação 1:
</p>

$$ \text{Percentual p/ Zona} = \frac{\text{Número de chamados na zona Z}}{\text{Número total de chamados}} \times 100 $$

<div align="right">
  
<sup>**Equação 1**</sup>

</div>

<p align="justify">
A partir desses valores, procede-se à alocação proporcional de gasistas, de forma que, se uma zona representa 5% dos chamados, então 5% do efetivo total de gasistas disponíveis é destinado a essa mesma zona. Este procedimento assegura uma distribuição inicial coerente com a demanda histórica, otimizando a disponibilidade de equipes em relação ao volume de ocorrências.
</p>

### 1.2.2 Clusterização Intra-Zona (K-Means)
<p align="justify">
Após a alocação macro por zona, analisa-se cada zona individualmente para melhor distribuição interna de gasistas. Para isso, utiliza-se o algoritmo de K-Means, que encontra o ponto K mais próximo de todos pontos de chamados com base em suas coordenadas geográficas. O processo de clusterização segue os seguintes passos:

1. **Normalização dos Dados**: padronizam-se as coordenadas (latitude e longitude) quando necessário, de modo a garantir que distâncias entre pontos tenham a mesma escala de comparação.
2. **Definição do Número de Clusters (k)**: Com base nos dados fornecidos pelo parceiro, identificamos que o número de homebases corresponde ao número de gasistas em uma zona. Portanto, definiremos o valor de k pelo número de gasistas em determinada zona.
3. **Execução do K-Means**: os chamados foram agrupados iterativamente, minimizando a soma das distâncias quadráticas dos pontos ao centróide de cada cluster.  
4. **Identificação de Clusters**: cada cluster representa uma região de maior concentração de chamados dentro da zona analisada.
</p>

### 1.2.3 Determinação das Homebases
<p align="justify">
Com os clusters formados, determina-se a posição ideal para as homebases, com foco em minimizar o tempo de deslocamento dos gasistas e maximizar a cobertura de cada cluster. Para tanto, avaliam-se:

- **Centróide**: utiliza-se a média das coordenadas de todos os chamados pertencentes ao cluster;  
- **Pontos de Maior Densidade**: Densidade: complementa-se a análise, aplicando-se métricas de densidade local (ex.: DBSCAN ou mapa de calor) para identificar sub-regiões de maior volume de chamados;  
- **Distância Média**: Define-se a localização final da homebase de forma a reduzir a distância média entre o ponto de partida do gasista e os chamados no cluster.

Assim, cada cluster recebe um gasistas (de acordo com a densidade de chamados ali presente) e uma homebase geograficamente posicionada para otimizar coberturas.
</p>

### 1.2.4 Atualização das Homebases e Alocação por Turnos
<p align="justify">
Visando manter o sistema responsivo às variações de demanda, a aplicação prevê que a cada virada de turno as homebases sejam reavaliadas. Incorporam-se novos dados de chamados ao algoritmo, resultando em nova execução do processo de clusterização e consequente reajuste das posições das homebases. Esse procedimento possibilita uma alocação dinâmica dos gasistas, garantindo que, em cenários de mudança brusca de demanda ou realocação de efetivo, as homebases estejam em locais estratégicos para o atendimento.

Dessa forma, o conjunto de materiais (dados históricos, coordenadas geográficas e ferramentas de análise) e métodos (cálculo de porcentagens por zona, alocação proporcional de gasistas e clusterização via K-Means) fornece uma solução robusta e adaptável para determinar o local ótimo das homebases e a distribuição adequada de equipes em cada turno.
</p>
