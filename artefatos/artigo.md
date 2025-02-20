# Artigo G3 - 100Gas
<br>

## 1. MATERIAIS E MÉTODOS

### Materiais e Fonte de dados
Para o desenvolvimento desta solução, utilizou-se o histórico de chamados fornecido pela Comgás, contendo informações como data, horário, tipo de ocorrência e localização (coordenadas geográficas ou endereços). Cada chamado foi previamente categorizado de acordo com a zona de atendimento, permitindo a análise estatística e geoespacial dos dados. As principais ferramentas utilizadas para o processamento e análise dos chamados foram:

- **Linguagens de Programação**: Java.  
- **Ferramentas de Geoprocessamento**: ferramentas para manipulação de dados geoespaciais e a geração de mapas interativos.  
- **Infraestrutura Computacional**: ambiente local ou em nuvem (por exemplo, Google Colab ou servidor interno da Comgás) para processamento dos algoritmos de clusterização.

### 3.2 Método de Alocação de Gasistas por Zona
Inicialmente, os chamados históricos foram agregados por zona (Z) a fim de quantificar o total de demandas em cada região. Com base nesses totais, calculou-se a respectiva porcentagem de chamados por zona (Z), de acordo com a Equação (1):

$$ \% Z = \frac{\text{Numero de chamados na zona Z}}{\text{Numero total de chamados}} \times 100 $$

<p align="center">
  <img src="./assets/matematica/formula1.png" width="300">
</p>

A partir desses valores, procedeu-se à alocação proporcional de gasistas, de forma que, se uma zona representa 5% dos chamados, então 5% do efetivo total de gasistas disponíveis é destinado a essa mesma zona. Este procedimento assegura uma distribuição inicial coerente com a demanda histórica, otimizando a disponibilidade de equipes em relação ao volume de ocorrências.

### 3.3 Clusterização Intra-Zona (K-Means)
Após a alocação macro por zona, cada zona foi analisada individualmente para melhor distribuição interna de gasistas. Para isso, utilizou-se o algoritmo de K-Means, que agrupa os pontos de chamados em *clusters* com base em suas coordenadas geográficas. O processo de clusterização seguiu os seguintes passos:

1. **Normalização dos Dados**: as coordenadas (latitude e longitude) foram padronizadas quando necessário, de modo a garantir que distâncias entre pontos tivessem a mesma escala de comparação.  
2. **Definição do Número de Clusters (k)**: a determinação de *k* considerou o tamanho e a densidade de cada zona, assim como o número de chamados.  
3. **Execução do K-Means**: os chamados foram agrupados iterativamente, minimizando a soma das distâncias quadráticas dos pontos ao centróide de cada cluster.  
4. **Identificação de Clusters**: cada cluster representou uma região de maior concentração de chamados dentro da zona analisada.

### 3.4 Determinação das Homebases
Com os *clusters* formados, determinou-se a posição ideal para as *homebases*, com foco em minimizar o tempo de deslocamento dos gasistas e maximizar a cobertura de cada cluster. Para tanto, foram avaliados:

- **Centróide**: utilizando a média das coordenadas de todos os chamados pertencentes ao cluster;  
- **Pontos de Maior Densidade**: complementando a análise, aplicaram-se métricas de densidade local (ex.: DBSCAN ou mapa de calor) para identificar sub-regiões de maior volume de chamados;  
- **Distância Média**: a localização final da *homebase* foi definida de forma a reduzir a distância média entre o ponto de partida do gasista e os chamados no cluster.

Assim, cada cluster recebeu um número proporcional de gasistas (de acordo com a densidade de chamados ali presente) e uma *homebase* geograficamente posicionada para otimizar coberturas.

### 3.5 Atualização das Homebases e Alocação por Turnos
Visando manter o sistema responsivo às variações de demanda, a aplicação prevê que a cada virada de turno as *homebases* sejam reavaliadas. Novos dados de chamados são incorporados ao algoritmo, resultando em nova execução do processo de clusterização e consequente reajuste das posições das *homebases*. Esse procedimento possibilita uma alocação dinâmica dos gasistas, garantindo que, em cenários de mudança brusca de demanda ou realocação de efetivo, as *homebases* estejam em locais estratégicos para o atendimento.

Dessa forma, o conjunto de materiais (dados históricos, coordenadas geográficas e ferramentas de análise) e métodos (cálculo de porcentagens por zona, alocação proporcional de gasistas e clusterização via K-Means) fornece uma solução robusta e adaptável para determinar o local ótimo das *homebases* e a distribuição adequada de equipes em cada turno.
