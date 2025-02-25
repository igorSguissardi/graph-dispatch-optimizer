# Artigo G3 - 100Gas
<br>

## 1. MATERIAIS E MÉTODOS

## 2. Trabalhos Relacionados 

### 2.1 Primeiro Artigo
#### Designação de Veículos Autônomos em Abordagens Monoobjetivo e Multiobjetivo
[link para o primeiro artigo de referência](https://www.researchgate.net/profile/Marconi-Pereira-4/publication/347031809_Designacao_de_Veiculos_Autonomos_em_Abordagens_Mono-_objetivo_e_Multiobjetivo/links/5fd79ca6299bf140880ddc6c/)

As bases bibliográficas consultadas foram: 
<br>
&emsp; - EBESCO e Google Acadêmico. Esse artigo em específico for encontrado por meio de pesquisas no **Google Acadêmico**.
<br>
<br>
Palavras chave utilizadas na pesquisa/querie:
<br>
> "Algoritmo Húngaro"

### 2.2 Segundo Artigo 
#### O PROBLEMA DE ALOCAÇÃO DE DISCIPLINAS E PROFESSORES USANDO O MÉTODO HÚNGARO
[link para o segundo artigo de referência](https://iea.unifesspa.edu.br/images/EVENTOS/2019/I-CONARA/anais/artigo-matematica/2.2-O-PROBLEMA-DE-ALOCAO-DE-DISCIPLINAS-E-PROFESSORES-USANDO-O-MTODO-HNGARO.pdf)

<br> <br>
### 2.2.1 Resumo
&emsp;O artigo acima detalha sobre a resolução de um problema de alocação de 23 disciplinas escolares para um determinado número de docentes, que distribuirão as aulas em 5 turmas, fazendo uso de um algoritmo chamado de "Método Húngaro". <br>
&emsp;Para implementar o algoritmo, o autor do artigo assumiu que cada professor deve escolher 5 das 23 matérias disponíveis, atribuindo pesos individuais de cada professor para as matérias na forma de "níveis de interesse". Após colocar esses dados em uma tabela que relaciona os professores com as 5 materias de maior interesse, cada professor é dividido em três (para garantir a correspondência necessária ao utilizar o Método Húngaro) alocado a 3 disciplinas, criando uma tabela maior com 24 docentes e uma disciplina fictícia, deixando a matriz quadrada. 
<br> <br>
&emsp;Ao passar essa matriz pelo algoritmo a alocação ótima é obtida, e deve-se então compará-la com a matriz original (obtida ao triplicar o número de professores) e achar suas correspondências, alocando finalmente 3 matérias para cada professor, e um professor fica com apenas duas (por conta da disciplina fictícia criada anteriormente). <br>
&emsp;O uso do algoritmo húngaro possibilita encontrar a solução ótima para o problema de alocação levando em consideração as demandas de disciplinas e turmas, ao mesmo tempo que conta com a satisfação de cada docente.
<br> <br>

### 2.2.2 Pontos positivos
&emsp; Relacionando o problema e a solução propostas no artigo com a solução do grupo para a Comgás, o artigo ilustra como estruturar um problema de atribuição em formato de matriz e, em seguida, aplicar uma técnica (Método Húngaro) para obter uma alocação ótima. Esse raciocínio pode ser parcialmente aproveitado na etapa em que se deseja resolver “Qual gasista atende qual chamado (ou cluster) de forma a minimizar custo/distância?” se houver uma correspondência 1 a 1 ou similar. Outra técnica utilizada no problema dos professores que também podemos usar em nossa solução é a atribuição de pesos, pois, no artigo, a matriz-custo contém pesos (preferência do professor), e no caso da Comgás, pode haver uma matriz de custos baseada em distância, gravidade do chamado, tempo de deslocamento etc. Em ambos os casos, define-se uma métrica para “custo” ou “benefício” de associar um agente (professor ou gasista) a uma tarefa (disciplina ou chamado/cluster), permitindo que se usem métodos de otimização. 
<br> <br>

### 2.2.3 Pontos negativos
&emsp;Agora abordando os pontos em que o artigo diverge do que queremos alcançar com a nossa solução, podemos começar falando na diferente dinamicidade dos dois problemas, pois, enquanto no artigo só foi preciso alocar os professores às matérias uma única vez, o nosso algoritmo envolve a realocação recorrente de diferentes gasistas para diferentes homebases, que por sua vez também tem sua posição recalculada a cada turno. Além disso, nossa solução prevê uma abordagem  mais ampla, envolvendo grafos, problemas de localização (homebases), entre outros. O artigo, por sua vez, foca unicamente no método húngaro e não explora variações de fluxos em rede, problemas de clusterização ou roteamento de múltiplas visitas, ou seja, possui um escopo muito menor. 
<br> <br>
&emsp;Como podemos ver a partir da análise do artigo e das informações que temos sobre a nossa solução para a Comgás, há utilidade em observar a estrutura e implementação do método húngaro para a parte de atribuição de chamadas a gasistas, contudo, a abordagem no artigo não contempla o cenário dinâmico, tampouco os aspectos de clusterização e homebases que são essenciais à solução que a Comgás necessita.
<br><br>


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
[link para o terceiro artigo de referência](https://sol.sbc.org.br/index.php/eniac/article/view/22779)

As bases bibliográficas consultadas foram: 
<br>
&emsp; - EBESCO e Google Acadêmico. Esse artigo em específico for encontrado por meio de pesquisas no **Google Acadêmico**.
<br>
<br>
Palavras chave utilizadas na pesquisa/querie:
<br>
> "Algoritmo Gale–Shapley "

