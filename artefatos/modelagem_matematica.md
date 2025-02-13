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
&nbsp;&nbsp;&nbsp;&nbsp;Visando a alocação mais eficiente dos gasistas nos chamados em aberto utilizamos um modelo de designação/alocação que diz para quais chamados o gasista irá.

&nbsp;&nbsp;&nbsp;&nbsp;Em um modelo de designação nós temos uma variavel alvo que tem seu valor binário. Essa parte é melhor explicada e justificada na seção **1.d)**.

&nbsp;&nbsp;&nbsp;&nbsp;A equação matemática que melhor se encaixa ao nosso problema utiliza de pesos que descrevem as relações entre os nós do nosso grafo. Basicamente definimos todos os gasistas e atendimentos como nós e esses por sua vez possuem relações com parametros. Esses parametros são os pesos que descrevem a relação entre os nós.

Baseado nos dados na seção **1.b)** podemos descrever a seguinte relação:

$$ Min F =  \sum_{}^{}\alpha_{ij}X_{ij} $$

Onde:
- $F$ é a função objetivo que queremos minimizar
- $\alpha_{ij}$ é o peso da relação entre o gasista $i$ e o atendimento $j$
- $X_{ij}$ é a variável de decisão binária que diz se o gasista $i$ vai ou não atender o chamado $j$

&nbsp;&nbsp;&nbsp;&nbsp;A função objetivo é minimizar a soma dos pesos das relações entre os gasistas e os atendimentos. Isso é feito para que a alocação seja feita de maneira eficiente e que o gasista mais próximo do chamado seja alocado.

&nbsp;&nbsp;&nbsp;&nbsp;Para encontrar o melhor caso precisamos identificar as variáveis que serão utilizadas em $\alpha_{ij}$ e seus pesos. Podemos defini-los baseados nos dados disponibilizados pelo parceiro.

&nbsp;&nbsp;&nbsp;&nbsp;Podemos definir $\alpha_{ij}$ e seus pesos da seguinte forma:

$$ \alpha_{ij} = \frac{d.Z}{G} $$

$d = \text{Distancia entre o gasista e o atendimento em metros} $.
$G = \text{Coeficiente de gravidade que vai de 1 a 3 sendo gravidade em ordem crescente} $.
$Z = \text{Coeficiente de zona que vai de 1 a 3 sendo 1 = mesma zona; 2 = zona de divisa; 3 = não faz divisa;} $

&nbsp;&nbsp;&nbsp;&nbsp;O variável de distância tem grande importancia para nossa tomada de decisão baseado no fato que quanto mais longe mais tempo o gasista toma para alcançar o atendimento. Buscamos em nossa equação encontrar a relação com menor distancia. Para isso usamos a gravidade e a zona para definir o peso da relação. Basicamente a gravidade nos ajuda a diferenciar em qual chamado o gasista vai pois quanto maior a gravidade mais urgente é o chamado. A zona aumenta está diretamente ligada a distância pois aumenta a medida que ele se encontra mais longe do atendimento.

&nbsp;&nbsp;&nbsp;&nbsp;Essa relação é uma simplificação do problema e pode ser melhorada com a adição de mais variáveis e pesos. Porém, para o escopo do projeto, essa relação é suficiente para a resolução do problema.

### d) Tomada de Decisão e Variáveis do Modelo
- Qual a tomada de decisão do problema proposto?
- Quais são as variáveis de decisão no modelo proposto?
- Como essas variáveis influenciam a solução otimizada?

### e) Limitação do Problema
- Descreva pelo menos uma limitação do problema que impacte a modelagem matemática.
- Exemplos: restrições de dados, cálculos ou implementações.

---

## 2. Representação do Problema em um Grafo

### a) Representação Visual do Grafo

&emsp;A representação visual do grafo é uma ferramenta importante para a compreensão do problema e para a visualização das relações entre os elementos. Através da representação visual, é possível identificar padrões, relações e características do problema que podem ser úteis para a resolução do mesmo.

&emsp;A imagem abaixo (Figura 01) representa o grafo com o modelo dos dados de atendimento. Neste grafo, os nós vermelhos representam os gasistas, os nós azuis representam os atendimentos e os nós amarelos representam as zonas. As arestas representam as relações entre os nós, contendo os pesos que descrevem a relação entre os gasistas e os atendimentos, e entre os gasistas e as zonas.

<div align="center">

<sub>Figura 01 - Grafo com modelo dos dados de atendimento</sub>

![Persona 01](./assets/first_model_comgas.png)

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

![Persona 01](./assets/explicacao_modelo_comgas.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

### b) Indicação de uma Solução Viável

&emsp;Nesse projeto, a necessidade de definir uma alocação de gasistas entre diversas chamadas de emergências diferentes, analisando as informações disponíveis em grafos, nos fez optar pelo desenvolvimento de um algoritimo de designação.

&emsp;O algoritmo de designação é uma técnica que busca a melhor correspondência entre dois conjuntos, no nosso contexto, definindo qual gasista deve ficar reponsável pelo atendimento das emergências. Este algoritmo permite determinar, a alocação ótima que atende às restrições e objetivos estabelecidos. Uma dessas restrições, por exemplo, seria o tempo mínimo necessário para chegar a um atendimento, e a somatórias dos fatores (dados) de um gasista com um chamado não poderiam exedê-la, e caso o fizessem ele não seria designado para atende-lo.

&emsp;Para a tomada de decisão, serão utilizados diversos dados relacionados ao gasista e o chamado de emergência como: gravidade, tempo, categorias, entre outros. Dessa forma, as decisões de alocação não são feitas de forma arbitrária, mas sim através de um processo que busca sempre a eficiência máxima, cumprindo sempre as restrições definidas previamente.