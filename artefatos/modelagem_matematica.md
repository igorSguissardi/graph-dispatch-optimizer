# Modelagem e Representação do Problema

## 1. Modelagem do Problema

### a) Contexto do Problema (Peso 1)
- Qual o contexto do problema de otimização a ser modelado no âmbito do projeto?

### b) Dados Disponíveis e Relevantes (Peso 1)
- Quais dados disponíveis são relevantes para a modelagem matemática do problema?
- Foco na identificação de dados específicos que influenciem diretamente o modelo.

### c) Objetivo da Modelagem Matemática (Peso 1)
- Qual o objetivo da modelagem matemática em termos de representação e solução do problema proposto?
- O objetivo aqui está relacionado à modelagem matemática, como otimizar processos ou prever um comportamento.

### d) Tomada de Decisão e Variáveis do Modelo (Peso 2)
- Qual a tomada de decisão do problema proposto?
- Quais são as variáveis de decisão no modelo proposto?
- Como essas variáveis influenciam a solução otimizada?

### e) Limitação do Problema (Peso 2)
# Introdução

No contexto de grafos, as restrições de um problema podem ser tratadas como restrições de conectividade, alocação de recursos ou otimização de caminhos. Em um problema de atendimento de emergência, onde o objetivo é minimizar o tempo de atendimento e garantir uma alocação eficiente dos profissionais (gasistas), as limitações podem ser representadas em termos de fluxo, caminhos mínimos e restrições de capacidade. A modelagem matemática pode ajudar a encontrar soluções ótimas ou aproximadas que satisfaçam essas restrições.

# Modelagem Matemática

## 1. Somente um gasista por chamado (Restrição de capacidade)

Seja \( G = (V, E) \) um grafo dirigido onde:
- \( V \) é o conjunto de vértices (nós), representando as localizações do sistema, como pontos de emergência ou as áreas onde os gasistas podem ser alocados.
- \( E \) é o conjunto de arestas (conexões), representando os caminhos entre as localizações, com custos associados ao tempo de deslocamento.

A restrição de ter somente um gasista por chamado pode ser representada com um fluxo máximo \( f \) no grafo, onde cada chamada é atendida por um único gasista. Em termos de fluxo, a restrição seria:

\[
\sum_{e \in E} f(e) \leq 1
\]

onde \( f(e) \) é o fluxo em cada aresta \( e \), representando a alocação do gasista em cada chamado. Esse fluxo deve ser no máximo 1 para garantir que apenas um gasista seja alocado por chamado.

## 2. Tempo de Atendimento à Emergência (TAE) médio abaixo de 1 hora (Restrição de otimização de caminho e localização)

A restrição do TAE médio ser abaixo de 1 hora pode ser modelada como uma otimização de caminho no grafo. Dado que o tempo de atendimento é uma função do tempo de deslocamento entre as localizações, a solução ideal seria encontrar o caminho mais curto entre as fontes (onde a emergência ocorre) e os destinos (onde o gasista está localizado), minimizando o tempo total.

Definindo \( t(u, v) \) como o tempo de deslocamento entre os vértices \( u \) e \( v \), e \( d(u) \) como o tempo de atendimento para o vértice \( u \), a restrição do TAE pode ser modelada por:

\[
\text{TAE média} = \frac{\sum_{u \in V} d(u)}{|V|}
\]

Onde \( d(u) \) é o tempo total de atendimento no vértice \( u \), que depende do tempo de deslocamento \( t(u, v) \) e do tempo de serviço. Para que o TAE médio seja inferior a 1 hora, deve-se garantir:

\[
\frac{\sum_{u \in V} d(u)}{|V|} < 1
\]

Além disso, existe uma restrição de localização, já que devemos alocar as homebases (locais de base dos gasistas) de forma a garantir que não haja áreas "vazias", ou seja, todas as áreas precisam ser cobertas por um gasista. Para isso, devemos assegurar que cada ponto de emergência tenha um gasista disponível dentro de uma distância máxima \( D \), que pode ser modelada pela seguinte condição:

\[
\forall u \in V, \exists h \in H \text{ tal que } t(u, h) \leq D
\]

Onde \( H \) é o conjunto de homebases, e \( t(u, h) \) é o tempo de deslocamento entre o ponto de emergência \( u \) e uma homebase \( h \). Assim, garantimos que cada ponto de emergência tenha uma cobertura sem deixar áreas desassistidas.

O objetivo é minimizar o tempo total \( d(u) \) através de um algoritmo de caminho mínimo, para garantir que o tempo de deslocamento e o tempo de atendimento sejam reduzidos, e que a alocação das homebases seja feita de forma a cobrir toda a área de atendimento.

# Conclusão
A primeira limitação (um gasista por chamado) pode ser tratada como uma restrição de capacidade no grafo, enquanto a segunda limitação (TAE abaixo de 1 hora) envolve a otimização de um caminho mínimo com custos associados ao tempo de deslocamento e tempo de serviço. Esse modelo matemático, com base em grafos, permite encontrar soluções que atendam tanto à alocação de recursos quanto à otimização do tempo de atendimento.



---

## 2. Representação do Problema em um Grafo

### a) Representação Visual do Grafo (Peso 2)
- Representação dos nós, arestas e pesos (se existirem).
- Relação dos elementos com o problema modelado.

### b) Indicação de uma Solução Viável (Peso 1)
- Apresentação de um caminho, alocação ou fluxo factível dentro do grafo.
- Justificativa para a viabilidade da solução escolhida.
