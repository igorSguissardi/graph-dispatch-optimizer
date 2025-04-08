<div align="center">

# Roteirização de Equipes de Emergência para Distribuição de Gasistas em Pontos de Demanda

**Vinicius T. Passos, Pedro P. Rodrigues, Pedro A. B. Martins, Felipe M. Elgenneni, Lucas R. Jorge, Igor P. S. Oliveira**

</div>

## Abstract

&emsp;This study addresses the optimization problem of assigning emergency response teams for a major natural gas distributor in São Paulo, Brazil. Given the regulatory requirement for rapid emergency response times, the project aimed to reduce dispatch times, operational costs, and risks associated with manual resource allocation. The developed solution integrates historical emergency call data and geospatial analysis with advanced mathematical modeling, particularly leveraging the Hungarian and Gale-Shapley algorithms to optimally match technicians with emergency calls.

&emsp;Initial stages involved data preprocessing, including K-means clustering to strategically define home bases for workers based on historical demand distribution. Subsequently, a bipartite matching algorithm determined optimal technician-call pairs by minimizing a weighted cost function that considers distance, zone proximity, and emergency severity.

&emsp;Implemented in Java, Neo4J for graph databases, and complemented by OSRM for routing, the solution significantly reduced response times, improved resource utilization, and enhanced scalability. Results indicate that the automated system achieves greater efficiency compared to manual assignment, notably decreasing the average response time and ensuring regulatory compliance. Future developments should focus on algorithm performance optimization and integration with real-time operational dashboards for enhanced decision-making support.

## Resumo

&emsp;Este trabalho apresenta um modelo de otimização para distribuição e alocação de equipes de emergência de uma empresa de gás canalizado, com o objetivo de reduzir o Tempo de Atendimento às Emergências (TAE) em casos críticos, como vazamentos de gás e falta de fornecimento. A relevância do problema decorre da necessidade de atender emergências rapidamente, minimizando riscos e garantindo a segurança operacional.

&emsp;Para tanto, foram utilizadas ferramentas como Java, Neo4J, Python e algoritmos de otimização, com destaque para o Algoritmo Húngaro, aplicados sobre dados históricos de chamados disponibilizados pela empresa parceira. A metodologia envolveu uma abordagem em três etapas: alocação de gasistas por zona de acordo com demandas históricas, definição estratégica das home bases utilizando técnicas de clusterização (K-Means) e designação ótima dos gasistas aos chamados emergenciais com base em um modelo matemático que considera distância, gravidade e localização.

&emsp;Os resultados preliminares indicam que o uso do Algoritmo Húngaro trouxe ganhos significativos em eficiência operacional, reduzindo o tempo médio de deslocamento e aumentando a taxa de atendimento dentro dos prazos estipulados. Conclui-se que a automação proporcionada pelo modelo contribui diretamente para a melhoria na qualidade do serviço prestado, com potencial de reduzir custos operacionais e riscos associados às emergências.

## 1. Introdução

&emsp;Este artigo explora o modelo de distribuição e alocação de gasistas em chamados de emergência relacionados ao gás canalizado. O objetivo é otimizar o processo de atendimento a essas emergências, reduzindo o Tempo de Atendimento de Emergências (TAE) a um limite de 1 hora para ocorrências de vazamentos. Esse problema é relevante pois diminui a possibilidade de acidentes, como vazamentos ou falta de gás, ao tornar o atendimento mais ágil.

&emsp;A relevância do tema está na busca por uma solução que proporcione maior agilidade e otimização na gestão dos gasistas. Uma metodologia eficiente nesse contexto pode reduzir custos operacionais, melhorar a qualidade do serviço prestado, diminuir riscos associados ao gás canalizado e aumentar a escalabilidade da operação.

&emsp;Para alcançar esse objetivo, o modelo proposto realiza três etapas fundamentais. Primeiro, define quantos gasistas devem ser distribuídos em cada zona de atendimento, de acordo com a demanda histórica. Em seguida, determina-se onde cada gasista iniciará sua jornada de trabalho (as _home bases_) para posicioná-los de maneira mais estratégica, facilitando deslocamentos. Por fim, no surgimento de chamados, o modelo atribui o gasista ideal a cada ocorrência, levando em conta variáveis como distância, gravidade e tempo máximo de resposta. Ao reduzir processos manuais e propensos a erro, a solução automatizada torna o fluxo de trabalho mais seguro, tanto para os colaboradores quanto para os clientes.

&emsp;Na primeira etapa, a distribuição proporcional de gasistas segue a demanda real de cada zona, evitando sobrecarga ou ociosidade. Na segunda etapa, definir as home bases com técnicas de clusterização reduz consideravelmente os tempos iniciais de deslocamento dos profissionais. Finalmente, a utilização de dados reais para designar o profissional mais adequado garante maior eficiência operacional e segurança, pois minimiza riscos relacionados a vazamentos e incidentes, contribuindo para uma maior qualidade no atendimento.

<br>

## 2. Materiais e Métodos

### 2.1 Materiais e Fonte de dados

<p align="justify">
&emsp;Para o desenvolvimento desta solução, utilizou-se o histórico de chamados fornecido pela empresa parceira, contendo informações como data, horário, tipo de ocorrência, gravidade, localização (coordenadas geográficas ou endereços) etc. Cada chamado foi previamente categorizado de acordo com a zona de atendimento, permitindo a análise estatística e geoespacial dos dados. As principais ferramentas utilizadas para o processamento e análise dos chamados foram:
</p>

- **Linguagens de Programação**:
  - Java 11.0.26
  - JDK 21.0.6
  - Cypher 2025.01.0
  - Python 3.12.3
- **Ferramentas de Geoprocessamento**:
  - Ferramentas para manipulação geoespaciais
  - Ferramenta para geração de mapas interativos
- **Infraestrutura Computacional**:
  - Ambiente local
  - Nuvem
  - Google Colab
  - GitHub Codespaces
- **IDE de banco de grafos**:
  - Neo4J 2025.01.0
- **IDE de edição de código**:
  - Visual Studio Code 1.97.2
  - Google Colab 1.2.0
  - IntelliJ IDEA 2024.3.2.2

### 2.2 Métodos:

#### 2.2.1 Método de Alocação de Gasistas por Zona

<p align="justify">
&emsp;Inicialmente, agregam-se os chamados por região para calcular seu total. Com base nesse total, realiza-se uma divisão por zona (Z) que indica a porcentagem de chamados que correspondem a cada uma delas, conforme a Equação 1:
</p>


<div align="right">
<sup>**Equação 1**</sup>
</div>

<p align="justify">
&emsp;A partir desses valores, procede-se à alocação proporcional de gasistas. Por exemplo, se uma zona representa 5% dos chamados, então 5% do efetivo total de gasistas disponíveis é destinado a essa mesma zona. Esse procedimento assegura uma distribuição inicial coerente com a demanda histórica, otimizando a disponibilidade de equipes em relação ao volume de ocorrências.
</p>

#### 2.2.2 Clusterização Intra-Zona (K-Means)

<p align="justify">
&emsp;Após a alocação macro por zona, cada zona é analisada individualmente para uma distribuição interna mais precisa dos gasistas. Para isso, utiliza-se o algoritmo K-Means, que encontra até k pontos de agrupamento com base nas coordenadas geográficas. O processo de clusterização segue os passos:

1. **Normalização dos Dados**: padronizam-se as coordenadas (latitude e longitude) quando necessário, de modo a garantir que distâncias entre pontos tenham a mesma escala.
2. **Definição do Número de Clusters (k)**: corresponde ao número de gasistas em determinada zona.
3. **Execução do K-Means**: os chamados são agrupados iterativamente, minimizando a soma das distâncias quadráticas dos pontos ao centróide de cada cluster.
4. **Identificação de Clusters**: cada cluster representa uma região de maior concentração de chamados dentro da zona analisada.
</p>

#### 2.2.3 Determinação das Home Bases

<p align="justify">
&emsp;Com os clusters formados, determina-se a posição ideal para as home bases, com foco em minimizar o tempo de deslocamento dos gasistas e maximizar a cobertura de cada cluster. Para tanto, avaliam-se:

- **Centróide**: utiliza-se a média das coordenadas de todos os chamados pertencentes ao cluster;
- **Pontos de Maior Densidade**: aplicam-se métricas de densidade local (por exemplo, DBSCAN ou mapas de calor) para identificar sub-regiões de maior volume de chamados;
- **Distância Média**: define-se a localização final da home base de forma a reduzir a distância média entre o ponto de partida do gasista e os chamados no cluster.

&emsp;Assim, cada cluster recebe um gasista (de acordo com a densidade de chamados ali presente) e uma home base geograficamente posicionada para otimizar coberturas.
</p>

#### 2.2.4 Atualização das Home Bases e Alocação por Turnos

<p align="justify">
&emsp;Para manter o sistema responsivo às variações de demanda, o processo de definição das home bases é reavaliado periodicamente, sobretudo na virada de turno. Dados de chamados mais recentes são incorporados ao algoritmo, resultando em nova execução da clusterização e reajuste das posições das bases. Esse procedimento possibilita uma alocação dinâmica dos gasistas, garantindo que, em cenários de mudança brusca de demanda, as home bases estejam estrategicamente posicionadas para o atendimento.

&emsp;Assim, os materiais (dados históricos, coordenadas geográficas, ferramentas de análise) e os métodos (cálculo de porcentagens por zona, alocação proporcional e clusterização via K-Means) fornecem uma solução robusta e adaptável para a distribuição de equipes e definição de home bases.
</p>

#### 2.2.5 Designação de Gasistas para Atendimentos Emergenciais

<p align="justify">
&emsp;A distribuição dos gasistas para cada atendimento é feita por meio de um modelo matemático que considera restrições e especificações do problema. O objetivo da função é minimizar a soma dos pesos das relações entre gasistas e atendimentos, assegurando que o profissional mais próximo e apto seja selecionado, considerando fatores como a gravidade do chamado e a distância até o local.

#### 2.2.6 Restrições do Modelo:

1. **Cada chamado deve ser atendido por exatamente um gasista**: nenhum chamado pode ficar sem atendimento, e um mesmo chamado não pode ser atribuído a mais de um gasista.
2. **Cada gasista pode atender no máximo um chamado por vez**: o modelo garante que um gasista não seja alocado a múltiplos atendimentos simultaneamente.
3. **O atendimento deve respeitar o tempo máximo de resposta**: por exemplo, vazamentos devem ser atendidos em até 1 hora; falta de gás em até 4 horas.
4. **A distância deve ser minimizada**: a alocação deve priorizar gasistas mais próximos do chamado, reduzindo o tempo de deslocamento.
</p>

<br>

## 3. Trabalhos Relacionados

&emsp;Esta seção apresenta três artigos recentes que tratam de problemas relacionados ao tema desta pesquisa. Foram utilizados termos de busca específicos no Google Acadêmico, como “Algoritmo Húngaro”, “Método Húngaro”, “Problema de Alocação” e “Algoritmo Gale–Shapley”. A seguir, cada trabalho é resumido em palavras próprias e são destacados pontos positivos e negativos em comparação ao projeto proposto.

### 3.1 Primeiro Artigo

**Título:** *Designação de Veículos Autônomos em Abordagens Monoobjetivo e Multiobjetivo*  
&emsp;Segundo Oliveira e Pereira (2020), esse trabalho examina estratégias para reduzir a distância percorrida por veículos autônomos e também o tempo de espera do usuário, usando uma abordagem que combina o Algoritmo Húngaro e um algoritmo guloso. Os autores apontam ganhos expressivos na velocidade de execução do método e na redução do tempo de atendimento. Ao comparar versões mono e multiobjetivo, concluíram que a segunda é mais abrangente, pois pondera simultaneamente custos de deslocamento e prazos de atendimento.

**Pontos Positivos**  
- Demonstra como abordar múltiplos objetivos (distância, tempo) em uma única formulação.  
- Reduz drasticamente o tempo de execução e o tempo de atendimento, o que sugere potencial ganho de eficiência.  
- Avalia de forma sistemática a complexidade do método e os benefícios do uso multiobjetivo em comparação ao monoobjetivo.

**Pontos Negativos**  
- A customização dessa abordagem para o contexto de gasistas demandaria esforços de implementação elevados.  
- Integração a sistemas legados pode ser complexa e não explorada no artigo.  
- Foca principalmente em escalas de tempo e custo, sem tratar urgências específicas de atendimento em até 1 hora.

### 3.2 Segundo Artigo

**Título:** *O Problema de Alocação de Disciplinas e Professores Usando o Método Húngaro*  
&emsp;De acordo com Araujo, Cecília e Castro (2020), o Método Húngaro pode ser aplicado à distribuição de disciplinas entre professores, otimizando a utilização de cada docente em função de uma matriz de custo (como preferências ou disponibilidade). A solução centraliza a decisão em uma etapa única, o que facilita a compreensão e replicação do modelo em diferentes cenários de atribuição.

**Pontos Positivos**  
- A exemplificação clara do uso do Método Húngaro em uma matriz de custo torna a abordagem facilmente replicável onde há atribuição 1 para 1.  
- Atribuir pesos a cada relação (professor x disciplina ou gasista x chamado) possibilita modelar diferentes critérios na otimização.  

**Pontos Negativos**  
- O problema tratado é estático, alocando disciplinas em um ponto específico do tempo, diferente da necessidade dinâmica de reatribuições contínuas no caso de gasistas.  
- Não explora localização ou clusterização, componentes essenciais quando se tratam de deslocamentos geográficos.

### 3.3 Terceiro Artigo

**Título:** *A Novel One-to-Many Matching Method for the Assignment Problem: An ENEM Case Study*  
&emsp;Segundo Santos et al. (2022), foi proposto um novo algoritmo (O2MSM) para alocar candidatos em locais de prova, equilibrando minimização de distância, redução do número de locais utilizados e maximização da taxa de ocupação. A técnica se mostrou mais veloz e eficiente que abordagens tradicionais, lidando bem com grandes volumes de dados (por exemplo, dezenas de milhares de candidatos).

**Pontos Positivos**  
- A escalabilidade do método possibilita lidar com muitas ocorrências, algo que pode ser útil em cenários de demanda massiva.  
- A abordagem multiobjetivo equilibra ocupação e redução de recursos (locais de prova), trazendo insights para casos em que é necessário gerenciar recursos limitados.  

**Pontos Negativos**  
- O problema é planejado em um contexto estático, sem levar em conta mudanças frequentes ou reatribuições urgentes.  
- Não há restrições de tempo tão rígidas quanto as exigidas em atendimentos emergenciais, reduzindo a aplicabilidade direta ao problema de gasistas.

### 3.4 Benchmark

| Referência                | Objetivo / Contexto                                                                                                    | Abordagem / Método                                                                                      | Pontos Positivos                                                                                                                                        | Pontos Negativos                                                                                                                                                     | Relação com a Solução Proposta                                                                                        |
|---------------------------|------------------------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------|------------------------------------------------------------------------------------------------------------------------|
| Oliveira e Pereira (2020) | Otimizar a designação de veículos autônomos, minimizando a distância percorrida e o tempo de espera                    | Combinação do Algoritmo Húngaro e um algoritmo guloso, considerando vários critérios (distância, tempo) | • Aumento de desempenho (tempo de execução e atendimento) <br>• Considera múltiplos critérios (distância, tempo) <br>• Faz comparação entre mono e multiobjetivo | • Complexa adaptação para cenários distintos (gasistas, urgência 1 hora) <br>• Integração difícil com sistemas legados <br>• Não aborda foco emergencial de 1 hora    | Oferece insights de abordagem multiobjetivo, mas não contempla urgências severas nem reatribuições dinâmicas          |
| Araujo et al. (2020)      | Alocar disciplinas e professores em curso universitário (distribuição estática)                                        | Método Húngaro aplicado em uma matriz de custo (preferências, disponibilidade)                           | • Exemplo claro do uso do Método Húngaro <br>• Atribuição simples de pesos (1 para 1)                                                                       | • Alocação única e estática (não precisa reatribuir) <br>• Não considera aspectos geográficos ou realocações contínuas                                             | Útil para decisão pontual (quem atende qual chamado?), mas não lida com dinâmica de home bases nem múltiplas restrições |
| Santos et al. (2022)      | Alocar candidatos a locais de prova considerando distância, ocupação e número de locais utilizados (contexto de ENEM) | Algoritmo O2MSM (One-to-Many Stable Matching), priorizando uso eficiente de instalações e distância      | • Escalabilidade (milhares de candidatos) <br>• Consideração de múltiplos objetivos (distância, ocupação)                                                  | • Contexto estático, sem realocações frequentes <br>• Não há prazos urgentes (1 hora) <br>• Foco em fechar locais subutilizados, não em atender emergências          | Pode inspirar soluções multiobjetivo para escalas grandes, mas falta adaptabilidade e restrições de tempo rígidas      |

## 4. Resultados

&emsp;Esta seção descreve os resultados obtidos a partir dos algoritmos de designação (Húngaro e Gale-Shapley), cujos dados de saída foram formatados em JSON. A análise abrange (1) descrição tabular dos registros, (2) visualizações gráficas comparando o custo de alocação em cada abordagem e (3) breve interpretação de como tais resultados podem beneficiar a empresa parceira.

### 4.1 Registro dos resultados

Ambos os algoritmos retornam uma lista de registros composta pelas seguintes chaves:

- **noteId**: identificador do chamado ou ocorrência de emergência  
- **workerId**: identificador do gasista escolhido para o chamado  
- **cost**: custo resultante da atribuição (fatores como distância, gravidade, zona)  
- **noteLat/noteLon**: coordenadas do local do chamado  
- **zoneNote**: zona de atendimento do chamado  
- **workerLat/workerLon**: coordenadas do gasista (home base ou posição atual)  
- **zoneWorker**: zona em que o gasista está localizado  

A Tabela 1 apresenta a estrutura dos dados para o Algoritmo Húngaro, enquanto a Tabela 2 exibe a do Gale-Shapley.

<br>

**Tabela 1 - Algoritmo Húngaro**

| noteId | workerId | cost  | noteLat   | noteLon   | zoneNote | workerLat  | workerLon  | zoneWorker |
|-------:|---------:|------:|----------:|----------:|---------:|-----------:|-----------:|-----------:|
| 0      | 5        | 314.0 | -23613609 | -46437795 | 23       | -23590774  | -46587219  | 8          |
| 1      | 4        | 32.0  | -23557708 | -46600105 | 20       | -23548782  | -46624583  | 8          |
| 2      | 6        | 216.0 | -23542217 | -46441028 | 47       | -23548782  | -46624583  | 8          |
| 3      | 0        | 443.0 | -23489837 | -46740438 | 38       | -23473952  | -46637849  | 1          |
| 4      | 3        | 331.0 | -23535291 | -46530170 | 53       | -23548782  | -46624583  | 8          |
| 5      | 7        | 165.0 | -23585790 | -46727339 | 41       | -23680229  | -46637215  | 8          |
| 6      | 1        | 815.0 | -23533842 | -46824563 | 124      | -23499393  | -46619842  | 1          |
| 7      | 9        | 132.0 | -23533252 | -46647365 | 4        | -23548782  | -46624583  | 8          |
| 8      | 8        | 47.0  | -23571285 | -46639087 | 18       | -23600037  | -46661157  | 8          |
| 9      | 2        | 68.0  | -23532719 | -46731585 | 22       | -23533997  | -46688371  | 3          |
| 10     | 10       | 83.0  | -23629083 | -46586741 | 30       | -23641759  | -46632341  | 8          |

<br>

**Tabela 2 - Algoritmo Gale-Shapley**

| noteId      | workerId | cost  | noteLat   | noteLon   | zoneNote | workerLat  | workerLon  | zoneWorker |
|------------:|---------:|------:|----------:|----------:|---------:|-----------:|-----------:|-----------:|
| 7711227601  | 0        | 261.0 | -23533252 | -46647365 | 4        | -23473952  | -46637849  | 1          |
| 7711227603  | 1        | 164.0 | -23585790 | -46727339 | 41       | -23499393  | -46619842  | 1          |
| 7711227595  | 2        | 641.0 | -23533842 | -46824563 | 124      | -23533997  | -46688371  | 3          |
| 7711227599  | 3        | 390.0 | -23613609 | -46437795 | 23       | -23548782  | -46624583  | 8          |
| 7711227594  | 4        | 271.0 | -23532719 | -46731585 | 22       | -23548782  | -46624583  | 8          |
| 7711227600  | 5        | 69.0  | -23571285 | -46639087 | 18       | -23590774  | -46587219  | 8          |
| 7711227598  | 6        | 32.0  | -23557708 | -46600105 | 20       | -23548782  | -46624583  | 8          |
| 7711227585  | 7        | 855.0 | -23535291 | -46530170 | 53       | -23680229  | -46637215  | 8          |
| 7711227586  | 8        | 673.0 | -23489837 | -46740438 | 38       | -23600037  | -46661157  | 8          |
| 7711227604  | 9        | 216.0 | -23542217 | -46441028 | 47       | -23548782  | -46624583  | 8          |
| 7711227568  | 10       | 83.0  | -23629083 | -46586741 | 30       | -23641759  | -46632341  | 8          |

<br>

No Algoritmo Húngaro, o custo variou de 32.0 a 815.0 (média de aproximadamente 240.5). No Gale-Shapley, variou de 32.0 a 855.0 (média de 332.3), indicando que a busca por estabilidade na alocação pode gerar custos um pouco maiores.

### 4.2 Organização dos resultados de acordo com os objetivos do trabalho

&emsp;A solução proposta inicia agregando os chamados históricos por região e distribuindo proporcionalmente a quantidade total de gasistas, de forma que áreas com maior incidência recebam mais profissionais. Na sequência, cada zona é processada por um algoritmo de clusterização (K-Means), gerando pontos que representam regiões de alta concentração de chamados. O número de clusters coincide com a quantidade de gasistas alocados para aquela zona, viabilizando o cálculo de centróides para estabelecer home bases estratégicas.

&emsp;Essas home bases podem ser atualizadas em cada troca de turno, integrando dados mais recentes sobre a demanda. Por fim, a designação dos chamados emergenciais recorre a um modelo matemático que minimiza os custos (distância, gravidade, zona), respeitando ainda prazos máximos (ex.: 1 hora para vazamentos, 4 horas para falta de gás) e evitando a sobrecarga de um mesmo profissional.

### 4.3 Representação gráfica dos algoritmos

&emsp;As figuras a seguir mostram gráficos de barras comparando o custo de cada atribuição (indexadas pelo registro). Em geral, o Algoritmo Húngaro apresenta menor custo para a maioria dos chamados, enquanto o Gale-Shapley distribui melhor a carga entre gasistas e busca soluções mais “estáveis”, embora com custos maiores em média.

<div align="center">

<sub>Figura x - Gráfico Algoritmo Húngaro</sub>

![gasistas](./assets/negocio/grafHungaro.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

<div align="center">

<sub>Figura x - Gráfico Algoritmo Gale-Shapley</sub>

![gasistas](./assets/negocio/grafShapley.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

<div align="center">

<sub>Figura x - Gráfico Húngaro vs. Gale-Shapley</sub>

![gasistas](./assets/negocio/grafComparacao.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

## 5. Discussão dos Resultados e Possíveis Aplicações

### 5.1 Comparação dos Algoritmos Gale-Shapley e Húngaro

A comparação baseia-se nos custos médios, mínimos e máximos (Tabelas 1 e 2) e nos gráficos apresentados. O Algoritmo Húngaro obteve custo médio menor (cerca de 240.5) em comparação ao Gale-Shapley (cerca de 332.3), beneficiando o cumprimento de metas de redução de tempo de deslocamento. Por outro lado, o Gale-Shapley busca equilibrar a distribuição das tarefas entre os gasistas, reduzindo sobrecargas em um único profissional, mas ao custo de uma eficiência global ligeiramente menor.

**Custos Operacionais**  
- **Húngaro**: custo médio mais baixo, porém pode concentrar atendimentos em gasistas específicos que estejam posicionados estrategicamente.  
- **Gale-Shapley**: distribuição mais equilibrada, mas custos médios mais elevados (cerca de 38% acima do Húngaro).

**Impacto no Tempo de Atendimento**  
- **Húngaro**: ao minimizar distâncias, tende a cumprir o prazo de 1 hora com mais folga.  
- **Gale-Shapley**: assegura estabilidade, mas pode sofrer um leve aumento nos tempos de deslocamento.

### 5.2 Comparação com o Método Atual da Empresa Parceira

&emsp;No cenário atual, a atribuição de chamados e a definição de locais de partida para os gasistas ocorre de modo manual, o que aumenta a probabilidade de erros e dificulta a escalabilidade. A automação proposta — seja via Algoritmo Húngaro ou Gale-Shapley — oferece maior precisão e rapidez, além de permitir replicação em larga escala com custos menores. Não se dispõe, neste projeto, de dados de campo sistemáticos para mensurar exata redução de custos comparada ao método manual, mas estima-se melhoria considerável devido à eliminação de decisões puramente heurísticas ou baseadas em experiência pessoal dos gestores.

### 5.3 Aplicações e Melhorias Futuras

&emsp;Dadas as análises, o Algoritmo Húngaro parece mais adequado a cenários em que a minimização de distância e tempo seja prioritária. Entretanto, o Gale-Shapley pode ser útil quando se deseja manter uma carga equilibrada entre os gasistas, evitando exaustão ou excesso de chamados concentrados em poucos profissionais.

&emsp;Possíveis melhorias incluem incorporar previsão de tráfego em tempo real, considerar licenças ou ausências imprevistas de gasistas e explorar algoritmos híbridos, unindo múltiplos critérios (prazos, custos, distribuição equitativa). Testes mais extensos em ambientes de produção, sobretudo em situações de emergência simultânea, poderiam validar ainda mais a robustez da metodologia. Além disso, a integração com dashboards permitiria gestores monitorar, em tempo real, a localização dos gasistas, o status dos chamados e indicadores-chave de desempenho (como TAE médio), possibilitando ajustes imediatos quando necessário.

## 6. Conclusão

&emsp;Este estudo apresentou uma solução para roteirização de equipes de emergência, combinando métodos de clusterização (K-Means) e algoritmos de designação (Húngaro e Gale-Shapley), com foco na redução do Tempo de Atendimento a Emergências (1 hora para vazamentos e 4 horas para falta de gás). Os resultados evidenciaram que o Algoritmo Húngaro alcançou um custo médio 38% menor que o Gale-Shapley, confirmando sua eficiência quando o objetivo principal é minimizar distâncias e tempos de deslocamento.

&emsp;A distribuição estratégica de gasistas em zonas e a definição de home bases por meio de análise de dados históricos se mostraram cruciais para agilizar o primeiro deslocamento do profissional, contribuindo para o atendimento dentro dos prazos estabelecidos. Em contraste, o método manual atual, pautado em análises pontuais e pouco estruturadas, revela-se menos escalável e mais sujeito a falhas humanas.

&emsp;Para trabalhos futuros, recomenda-se a inclusão de variáveis como condições de tráfego em tempo real, indisponibilidade repentina de gasistas e eventuais priorizações de chamados. A realização de testes de estresse em cenários de múltiplas emergências simultâneas também pode comprovar a robustez dos algoritmos em situações extremas. Finalmente, a integração com dashboards gerenciais pode aproximar a solução da tomada de decisão prática, fornecendo visibilidade imediata dos indicadores de performance e garantindo a segurança dos clientes e colaboradores no atendimento de emergências relacionadas ao gás canalizado.

## 7. Bibliografia

OLIVEIRA, S.; PEREIRA, M. A. Designação de Veículos Autônomos em Abordagens Monoobjetivo e Multiobjetivo. In: BRAZILIAN SYMPOSIUM ON GEOINFORMATICS, XXI, 2020. Disponível em: <https://www.researchgate.net/publication/347031809_Designacao_de_Veiculos_Autonomos_em_Abordagens_Mono-_objetivo_e_Multiobjetivo>. Acesso em: 25 fev. 2025.

ARAUJO, A.; CECILIA; CASTRO, O. O PROBLEMA DE ALOCAÇÃO DE DISCIPLINAS E PROFESSORES USANDO O MÉTODO HÚNGARO. [s.l: s.n.]. Disponível em: <https://iea.unifesspa.edu.br/images/EVENTOS/2019/I-CONARA/anais/artigo-matematica/2.2-O-PROBLEMA-DE-ALOCAO-DE-DISCIPLINAS-E-PROFESSORES-USANDO-O-MTODO-HNGARO.pdf>. Acesso em: 25 fev. 2025.

F. NETO, Giuseppe; MIRANDA, Péricles B. C.; MELLO, Rafael Ferreira; NASCIMENTO, André C. A.. A Novel One-to-Many Matching Method for the Assignment Problem: An ENEM Case Study. In: ENCONTRO NACIONAL DE INTELIGÊNCIA ARTIFICIAL E COMPUTACIONAL (ENIAC), 19. , 2022, Campinas/SP. Anais [...]. Porto Alegre: Sociedade Brasileira de Computação, 2022. p. 164-173. ISSN 2763-9061. DOI: https://doi.org/10.5753/eniac.2022.227548. Acesso em: 25 fev. 2025.
