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


#### Qual a tomada de decisão do problema proposto?
A principal decisão é **escolher qual equipe de emergência (ou gasista)** deve atender **cada chamado**. Em outras palavras, para cada ocorrência registrada, o modelo decide a alocação ideal de equipe, buscando atender as janelas definidas (1 hora para vazamentos e 4 horas para falta de gás) e otimizar o tempo de resposta.

---

#### Quais são as variáveis de decisão no modelo proposto?
Para representar matematicamente essa alocação, podemos definir **variáveis binárias**, que representam a decisão do algoritimo entre alocar, ou não, aquele gasista _i_ para aquela ocorrência _j_:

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
As variáveis $x_{ij}$ definem a alocação de recursos, indicando exatamente qual equipe atende cada ocorrência. A partir desses valores, o modelo consegue calcular indicadores como o tempo total de deslocamento, a verificação do atendimento dentro do prazo e o uso de equipes, entre outros. Dessa forma, o processo de otimização (por exemplo, minimizar o tempo total de atendimento) ajusta os valores de $x_{ij}$ de modo em que cada chamado seja atendido no menor tempo possível, estando dentro do limite de tempo esperado e garantindo maior eficiência operacional.


### e) Limitação do Problema
- Descreva pelo menos uma limitação do problema que impacte a modelagem matemática.
- Exemplos: restrições de dados, cálculos ou implementações.

---

## 2. Representação do Problema em um Grafo

### a) Representação Visual do Grafo
- Representação dos nós, arestas e pesos (se existirem).
- Relação dos elementos com o problema modelado.

### b) Indicação de uma Solução Viável
- Apresentação de um caminho, alocação ou fluxo factível dentro do grafo.
- Justificativa para a viabilidade da solução escolhida.
