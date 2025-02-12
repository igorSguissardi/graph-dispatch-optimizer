# Modelagem e Representação do Problema

## 1. Modelagem do Problema

### a) Contexto do Problema
&nbsp;&nbsp;&nbsp;&nbsp;O problema está relacionado à distribuição eficiente de gasistas nos chamados abertos por clientes da empresa Comgás. A empresa secciona as cidades em zonas para distribuir os gasistas de maneira eficiente, garantindo a redução do tempo de atendimento. Atualmente, graças à regulamentação, eles precisam cumprir com o TAE (Tempo de Atendimento à Emergência) de uma hora para vazamentos e quatro horas para falta de gás. A Comgás conta com quase cem municípios e mais de duzentos e cinquenta gasistas.

Podemos ainda dividir nossa solução de duas maneiras:
1) Alocar dinamicamentos os gasistas nos atendimentos (Modelo escolhido inicialmente)
2) Alocar as home bases doas gasistas de maneira a maximizar a eficiência.

A solução abordada pelo parceiro se relaciona principalmente com o método [1 )].

### b) Dados Disponíveis e Relevantes

&emsp;Para desenvolver a nossa modelagem matemática, é fundamental identificar e utilizar os dados mais relevantes que foram disponibilizados pelo parceiro. Como a escolha das variáveis de entrada impacta diretamente a qualidade da solução obtida, é preciso que esses dados estejam relacionados com fatores que influenciam a otimização do processo de alocação de gasistas. Dito isso, segue uma tabela com os tipos de dados que foram disponibilizados pela Comgás e que têm relevância no processo de alocação de gasistas, junto com suas respectivas explicações.

| **Tipo de Dado**                          | **Explicação** |
|-------------------------------------------|---------------|
| TAE (Tempo de Atendimento à Emergência).  | Tempo mínimo dado à Comgás para que uma equipe chegue ao local de uma ocorrência, podendo ser de uma hora para vazamentos e quatro horas para falta de gás. |
| Gravidade da ocorrência.                  | Durante o recebimento de um chamado por ligação, um profissional da Comgás define o nível de gravidade da ocorrência. Pode ser A (mais grave), B ou C (menos grave). |
| Zona de Atendimento do Gasista.           | Zona de atendimento da Comgás na qual o gasista está localizado. |
| Horário de Trabalho dos Gasistas.         | Horário do dia em que o gasista está trabalhando e pode receber chamados. |
| Subcategoria dos Chamados.                | A categoria do chamado, podendo ser vazamento na rede, vazamento interno ou falta de gás. Afeta diretamente a TAE. |
| _Home Base_ do Gasista.                   | Localidade na qual o gasista inicia seu horário de trabalho. |
| Endereço do Atendimento.                  | Endereço do local da ocorrência. Após a conclusão do chamado, essa será uma referência para a localização do gasista. |



### c) Objetivo da Modelagem Matemática
- Qual o objetivo da modelagem matemática em termos de representação e solução do problema proposto?
- O objetivo aqui está relacionado à modelagem matemática, como otimizar processos ou prever um comportamento.

### d) Tomada de Decisão e Variáveis do Modelo
- Qual a tomada de decisão do problema proposto?
- Quais são as variáveis de decisão no modelo proposto?
- Como essas variáveis influenciam a solução otimizada?

### e) Limitação do Problema (Peso 2)

No contexto de grafos, as restrições de um problema podem ser tratadas como restrições de conectividade, alocação de recursos ou otimização de caminhos. Em um problema de atendimento de emergência, onde o objetivo é minimizar o tempo de atendimento e garantir uma alocação eficiente dos profissionais (gasistas), as limitações podem ser representadas em termos de fluxo, caminhos mínimos e restrições de capacidade.

#### 1. Somente um gasista por chamado (Restrição de capacidade)

Seja  G = (V, E)  um grafo dirigido onde:
- V  é o conjunto de vértices (nós), representando as localizações do sistema, como pontos de emergência ou as áreas onde os gasistas podem ser alocados.
- E  é o conjunto de arestas (conexões), representando os caminhos entre as localizações, com custos associados ao tempo de deslocamento.

A restrição de ter somente um gasista por chamado pode ser representada com um fluxo máximo  f no grafo, onde cada chamada é atendida por um único gasista. Em termos de fluxo, a restrição seria:

$$
\sum_{e \in E} f(e) \leq 1
$$

onde f(e) é o fluxo em cada aresta e, representando a alocação do gasista em cada chamado. Esse fluxo deve ser no máximo 1 para garantir que apenas um gasista seja alocado por chamado.

#### 2. Tempo de Atendimento à Emergência (TAE) médio abaixo de 1 hora (Restrição de otimização de caminho)

A restrição do TAE médio ser abaixo de 1 hora pode ser modelada como uma otimização de caminho no grafo. Dado que o tempo de atendimento é uma função do tempo de deslocamento entre as localizações, a solução ideal seria encontrar o caminho mais curto entre as fontes (onde a emergência ocorre) e os destinos (onde o gasista está localizado), minimizando o tempo total.

Definindo t(u, v) como o tempo de deslocamento entre os vértices u e v \), e d(u) como o tempo de atendimento para o vértice u \), a restrição do TAE pode ser modelada por:

$$
\text{TAE média} = \frac{\sum_{u \in V} d(u)}{|V|}
$$

Onde d(u) é o tempo total de atendimento no vértice u \), que depende do tempo de deslocamento t(u, v) e do tempo de serviço. Para que o TAE médio seja inferior a 1 hora, deve-se garantir:

$$
\frac{\sum_{u \in V} d(u)}{|V|} < 1
$$

O objetivo é minimizar o tempo total d(u) através de um algoritmo de caminho mínimo (como o algoritmo de Dijkstra ou Bellman-Ford) para garantir que o tempo de deslocamento e o tempo de atendimento sejam reduzidos.


#### Conclusão
A primeira limitação (um gasista por chamado) pode ser tratada como uma restrição de capacidade no grafo, enquanto a segunda limitação (TAE abaixo de 1 hora) envolve a otimização de um caminho mínimo com custos associados ao tempo de deslocamento e tempo de serviço. Esse modelo matemático, com base em grafos, permite encontrar soluções que atendam tanto à alocação de recursos quanto à otimização do tempo de atendimento.


---

## 2. Representação do Problema em um Grafo

### a) Representação Visual do Grafo
- Representação dos nós, arestas e pesos (se existirem).
- Relação dos elementos com o problema modelado.

### b) Indicação de uma Solução Viável
- Apresentação de um caminho, alocação ou fluxo factível dentro do grafo.
- Justificativa para a viabilidade da solução escolhida.
