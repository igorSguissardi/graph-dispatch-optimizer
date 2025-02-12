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

### e) Limitação do Problema 

No contexto de grafos, as restrições de um problema podem ser tratadas como restrições de conectividade, alocação de recursos ou otimização de caminhos. Em um problema de atendimento de emergência, onde o objetivo é minimizar o tempo de atendimento e garantir uma alocação eficiente dos profissionais (gasistas), as limitações podem ser representadas em termos de fluxo, caminhos mínimos e restrições de capacidade.

### 1. Somente um gasista por chamado e um chamado por gasista (Restrição de capacidade)

Seja $G = (V, E)$ um grafo dirigido onde:
- $V$ é o conjunto de vértices (nós), representando as localizações do sistema, como pontos de emergência ou as áreas onde os gasistas podem ser alocados.
- $E$ é o conjunto de arestas (conexões), representando os caminhos entre as localizações, com custos associados ao tempo de deslocamento.

A restrição de capacidade garante que cada chamado seja atendido por exatamente um gasista e que cada gasista seja alocado a no máximo um chamado.

Para representar essa restrição, definimos $C$ como o conjunto de chamados e $G$ como o conjunto de gasistas. Também definimos $X_{ij}$ como uma variável binária que indica se o gasista $i$ percorre a aresta $(i, j)$.

A restrição de que cada chamado deve ser atendido exatamente uma vez pode ser expressa como:

$$
\sum_{j \in C} X_{ij} = 1, \quad \forall i \in G
$$

Isso garante que, para cada chamado $v \in C$, exatamente um gasista seja alocado.

Além disso, para garantir que um gasista atenda no máximo um chamado, adicionamos a seguinte restrição:

$$
\sum_{i \in G} X_{ij} \leq 1, \quad \forall j \in C
$$

Isso impede que um mesmo gasista seja alocado a mais de um chamado ao mesmo tempo.

### 2. Restrições nos pesos da função objetiva

Baseado em:
 $$ \alpha_{ij} = \frac{d.Z}{G} $$

Onde:

- $d = \text{Distancia entre o gasista e o atendimento em metros} $.
- $G = \text{ Coeficiente de gravidade} $
- $Z = \text{ Coeficiente de zona}$

A restrição que cada variavel deve seguir são:
 - $d >= 0$
 - $ G \in \mathbb{N}\, |\, 1 \le  G \le 3$
 - $ Z \in \mathbb{N}\, |\, 1 \le  Z \le 3$


#### Conclusão
A primeira limitação (um gasista por chamado) pode ser tratada como uma restrição de capacidade no grafo, enquanto a segunda restringe os pesos da função objetiva.


---

## 2. Representação do Problema em um Grafo

### a) Representação Visual do Grafo
- Representação dos nós, arestas e pesos (se existirem).
- Relação dos elementos com o problema modelado.

### b) Indicação de uma Solução Viável
- Apresentação de um caminho, alocação ou fluxo factível dentro do grafo.
- Justificativa para a viabilidade da solução escolhida.
