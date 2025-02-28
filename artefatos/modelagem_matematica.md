# Modelagem e Representação do Problema

## 1. Modelagem do Problema

### a) Contexto do Problema

&emsp;A Comgás tem como necessidade cumprir a TAE (Tempo de Atendimento à Emergência) em caso de qualquer chamado emergencial feito por um de seus clientes, ou seja, em caso de alguma emergência, como vazamentos, por exemplo, nossos parceiros devem enviar um gasista em até uma hora do momento de chamado. Dito isso, existem diversas formas pelas quais o tempo de atendimento pode ser otimizado e reduzido. Em função disso a nossa solução pode se dividir em três estágios de aplicação demonstrados a seguir:

#### Pré-processamento de Dados

- Alocar a quantidade correta de gasista nas diferentes zonas, considerando a quantidade de chamados abertos no passado (PROBLEMA 2). 

&emsp;Levando em conta a demanda histórica dos chamados da Comgás, um algoritmo (que não utiliza grafos) irá analizar qual é a proporção de números de chamados que ocorreram em cada Zona de Atendimento, e nos baseando nesse número de ocorrências, é possível alocar proporcionalmente os gasistas para as zonas. As zonas com maior quantidade de chamados abertos receberão uma maior quantidade de gasistas, as zonas com menos quantidade de chamados abertos receberão menos gasistas.

- Decidir as home bases dos gasistas de maneira a maximizar a eficiência (PROBLEMA 1). 

&emsp;Baseado-se nos dados históricos de chamados da Comgás, será aplicado um algoritmo de *Machine Learning*, como o K-means, por exemplo, para dividir os atendimentos dentro de uma zona em diferentes  *clusters* (agrupam dados semelhantes e aproximados em zonas menores). Esses *clusters* serão utilizados como base para definir o ponto inicial (_home base_) de cada gasista. Será feito um algoritmo que triangula a localização dos chamados que foram abertos em um mesmo *cluster*, e baseando-se nessas localizações, ele irá definir qual é o melhor local que as home bases devem ser alocadas.

##### Observação <br>
&emsp;É importante ressaltar que o objetivo principal dos alunos que estão realizando esse projeto é construir o algoritmo de grafos (que resolve o problema de designação descrito no tópico a seguir), por isso será colocada prioridade de execução na criação desse algoritmo de grafos. No entanto, como o parceiro de projeto Comgás demonstrou interesse na resolução desses problemas de pré-processamento que não estão relacionados diretamente com algoritmos de grafos, o grupo também trabalhará nesses estágios de Pré-processamento de Dados, para que possamos entregar uma resolução satisfatória do problema como um todo. 

&emsp;Ademais, é importante ressaltar que os algoritmos utilizados no pré-processamento de dados podem não ser ótimos, ou seja, podem não ser os melhores possíveis para a implementação. Isso se deve ao fato de que o grupo não realizará pesquisas matemáticas aprofundadas nem testes de validação extensivos nesses algoritmos. Em vez disso, conduziremos pesquisas breves para identificar os algoritmos mais adequados às nossas necessidades, implementaremos aqueles que parecerem mais promissores e, em seguida, realizaremos testes para validar sua eficácia no contexto do nosso projeto.

#### Criação do algoritmo de grafos

- Designar dinamicamente os gasistas em atendimentos (PROBLEMA 3). 

&emsp;Um algoritmo de designação que define qual o melhor gasista para atender um chamado. Leva-se em conta fatores como gravidade do chamado, distância do gasista, tempo de TAE, entre outros, para definir automaticamente qual o melhor gasista para ser designado a um atendimento. A modelagem matemática e as escolhas dos algoritmos que podem ser utilizados estão bem detalhadas nos tópicos seguintes desse mesmo documento.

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
&emsp;Visando a alocação mais eficiente dos gasistas nos chamados em aberto utilizamos um modelo de designação/alocação que diz para quais chamados o gasista irá.

&emsp;Em um modelo de designação nós temos uma variavel alvo que tem seu valor binário. Essa parte é melhor explicada e justificada na seção **1.d)**.

&emsp;A equação matemática que melhor se encaixa ao nosso problema utiliza de pesos que descrevem as relações entre os nós do nosso grafo. Basicamente definimos todos os gasistas e atendimentos como nós e esses por sua vez possuem relações com parametros. Esses parametros são os pesos que descrevem a relação entre os nós.

Baseado nos dados na seção **1.b)** podemos descrever a seguinte relação:

$$ Min F =  \sum_{}^{}\alpha_{ij}X_{ij} $$

Onde:
- $F$ é a função objetivo que queremos minimizar
- $\alpha_{ij}$ é o peso da relação entre o gasista $i$ e o atendimento $j$
- $X_{ij}$ é a variável de decisão binária que diz se o gasista $i$ vai ou não atender o chamado $j$

&emsp;A função objetivo é minimizar a soma dos pesos das relações entre os gasistas e os atendimentos. Isso é feito para que a alocação seja feita de maneira eficiente e que o gasista mais próximo do chamado seja alocado.

&emsp;Para encontrar o melhor caso precisamos identificar as variáveis que serão utilizadas em $\alpha_{ij}$ e seus pesos. Podemos defini-los baseados nos dados disponibilizados pelo parceiro.

&emsp;Podemos definir $\alpha_{ij}$ e seus pesos da seguinte forma:

$$ \alpha_{ij} = \frac{d.Z}{G} $$

$d = \text{Distancia entre o gasista e o atendimento em metros} $

$G = \text{Coeficiente de gravidade que vai de 1 a 3 sendo gravidade em ordem crescente} $

$Z = \text{Coeficiente de zona que vai de 1 a 3 sendo 1 = mesma zona; 2 = zona de divisa; 3 = não faz divisa;} $

&emsp;O variável de distância tem grande importancia para nossa tomada de decisão baseado no fato que quanto mais longe mais tempo o gasista toma para alcançar o atendimento. Buscamos em nossa equação encontrar a relação com menor distancia. Para isso usamos a gravidade e a zona para definir o peso da relação. Basicamente a gravidade nos ajuda a diferenciar em qual chamado o gasista vai pois quanto maior a gravidade mais urgente é o chamado. A zona aumenta está diretamente ligada a distância pois aumenta a medida que ele se encontra mais longe do atendimento.

&emsp;Essa relação é uma simplificação do problema e pode ser melhorada com a adição de mais variáveis e pesos. Porém, para o escopo do projeto, essa relação é suficiente para a resolução do problema.

### d) Tomada de Decisão e Variáveis do Modelo


#### Qual a tomada de decisão do problema proposto?
&emsp;A principal decisão é **escolher qual equipe de emergência (ou gasista)** deve atender **cada chamado**. Em outras palavras, para cada ocorrência registrada, o modelo decide a alocação ideal de equipe, buscando atender as janelas definidas (1 hora para vazamentos e 4 horas para falta de gás) e otimizar o tempo de resposta.

---

#### Quais são as variáveis de decisão no modelo proposto?
&emsp;Para representar matematicamente essa alocação, podemos definir **variáveis binárias**, que representam a decisão do algoritmo entre alocar, ou não, aquele gasista _i_ para aquela ocorrência _j_:

$$
x_{ij} =
\begin{cases}
1, & \text{se a equipe } i \text{ for designada para atender o chamado } j \\
0, & \text{caso contrário}
\end{cases}
$$


- **i**: índice que representa a equipe (ou gasista).
- **j**: índice que representa o chamado (ocorrência).

---

#### Como essas variáveis influenciam a solução otimizada?
&emsp;As variáveis $x_{ij}$ definem a alocação de recursos, indicando exatamente qual equipe atende cada ocorrência. A partir desses valores, o modelo consegue calcular indicadores como o tempo total de deslocamento, a verificação do atendimento dentro do prazo e o uso de equipes, entre outros. Dessa forma, o processo de otimização (por exemplo, minimizar o tempo total de atendimento) ajusta os valores de $x_{ij}$ de modo em que cada chamado seja atendido no menor tempo possível, estando dentro do limite de tempo esperado e garantindo maior eficiência operacional.


### e) Limitação do Problema 

&emsp;No contexto de grafos, as restrições de um problema podem ser tratadas como restrições de conectividade, alocação de recursos ou otimização de caminhos. Em um problema de atendimento de emergência, onde o objetivo é minimizar o tempo de atendimento e garantir uma alocação eficiente dos profissionais (gasistas), as limitações podem ser representadas em termos de fluxo, caminhos mínimos e restrições de capacidade.

### 1. Somente um gasista por chamado e um chamado por gasista (Restrição de capacidade)

Seja $G = (V, E)$ um grafo dirigido onde:
- $V$ é o conjunto de vértices (nós), representando as localizações do sistema, como pontos de emergência ou as áreas onde os gasistas podem ser alocados.
- $E$ é o conjunto de arestas (conexões), representando os caminhos entre as localizações, com custos associados ao tempo de deslocamento.

&emsp;A restrição de capacidade garante que cada chamado seja atendido por exatamente um gasista e que cada gasista seja alocado a no máximo um chamado.

&emsp;Para representar essa restrição, definimos $C$ como o conjunto de chamados e $G$ como o conjunto de gasistas. Também definimos $X_{ij}$ como uma variável binária que indica se o gasista $i$ percorre a aresta $(i, j)$.

A restrição de que cada chamado deve ser atendido exatamente uma vez pode ser expressa como:

$$
\sum_{j \in C} X_{ij} = 1, \quad \forall i \in G
$$

&emsp;Isso garante que, para cada chamado $v \in C$, exatamente um gasista seja alocado.

&emsp;Além disso, para garantir que um gasista atenda no máximo um chamado, adicionamos a seguinte restrição:

$$
\sum_{i \in G} X_{ij} \leq 1, \quad \forall j \in C
$$

&emsp;Isso impede que um mesmo gasista seja alocado a mais de um chamado ao mesmo tempo.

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
&emsp;A primeira limitação (um gasista por chamado) pode ser tratada como uma restrição de capacidade no grafo, enquanto a segunda restringe os pesos da função objetiva.


---

## 2. Representação do Problema em um Grafo

### a) Representação Visual do Grafo

&emsp;A representação visual do grafo é uma ferramenta importante para a compreensão do problema e para a visualização das relações entre os elementos. Através da representação visual, é possível identificar padrões, relações e características do problema que podem ser úteis para a resolução do mesmo.

&emsp;A imagem abaixo (Figura 01) representa o grafo com o modelo dos dados de atendimento. Neste grafo, os nós vermelhos representam os gasistas, os nós azuis representam os atendimentos e os nós amarelos representam as zonas. As arestas representam as relações entre os nós, contendo os pesos que descrevem a relação entre os gasistas e os atendimentos, e entre os gasistas e as zonas.

<div align="center">

<sub>Figura 01 - Grafo com modelo dos dados de atendimento</sub>

![Persona 01](./assets/matematica/first_model_comgas.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

#### Descrição:
- Nós vermelhos: Gasistas
- Nós azuis: Atendimentos
- Nós amarelos: Zonas
- Arestas: Relação entre os nós contendo os pesos

<hr>
&emsp;A imagem abaixo (Figura 02) descreve brevemente como utilizamos os dados e os aplicamos a equação para encontrar os menores pesos. A relação entre os gasistas e os atendimentos é feita através de uma equação que leva em consideração a distância, a gravidade e a zona. A relação entre os gasistas e as zonas é feita através de uma equação que leva em consideração a distância e a zona.

<div align="center">

<sub>Figura 02 - Demonstração da equação</sub>

![Persona 01](./assets/matematica/explicacao_modelo_comgas.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

### b) Indicação de uma Solução Viável

#### Pré-processamento de Dados

&emsp; Com o objetivo de otimizarmos o atendimento como um todo, faremos um pré-processamento de dados. Primeiro vamos designar a quantidade correta de gasistas para cada zona, nos baseando nas demandas passadas de requisições de atendimento que ocorreram no último ano (utilizaremos os registros que nos foram disponibilizados nas tabelas de dados enviadas pelo parceiro), fazendo com que consigamos tornar satisfatório o alocamento e a disponibilidade dos gasistas para o atendimento. Nessa parte do desenvolvimento não iremos recorrer a técnicas avançadas de modelagem matemática ou teoria dos grafos.

&emsp;Após a quantidade determinada de gasistas estarem posicionados em suas respectivas zonas, dividiremos os chamados passados de atendimento em *clusters* específicos, por meio de um algoritmo de *Machine Learning* de Clusterização. Dessa forma, podemos calcular qual é o melhor local onde a home base será definida dentro ou nas redondezas do *cluster*, tal cálculo será feito por meio de um algoritmo (utilizaremos a técnica de Triangulação ou similar, o algoritmo em específico ainda não foi escolhido) que estima esse local ideial, nesse espaço será alocada a home base do gasista. Repetindo esse cálculo várias vezes com gasista e *cluster* diferentes, iremos definir suas homebases.

#### Modelagem de Algoritmo Gráfico (parte principal)

&emsp;Para resolvermos o problema de Alocação Ótima de Gasistas em Chamados, a necessidade de definir uma alocação de gasistas entre diversas chamadas de emergências diferentes, e a análise das informações disponíveis em grafos, nos fez optar pelo desenvolvimento de um Algoritmo de Designação, que é utilizado após as homebases já terem sido delimitadas e os gasistas estarem alocados nelas.

&emsp;O algoritmo de designação é uma técnica que busca a melhor correspondência entre dois conjuntos, no nosso contexto, definindo qual gasista deve ficar reponsável pelo atendimento das emergências. Este algoritmo permite determinar, a alocação ótima que atende às restrições e objetivos estabelecidos. Uma dessas restrições, por exemplo, seria o tempo mínimo necessário para chegar a um atendimento, e as somatórias dos fatores (dados) de um gasista com um chamado não poderiam exedê-la, e caso o fizessem ele não seria designado para atendê-lo.

&emsp;Para a tomada de decisão, serão utilizados diversos dados relacionados ao gasista e o chamado de emergência como: gravidade, tempo, categorias, entre outros. Dessa forma, as decisões de alocação não são feitas de forma arbitrária, mas sim através de um processo que busca sempre a eficiência máxima, cumprindo as restrições definidas previamente.

## 3. Seleção de Algoritmos

### _Hungarian Algorithm_

&emsp;O algoritmo Húngaro (_Hungarian Algorithm_), é uma técnica de complexidade polinomial responsável por resolver problemas de designação, seu principal objetivo é encontrar a combinação de designações que, somadas, representem o menor custo ao alocar recursos entre diferentes tarefas. Para isso, ele trabalha sobre o pressuposto de que o ótimo é representado pelo menor valor possível entre os recursos e tarefas. Ele é pertinente para nosso projeto, pois nossa modelagem prevê, de forma análoga ao algoritmo húngaro, que as melhores combinações entre gasista e chamado (recurso e tarefa) se dão por uma expressão de custo, gasto ou valor que para ser ótimo, deve ser o menor possível.

&emsp;Esse algoritmo resolve a atribuição atravez de sucessivas operações com matrizes, nas quais todas as combinações de designações recurso/tarefa são representadas em uma matriz NxN. Esse processo de designação, apesar de ser classificado como O(n³), uma alta complexidade, pode ser útil no contexto do projeto, uma vez que a quantidade de gasistas e chamados por zonas serão dados por valores pequenos, caso fossem valores maiores, esse algoritmo teria dificuldades de escalabilidade.

#### Vantagens do _Hungarian Algorithm_

- **Solução Ótima Total**: O algoritmo, traz como resultado, uma solução que representa o menor custo total daquela situação.

- **Método Derterminístico**: Mediante a mesma entrada, ele sempre terá a mesma saída. Gerando previsibilidade e constância.

#### Desvantagens do _Hungarian Algorithm_

- **Alta Complexidade**: O algoritmo apresenta uma alta complexidade, O(n³). Apesar de não ser um fator limitante no contexto do nosso projeto, pode gerar futuros problemas de escalabilidade no projeto.

- **Estrutura Fixa**: O algoritmo foi desenvolvido para matrizes quadradas, ou seja, valores iguais de cada grupo. Por isso, quando tivermos valores diferentes de gasistas e chamados em algum momento, é preciso fazer regras adicionais no algoritmo.

### _Gale–Shapley algorithm_

&emsp;O algoritmo Gale-Shapley, é um algoritmo desenvolvido para resolver o problema do casamento estável (_stable matching problem_). Esse problema representa a busca por emparelhar dois grupos (o exemplo mais característico é o de homens e mulheres, por isso chamado de problema do casamento estável) de quantidades iguais, de forma que nenhum par de elementos, um de cada grupo, prefira ser emparelhado com outro elemento, a não ser os atuais. Ele funciona a partir de propostas feitas de um grupo para outro, levando como exemplo o contexto dos casamentos, onde os homens enviam propostas, as mulheres, seguindo uma ordem de preferência pré-definida, escolhem as ofertas que melhor se alinham a essa hierarquia, formando assim, um casal estável. É chamado de união "estável", pois os pares atuais são as melhores combinações para cada um deles e por isso, não devem mudar. Esse algoritmo pode ser adaptado ao nosso contexto uma vez que queremos garantir que cada "par" gasista-ocorrência sejam as melhores combinações possíveis, criando uma situação "estável" para cada um deles. 

&emsp;No contexto do nosso problema, o algoritmo resolveria as associações entre os dois conjuntos, gasistas e chamados, garantindo uma solução estável para cada um. Para isso, ele opera em complexidade O(n²), em seu pior caso. Apesar da compelxidade quadrática, para nosso contexto, onde seráo analisados apenas algumas centenas de gasistas, pode apresentar uma solução satisfatória para nosso projeto. 

#### Vantagens do _Gale–Shapley_

- **Eficiência computacional**: Ao comparar com o algoritmo Húngaro, que é O(n³), ele possui uma melhor performance, com menor complexidade, O(n²).

- **Garantia de estabilidade**: O algoritmo sempre encontra um união estável, ou seja, não haverá nenhum elemento que prefira estar com outro par.

- **Preferência para quem propõe**: O grupo de elementos que faz a proposição tem como resultado a melhor combinação possível. Logo, caso nosso contexto queira favorecer um dos grupos, ou tendo garantida sua combinação ótima, isso pode ser uma vantagem.

#### Desvantagens do _Gale–Shapley_

- **Preferência para quem propõe**: O grupo de elementos que faz a proposição tem como resultado a melhor combinação possível. Por isso, caso o nosso contexto tenha de favorecer ambos os lados igualmente, isso pode ser uma desvantagem.

- **Não otimiza o custo total**: A combinação encontrada pelo algoritmo não necessariamente encontrará a solução com menor custo total, mas sim uma combinação em que os pares são todos estáveis.

- **Sensibilidades a empates**: O algoritmo prevê que quem recebe as propostas tenha uma ordenação definida, por isso, em caso de empates - propostas com valores iguais para o elemento receptor - o algoritmo deve criar alguma regra adicional para decidir.
