# Análise Geral dos Algoritmos Gráficos Implementados

## Introdução 

&emsp;Esta documentação técnica descreve a implementação e avaliação dos Algoritmos Gráficos implementados no projeto, abrangendo quatro macro-tópicos: Descrição dos algoritmos implantados, métricas de desempenho obtidas, análise comparativa e avaliação da complexidade (notação Big-O, Ômega e Theta). O conteúdo foi criado como material de referência para desenvolvedores e partes interessadas relacionadas à empresa Comgás, organizado em seções dedicadas à especificação técnica das implementações.

# Algoritmos Implementados

## O que são algorítmos gráficos?

&emsp;Um algoritmo de grafos consiste em um conjunto de instruções ou um procedimento elaborado para solucionar um problema ou executar uma tarefa em uma estrutura de dados de grafo. Essas ferramentas computacionais são extremamente valiosas em uma vasta gama de aplicações onde os dados são naturalmente representados como um grafo, alguns exemplos de aplicações envolvem pontos em mapas, aplicações em tubulações complexas e otimização de caminhos de entrega de produtos. Em essência, os algoritmos de grafos resolvem problemas como encontrar o caminho mais curto entre dois pontos ou identificar máximo fluxo de elementos dentro de uma rede.

&emsp;Os algoritmos de designação, que são o tipo de algoritmos utilizados no projeto, lidam com o problema de encontrar uma correspondência ótima ou estável entre dois conjuntos de nós em um grafo. Suas aplicações incluem alocação de recursos, atribuição de tarefas e problemas de correspondência em diversos domínios. O objetivo principal dos algoritmos de designação  é estabelecer uma correspondência um-para-um (ou, as vezes,  muitos-para-muitos) entre entidades com base em determinados critérios, buscando o melhor resultado possível (ótimo) ou um arranjo mutuamente aceitável (estável). 

## Algoritmo Húngaro

&emsp;O Algoritmo Húngaro é um algoritmo de tempo polinomial desenvolvido para resolver o problema de designação balanceada, com o objetivo de encontrar uma correspondência perfeita de custo mínimo em um grafo bipartido. Em sua essência, ele estabelece uma correspondência um-para-um entre os nós de um conjunto e os nós de outro conjunto, de forma que o custo total das arestas nessa correspondência seja o menor possível. O termo "alocação ótima"  nesse contexto significa que o Algoritmo Húngaro garante a identificação da atribuição com o menor custo total absoluto entre todas as configurações possíveis, tornando-o ideal para situações onde a eficiência e a minimização de custos são prioridades.

&emsp;O Algoritmo Húngaro apresenta vantagens e desvantagens em sua utilização. Entre as vantagens, destaca-se a garantia de encontrar a solução ótima para problemas de designação balanceada. Além disso, sua complexidade de tempo polinomial o torna eficiente para problemas de tamanho razoável, especialmente em comparação com abordagens de força bruta que possuem complexidade exponencial. No entanto, o algoritmo é primariamente aplicável a problemas de designação balanceada (com quantidade aproximada de agentes e atendimentos), e problemas não balanceados podem exigir modificações, como a adição de nós ou arestas fictícias, o que aumenta seu tempo de processamento. Adicionalmente, sua implementação e compreensão podem ser mais complexas em comparação com abordagens gulosas mais simples.

## Algoritmo Gale Shapley

&emsp;O Algoritmo Gale-Shapley é um algoritmo que resolve o problema do casamento estável, que consiste em encontrar uma correspondência estável entre dois conjuntos de preferências de mesmo tamanho (por exemplo, homens e mulheres). Uma correspondência é considerada estável se não houver dois indivíduos que ambos prefeririam estar um com o outro em vez de seus parceiros atuais . O foco do Algoritmo Gale-Shapley na "estabilidade" contrasta com o foco do Algoritmo Húngaro na "otimalidade", indicando que, em alguns cenários de designação, a satisfação mútua e a prevenção de desejos unilaterais de mudança são mais importantes do que alcançar o custo mínimo absoluto.

&emsp;O uso do Algoritmo Gale-Shapley apresenta vantagens e desvantagens. Entre as vantagens, destaca-se a garantia de uma correspondência estável. Além disso, o algoritmo é relativamente simples de entender e implementar. Ele também oferece uma solução que respeita as preferências individuais das partes, o que pode levar a uma maior satisfação do usuário em cenários de correspondência. Por outro lado, a correspondência resultante pode não ser ótima em termos de uma função de custo global. Adicionalmente, o resultado pode ser tendencioso em relação ao grupo que propõe primeiro (por exemplo, os homens no problema tradicional do casamento estável), que tende a obter um resultado mais favorável.

# Resultados Obtidos e Comparações 

## Testes

&emsp;Para demonstrar evidências de testes que foram executados pela equipe e que comprovam que as respostas geradas pelo algoritmo estão corretas foram rodados teste de comparação do algorítmo implementado no projeto e um algoritmo controle, para ser gerada a comparação. Rodamos o algoritmo Gale Shapley que foi implementado no projeto e também rodamos o mesmos dados em um simulador online que roda o Gale Shapley.

&emsp;Para que o algoritmo implementado no projeto fosse utilizado nesse teste de comparações, a matriz limite de entrada de dados foi definida como uma matriz quadrada de ordem 3, a qual continha três gasistas diferentes e três chamados diferentes, com todas as possibilidades de custos ja calculadas.É bom ressaltar que essa amostra de 3 amostras em cada vértice da matriz reflete o dia a dia da empresa, ja que é comum ter por volta dessa quantidade simultaneamente em momentos de designação. Esses mesmos dados foram testados no simulador do Gale Shapley. Na nossa aplicação, esse foi o resultado em formato .Json:

```
[
  {
    "noteId": "7711227604",
    "workerId": 0,
    "noteLocation": {
      "latitude": -23542217,
      "longitude": -46441028,
      "street": null,
      "city": null,
      "zone": {
        "region": "Região Metropolitana de São Paulo",
        "number": 47
      }
    },
    "workerLocation": {
      "latitude": -23473952,
      "longitude": -46637849,
      "street": null,
      "city": null,
      "zone": {
        "region": "RMSP",
        "number": 1
      }
    },
    "cost": 363
  },
  {
    "noteId": "7711227598",
    "workerId": 1,
    "noteLocation": {
      "latitude": -23557708,
      "longitude": -46600105,
      "street": null,
      "city": null,
      "zone": {
        "region": "Região Metropolitana de São Paulo",
        "number": 20
      }
    },
    "workerLocation": {
      "latitude": -23499393,
      "longitude": -46619842,
      "street": null,
      "city": null,
      "zone": {
        "region": "RMSP",
        "number": 1
      }
    },
    "cost": 103
  },
  {
    "noteId": "7711227599",
    "workerId": 2,
    "noteLocation": {
      "latitude": -23613609,
      "longitude": -46437795,
      "street": null,
      "city": null,
      "zone": {
        "region": "Região Metropolitana de São Paulo",
        "number": 23
      }
    },
    "workerLocation": {
      "latitude": -23533997,
      "longitude": -46688371,
      "street": null,
      "city": null,
      "zone": {
        "region": "RMSP",
        "number": 3
      }
    },
    "cost": 537
  }
]
```

Descrevendo isso forma visual, assim fica o resultado dos pareamentos, as designações estão na horizontal:
``` 
gasista    atendimento
0       -       2
1       -       1
2       -       0
```
O gasista 0 foi designado para o atendimento 2; o gasista 1 foi designado para o atendimento 1; O gasista 2 foi designado para o atendimento 0.

&emsp;Como referência controle, para ser comparado com a nossa aplicação do algoritmo, utilizamos um simulador online de Gale Shapley chamado Sephlietz. Também, é  bom ressaltar que foram passados os mesmos dados de gasista e atendimentos para o simulador e a aplicação no nosso projeto. Outro ponto, é que a lista de preferência no simulador foi calculada manualmente por nós da equipe, essa lista de preferência é criada em forma crescente em relação ao custo, o atendimento preferido do gasista é aquele com menor custo, e menos preferido é o que contém o maior custo, da mesma forma foi feita a matriz de preferência dos atendimento em relação aos gasistas, o gasista que contém o menor custo de designação é o primeiro da lista de preferência e o gasista com maior custo de designação é o último.

&emsp;Este é link do simulador:<br>
http://sephlietz.com/gale-shapley/

Esse são os parâmetros utilizados no simulador:

<div align="center">

<sub>Figura 1 - Parâmetros utilizados no simulador</sub>

<img src="assets\docsGerais\SetupSimulação.png"  class="img-responsive" alt="parâmetros simulação" width="800">

<sup>Fonte: Material produzido pelos autores 2025</sup>
</div>

Esse é o resultado do simulador:
<div align="center">

<sub>Figura 2 - Resultados do simulador</sub>

<img src="assets\docsGerais\resultados.png"  class="img-responsive" alt="parâmetros simulação" width="400">

<sup>Fonte: Material produzido pelos autores 2025</sup>
</div>

&emsp;O gasista 0 foi designado para o atendimento 2; o gasista 1 foi designado para o atendimento 1; O gasista 2 foi designado para o atendimento 0. Assim como o resultado obtido na nossa implementação. <br>
&emsp;Dessa forma, demonstrasse que ambos chegaram ao mesmo resultado de alocação, tendo em vista que o simulador controle está tem um resultado correto, a nossa aplicação também está correta.
 

## Comparacão de Resultados: Algoritmo Húngaro vs. Gale-Shapley vs. Resultado do Parceiro

- **Algoritmo Húngaro**: Otimiza a atribuição minimizando o custo total.
- **Algoritmo Gale-Shapley**: Busca uma alocação estável.
- **Resultado do Parceiro**: Implementação independente para a mesma tarefa.

## 2. Comparacão de Atribuições
A tabela abaixo apresenta a atribuição de trabalhadores a chamados para cada método:

| noteId | Húngaro (workerId) | Gale-Shapley (workerId) | Parceiro (workerId) |
|--------|-------------------|------------------------|----------------------|
| 0      | 0                 | 0                      | 0                    |
| 1      | 2                 | 2                      | 1                    |
| 2      | 1                 | 1                      | 2                    |

### Observações:
- Os algoritmos **Húngaro e Gale-Shapley produziram exatamente os mesmos resultados**.
- O **parceiro inverteu os trabalhadores das notas 1 e 2**, alterando a distribuição.

## 3. Comparacão de Custos
A tabela a seguir apresenta os custos da atribuição conforme os algoritmos de otimização:

| noteId | Húngaro (Custo) | Gale-Shapley (Custo) | Parceiro (Custo - estimado) |
|--------|---------------|--------------------|----------------------|
| 0      | 86            | 86                 | 86                   |
| 1      | 31            | 31                 | ?                    |
| 2      | 7             | 7                  | ?                    |

### Observações:
- Como o **parceiro trocou os trabalhadores das notas 1 e 2**, o **custo total pode ser diferente**.
- Os métodos **Húngaro e Gale-Shapley minimizaram os custos de forma idêntica**.

## Conclusão

&emsp; Os algoritmos Gale Shapley e Húngaro implementados por nós nesse projeto se demonstram consistentes em seus outputs de dados obtidos pelos testes acima, que foram implementados com uma pequena entrada de dados que refletem o dia a dia da empresa. No entanto, fica inviável compararmos de forma a avaliar os resultados do algoritmo do parceiro com os resultados do nosso algoritmo, pois os dados passados pelos parceiros são inconsistentes para essa comparação.

&emsp; O que justificam essa inviabilidade é que os dados do arquivo ‘ notas_um_ano.csv’ enviados pelo parceiro não contém a identificação dos gasistas, o que faz com o grupo não consiga reproduzir os atendimentos aos chamados com os novos algoritmos implementados, e nós utilizamos dados dessa tabela com a latitude e longitude.

&emsp; Também, os dados de hora, localização, dia e gasista apresentam grande divergência de dados e impossibilita a geração de custos do algoritmo do parceiro. Por fim, não temos registro o suficiente das variáveis do algoritmo que o parceiro utiliza para gerar uma boa comparação. O  que foi possível comparar são os dados que estão nas tabelas de resultados de teste acima.


# Análises de Complexidade

## Introdução à Análise de Complexidade

&emsp;A análise de complexidade é utilizada para medir a eficiência de um algoritmo em tempo de execução e uso de memória. A complexidade é expressa usando a notação Big-O (O), que representa o melhor caso do tempo de execução, Ômega (Ω), que representa o pior caso, e Theta (Θ), que indica o caso médio. Utilizamos esse tipo de análise de complexidade para identificar possíveis melhoras dos resultados e desempenho dos algoritmos implementados no projeto.

## Complexidade do Algoritmo Húngaro

&emsp;O Algoritmo Húngaro tem uma complexidade variável pois depende da forma como é aplicado e dos dados utilizados. A versão baseada em listas de adjacência apresenta uma complexidade de tempo de **$O(n^3)$**, podendo chegar a **$O(n^2 log n)$** em alguns casos. Baseado na implementação do nosso projeto:

### Melhor Caso

- **($Ω(n^2)$)**: Em casos onde a matriz de custo já é gerada em uma configuração que nos permite encontrar de forma rápida a melhor solução.

&emsp;O Melhor Caso é um cenário em que a matriz de custos já chega praticamente pronta para a solução ideal. Nesse contexto, os valores distribuídos permitem que, após uma única varredura e aplicação das reduções necessárias, cada linha e coluna identifique rapidamente uma atribuição de menor custo. Aqui, a configuração dos dados é tal que os custos mínimos aparecem de forma alinhada, eliminando a necessidade de iterações adicionais para ajustar ou alternar atribuições.

### Caso Médio 

- **(Θ(n^3))**: Na maioria dos casos o algoritmo precisará percorrer toda matriz múltiplas vezes até encontrar o caso ótimo, isso leva a uma complexidade de tempo de **$O(n^3)$**.

&emsp;No Caso Médio, a situação tende a ser mais complexa, pois os dados da matriz de custos não estão perfeitamente organizados para uma solução imediata. Em geral, embora existam custos baixos distribuídos pela matriz, eles demandam diversas iterações para identificar o conjunto de atribuições que minimiza o custo total. Durante esse processo, o algoritmo realiza múltiplas passagens para reavaliar custos e fazer ajustes finos.

### Pior Caso 

- **(O(n^3))**: Em casos que a matriz de custo se encontra em uma configuração média por assim dizer, ou seja exige mais iterações para encontrar o caminho ótimo. Isso leva o algoritmo a gastar mais tempo a complexidade.

&emsp;Por fim, no Pior Caso, a configuração da matriz apresenta uma distribuição de custos desfavorável, onde os menores valores estão dispostos de forma a causar conflitos entre as diversas linhas e colunas. Isso obriga o algoritmo a percorrer inúmeras iterações para resolver esses conflitos e encontrar uma correspondência entre as tarefas e os agentes de modo que o custo total seja minimizado. Em tal cenário, quase todos os elementos da matriz precisam ser sistematicamente avaliados e ajustados, o que resulta no máximo de operações e, consequentemente, na complexidade O(n³).



## Complexidade do Algoritmo Gale-Shapley

&emsp;O Algoritmo Gale-Shapley, tem como proposta resolver o problema do casamento estável e tem uma complexidade de **$O(n^2)$** que independe da configuração inicial dos dados.

### Melhor Caso
- **($Ω(n^2)$)**: Ocorre quando as preferências são perfeitamente ordenadas e o emparelhamento é encontrado com o menor número possível de propostas.

&emsp;O melhor caso, é situação em que os candidatos possuem listas de preferência ordenadas de forma exata, ou seja, o primeiro candidato de cada lista acaba sendo o par ideal para o outro lado. Assim, na primeira rodada de propostas, cada agente propõe e é imediatamente aceito pelo parceiro que está no topo da sua lista, resultando num emparelhamento estável sem a necessidade de repetições ou recusas.


### Caso Médio 

- **($Θ(n^2)$)**: Em entradas de dados aleatórias, o algoritmo segue o mesmo caminho de execução, mantendo-se dentro da mesma complexidade.

&emsp;No caso médio, as listas de preferência são formadas de maneira aleatória. Aqui, o algoritmo ainda realiza, em geral, O(n²) operações, mas com um fluxo de execução misto, onde alguns agentes encontram seus parceiros favoráveis nas primeiras tentativas, enquanto outros precisam propor para vários candidatos antes de encontrar um encaixe estável.

### Pior Caso 
- **($O(n^2)$)**: Mesmo nas piores condições, onde cada agente precisa percorrer toda a lista de preferência antes de encontrar um emparelhamento estável, a complexidade permanece $O(n^2)$.

&emsp; Um exemplo do pior caso seria quando os candidatos do primeiro grupo têm, em suas listas, todos os membros do segundo grupo em ordem inversa ao desejado, fazendo com que cada proposta seja inicialmente recusada até que se chegue à última opção disponível

Apesar de mais rápido o algoritmo Gale-Shapley não garante a solução ótima, mas sim uma solução estável, o que pode ser mais interessante em alguns casos com grande entrada de dados para alocação, por exemplo.

## Complexidade da Geração das Matrizes de Custo

&emsp;Para a execução dos algoritmos há necessidade de gerarmos os dados de relacionamento entre os pontos. No contexto do nosso projeto a geração das matrizes de custo ocorre a partir de uma equação que leva em conta diversos fatores como distancia e coeficientes de zona e gravidade. Também, é bom ressaltar que as matrizes de custo utilizada no Algoritmo Gale Shapley é composta pelas listas de preferência, e pelos arrays que contém todos os gasistas e atendimentos utilizados no cálculo, enquanto o algoritmo Húngaro utiliza apenas uma matriz de custo que contém  os custo das designações entre os gasistas e os chamados.
 
&emsp;No entanto, a complexidade da geração das matriz de custo é de **$O(n^2)$** para ambos os algoritmos.

# Ajustes

&emsp;O algoritmo implementado no projeto é muito parecido com a literatura clássica, e quase não fizemos adaptações a ele, no entanto, existe um ajuste que é relevante ser citado, que é a forma na qual utilizamos a lista de preferências das duas partes envolvidas no algoritmo.

## Funcionamento padrão

&emsp;Explicando mais sobre o estilo clássico de funcionamento, o algoritmo Gale-Shapley utiliza a lista de preferência como um elemento central para definir as prioridades de cada participante na busca por uma combinação estável. Na prática, cada indivíduo organiza uma lista com os possíveis parceiros em ordem de preferência, de forma que os candidatos mais desejados apareçam no topo.

&emsp;Durante o funcionamento do algoritmo, os participantes de um dos grupos iniciam o processo de "propostas" aos parceiros preferenciais, começando pelo primeiro da sua lista. Se o parceiro proposto ainda não estiver comprometido, a união é estabelecida; caso contrário, ele avalia o novo candidato comparando-o com o atual compromisso. Se o novo candidato for considerado mais adequado de acordo com os seus critérios de preferência, ele aceita a nova proposta, e o antigo parceiro torna-se disponível para novas propostas. Este ciclo se repete até que todos os elementos de um dos grupos tenham sido emparelhados de maneira que nenhuma troca de parceiros beneficie ambos os lados, garantindo assim a estabilidade do resultado.

## Nossa aplicação

&emsp;Para que o algoritmo fosse adequado ao nosso projeto, fizemos com que duas listas de preferência sejam criadas com base nos custos calculados entre elas. Primeiramente, teremos estes dois lados que irão escolher seus “parceiros estáveis”, um dos lados são os gasistas, que vão escolher primeiro seus ‘parceiros’ e por isso terão melhores resultados na sua lista de preferências (seus parceiros estarão mais bem alocados na lista de preferência, comparando com as alocações dos chamados), o outro lado são os chamados, que também tem a sua lista de preferências com os seus gasistas preferidos.

&emsp;A lista de preferências é constituída da seguinte forma, os custos de designação são calculados entre todos os gasistas e chamados que entram na conta, ou seja, adicionamos os custos de um gasista ser deslocado para todos os diferentes chamados e isso ocorre com todos os gasistas. A lista de preferências é construída de forma crescente com os custos, o chamado preferido pelo gasista é o que tem menor custo, o menos preferido é o que tem maior custo. Da mesma forma, a lista de preferências das chamadas está organizada em ordem crescente, com o menor custo de deslocamento do gasista sendo o seu preferido, e o com maior custo sendo o seu menos preferido, e entre esses dois extremos da lista estão todos os outros custos organizados em ordem crescente.

&emsp;Diante disso, esse é o ajuste que fizemos ao nosso algoritmo. Esse tipo de organização das preferências e cálculo de custos fez com que o nosso algoritmo pudesse funcionar nesse cenário de aplicação do projeto. Essas adaptações acabam funcionando bem e conseguem rodar um resultado satisfatório de designação do gasista ao chamado.


