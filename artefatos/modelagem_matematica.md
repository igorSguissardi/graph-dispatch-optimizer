# Modelagem e Representação do Problema

## 1. Modelagem do Problema

### a) Contexto do Problema (Peso 1)
- Qual o contexto do problema de otimização a ser modelado no âmbito do projeto?

### b) Dados Disponíveis e Relevantes (Peso 1)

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



### c) Objetivo da Modelagem Matemática (Peso 1)
- Qual o objetivo da modelagem matemática em termos de representação e solução do problema proposto?
- O objetivo aqui está relacionado à modelagem matemática, como otimizar processos ou prever um comportamento.

### d) Tomada de Decisão e Variáveis do Modelo (Peso 2)
- Qual a tomada de decisão do problema proposto?
- Quais são as variáveis de decisão no modelo proposto?
- Como essas variáveis influenciam a solução otimizada?

### e) Limitação do Problema (Peso 2)
- Descreva pelo menos uma limitação do problema que impacte a modelagem matemática.
- Exemplos: restrições de dados, cálculos ou implementações.

---

## 2. Representação do Problema em um Grafo

### a) Representação Visual do Grafo (Peso 2)
- Representação dos nós, arestas e pesos (se existirem).
- Relação dos elementos com o problema modelado.

### b) Indicação de uma Solução Viável (Peso 1)
- Apresentação de um caminho, alocação ou fluxo factível dentro do grafo.
- Justificativa para a viabilidade da solução escolhida.
