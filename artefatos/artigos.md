# Artigo G3 - 100Gas
<br>

## 1. MATERIAIS E MÉTODOS

## 2. Trabalhos Relacionados 

### 2.1 Primeiro Artigo  
#### Designação de Veículos Autônomos em Abordagens Monoobjetivo e Multiobjetivo  

**Referência:**  
OLIVEIRA, S.; PEREIRA, M. A. Designação de veículos autônomos em abordagens monoobjetivo e multiobjetivo. In: **BRAZILIAN SYMPOSIUM ON GEOINFORMATICS**, XXI, 2020. Disponível em: <https://www.researchgate.net/publication/347031809_Designacao_de_Veiculos_Autonomos_em_Abordagens_Mono-_objetivo_e_Multiobjetivo>. Acesso em: 25 fev. 2025.  

**Palavras-chave utilizadas na pesquisa:**  
> "Algoritmo Húngaro" 

**Resumo:**
>Este trabalho propõe alternativas para otimização da designação de veículos autônomos, em termos da distância percorrida pelo veículo até o solicitante e o tempo que este cliente espera para que o veículo chegue para atender ao chamado. O estudo em questão é a continuidade de outro trabalho, o qual focava exclusivamente na minimização da distância que os veículos devem percorrer para atender o cliente. A ferramenta proposta nesse artigo apresenta melhorias tanto no tempo de execução quanto uma análise mais completa: o modelo de otimização usado agora é multiobjetivo, minimizando tanto o tempo de atendimento quanto a distância a ser percorrida. Os resultados apresentam um ganho da ordem de 90% no tempo de execução e em 15% no tempo de atendimento, em relação à versão anterior.

(OLIVEIRA; PEREIRA, 2020)
<br>

#### 2.1.1 Pontos Positivos  
<p align="justify">
&emsp;De acordo com (OLIVEIRA; PEREIRA, 2020), no contexto de carros por aplicativo, a mescla do algoritmo húngaro com um algoritmo guloso reduziu em 90% o tempo de execução e 15% o tempo de atendimento para um pedido. O problema que eles abordaram estava diretamente ligado à grande ordem de execução do algoritmo húngaro, que tem uma complexidade de $O(n³)$, e à incapacidade do algoritmo guloso em usar dados mais complexos ou resolver problemas multiobjetivo na designação de novos veículos.

&emsp;Os autores comparam os algoritmos multiobjetivo e monoobjetivo para entender como eles afetam a complexidade, o tempo de resposta e o resultado final. Essa abordagem demonstra melhoria significativa nos resultados originados pelo multiobjetivo, pois ele avalia múltiplos critérios, como tempo e distância, em uma única equação.

&emsp;A aplicação dessa abordagem ao nosso projeto oferece uma nova perspectiva para a resolução do problema, considerando que atualmente utilizamos um algoritmo monoobjetivo com três variáveis de entrada e uma de saída. A implementação de um modelo multiobjetivo poderia potencialmente melhorar a eficiência e a qualidade das soluções encontradas para o problema de designação de veículos autônomos no contexto da Comgás.
</p>

#### 2.1.2 Pontos Negativos 
<p align="justify"> 
&emsp;A implementação do algoritmo húngaro-guloso exigiria uma customização significativa para atender às necessidades específicas da Comgás, o que poderia resultar em um processo custoso e demorado de desenvolvimento e implementação.

&emsp;A integração de um novo sistema de roteirização com os sistemas existentes da Comgás pode apresentar desafios técnicos e operacionais não abordados no artigo original, potencialmente complicando a implementação.

&emsp;O algoritmo atualmente utilizado tem como objetivo único e exclusivo o cumprimento do Tempo de Atendimento à Emergência (TAE), não havendo uma necessidade de reduzir custos operacionais ou otimizar o tempo de atendimento e as distâncias. Assim, a implementação de um algoritmo multiobjetivo poderia ser considerada desnecessária e complexa para o contexto específico do problema.
</p>

### 2.2 Segundo Artigo 
#### O PROBLEMA DE ALOCAÇÃO DE DISCIPLINAS E PROFESSORES USANDO O MÉTODO HÚNGARO
[link para o segundo artigo de referência](https://iea.unifesspa.edu.br/images/EVENTOS/2019/I-CONARA/anais/artigo-matematica/2.2-O-PROBLEMA-DE-ALOCAO-DE-DISCIPLINAS-E-PROFESSORES-USANDO-O-MTODO-HNGARO.pdf)

As bases bibliográficas consultadas foram: 
<br>
&emsp; - EBESCO e Google Acadêmico. Esse artigo em específico for encontrado por meio de pesquisas no **Google Acadêmico**.
<br>
<br>
Palavras chave utilizadas na pesquisa/querie:
<br>
> "Algoritmo Húngaro"

### 2.3 Terceiro Artigo
#### A Novel One-to-Many Matching Method for the Assignment Problem: An ENEM Case Study

**Referência:**
SANTOS, H. G. et al. A Novel One-to-Many Matching Method for the Assignment Problem: An ENEM Case Study. In: ENCONTRO NACIONAL DE INTELIGÊNCIA ARTIFICIAL E COMPUTACIONAL (ENIAC), 2022, São Paulo. Anais [...]. Porto Alegre: Sociedade Brasileira de Computação, 2022. p. 506-517.

**Palavras-chave utilizadas na pesquisa:**

> "Algoritmo Gale–Shapley"

**Resumo:**
>&emsp;A distribuição de candidatos em locais de provas é um problema logístico relevante e afeta diversos países, inclusive o Brasil, que realizam exames de seleção por meio de avaliações presenciais. Definir uma distribuição adequada considerando critérios como distância, custo e ocupação é uma tarefa desafiadora. Este trabalho trata a tarefa em questão como um problema combinatório de casamento estável e propõe um novo algoritmo de otimização (O2MSM) para a distribuição automática de candidatos a locais de teste. O O2MSM visa encontrar uma correspondência estável entre candidatos e locais de prova, minimizando a distância entre eles e o número de locais de prova e maximizando a taxa de ocupação desses locais. Os resultados mostraram que o O2MSM superou a abordagem baseline, sendo mais eficiente, realizando a distribuição dos candidatos em segundos, e mais eficaz, reduzindo ao máximo o número de locais de prova, vagas e distância dos candidatos.

(NETO; MIRANDA; MELLO; NASCIMENTO, 2022)

#### 2.3.1 Pontos Positivos
<p align="justify"> 
&emsp;O algoritmo O2MSM demonstrou superioridade em relação às abordagens tradicionais, como alocação aleatória e K-means iterativo, ao equilibrar eficientemente a maximização da taxa de ocupação e a minimização do número de locais de prova. Esta capacidade de otimização multiobjetivo pode ser valiosa para o projeto da Comgás, potencialmente melhorando a alocação de recursos e reduzindo custos operacionais.

&emsp;A abordagem iterativa do algoritmo, que progressivamente desabilita locais com baixa taxa de ocupação, resultou em uma significativa melhoria na eficiência da alocação. Na quarta iteração, por exemplo, o número de locais de prova foi reduzido de 100 para 89, atingindo uma taxa de ocupação média de 98,86%. Esta característica adaptativa poderia ser útil para a Comgás na otimização dinâmica da distribuição de equipes de emergência.

&emsp;O método proposto demonstrou capacidade de lidar com um grande volume de dados (88 mil candidatos e 100 locais), sugerindo sua potencial aplicabilidade em cenários de larga escala, como o da Comgás, que lida com múltiplas equipes e chamados em uma extensa área geográfica.
</p>

#### 2.3.2 Pontos Negativos

<p align="justify"> 
&emsp;O algoritmo foi desenvolvido para um cenário estático de alocação acadêmica, diferindo significativamente do ambiente dinâmico e em tempo real enfrentado pela Comgás na distribuição de equipes de emergência. A adaptação para um contexto de alocação em tempo real pode exigir modificações substanciais no algoritmo.

&emsp;O artigo não aborda restrições temporais específicas, como os limites de 1 hora para vazamentos e 4 horas para falta de gás, que são cruciais no contexto da Comgás. A incorporação dessas restrições no algoritmo pode aumentar significativamente sua complexidade.

&emsp;O foco do estudo está na otimização da ocupação e redução de locais, sem considerar fatores como tempo de deslocamento ou urgência dos atendimentos, que são essenciais para o problema da Comgás. A adaptação do algoritmo para incluir estas variáveis pode requerer um esforço considerável de desenvolvimento e teste.
</p>