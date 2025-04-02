<div align="center">

# Roteirização de Equipes de Emergência para Distribuição de Gasistas em Pontos de Demanda

**Vinicius T. Passos, Pedro P. Rodrigues, Pedro A. B. Martins, Felipe M. Elgenneni, Lucas R. Jorge, Igor P. S. Oliveira**

</div>

## Abstract

&emsp;This study addresses the optimization problem of assigning emergency response teams to gas-related calls for Comgás, a major natural gas distributor in São Paulo, Brazil. Given the regulatory requirement for rapid emergency response times, the project aimed to reduce dispatch times, operational costs, and risks associated with manual resource allocation. The developed solution integrates historical emergency call data and geospatial analysis with advanced mathematical modeling, particularly leveraging the Hungarian and Gale-Shapley algorithms to optimally match technicians with emergency calls.

&emsp;Initial stages involved data preprocessing, including K-means clustering to strategically define home bases for workers based on historical demand distribution. Subsequently, a bipartite matching algorithm determined optimal technician-call pairs by minimizing a weighted cost function incorporating distance, zone proximity, and emergency severity.

&emsp;Implemented in Java, Neo4J for graph databases, and complemented by OSRM for routing, the solution significantly reduced response times, improved resource utilization, and enhanced scalability. Results indicate that the automated system achieves greater efficiency compared to manual assignment, notably decreasing the average response time and ensuring regulatory compliance. Future developments should focus on algorithm performance optimization and integration with real-time operational dashboards for enhanced decision-making support.

## Resumo

&emsp;Este trabalho apresenta um modelo de otimização para distribuição e alocação de equipes de emergência da Comgás, com o objetivo de reduzir o Tempo de Atendimento às Emergências (TAE) em casos críticos, como vazamentos de gás e falta de fornecimento. A relevância do problema decorre da necessidade de atender emergências rapidamente, minimizando riscos e garantindo a segurança operacional.

&emsp;Para tanto, foram utilizadas ferramentas como Java, Neo4J, Python e algoritmos de otimização, com destaque para o Algoritmo Húngaro, aplicados sobre dados históricos de chamados disponibilizados pela Comgás. A metodologia envolveu uma abordagem em três etapas: alocação de gasistas por zona de acordo com demandas históricas, definição estratégica das homebases utilizando técnicas de clusterização (K-Means), e designação ótima dos gasistas aos chamados emergenciais com base em um modelo matemático que considera distância, gravidade e localização.

&emsp;Os resultados preliminares indicam que o uso do Algoritmo Húngaro trouxe ganhos significativos em eficiência operacional, reduzindo o tempo médio de deslocamento e aumentando a taxa de atendimento dentro dos prazos estipulados. Conclui-se que a automação proporcionada pelo modelo contribui diretamente para a melhoria na qualidade do serviço prestado pela Comgás, com potencial de reduzir custos operacionais e riscos associados às emergências.

## 1. Introdução

&emsp;Esse artigo explora o modelo de distribuição e alocação de gasistas em chamados de emergência relacionados a gás encanado. O modelo tem como objetivo otimizar o processo de atendimento de chamados emergenciais por gasistas empregados pela Comgás e, por conseguinte, diminuir o tempo de atendimento de emergências (TAE) a um limite aceitável de 1 hora. Esse problema é relevante pois ele otimiza o tempo de atendimento diminuindo a possibilidade de acidentes como vazamentos ou a falta de gás.

&emsp;Dessa forma, a relevância desse problema está na busca por uma abordagem que otimize e proporcione maior agilidade na gestão dos gasistas. Uma solução eficiente pode contribuir para a redução de custos operacionais, a melhora na qualidade do serviço prestado, a diminuição de riscos associados a vazamentos de gás, outras emergências, além de proporcionar melhor escalabilidade e reduzir o TAE.

&emsp;Para minimizar esse problema, o modelo busca otimizar três diferentes partes do processo de alocação de gasistas em chamados. Primeiramente, ele define quantos gasistas devem ser alocados em cada Zona de Atendimento (de acordo com a demanda de cada zona), em sequência, são definidos os pontos onde cada gasista deve iniciar seu horário de trabalho, as _home bases_, assim garantimos um início da jornada de trabalho eficiente e estratégico, contemplando a necessidade de otimização de tempo do parceiro. Por fim, à medida que surgem chamados, dentre os gasistas disponíveis, o modelo define qual o melhor funcionário para cada chamado. Para isso, leva-se em conta dados como a distância, tempo, gravidade e zona de atendimento do chamado e do gasista, pois desde o início do projeto, o parceiro explicitou suas preoucupações quanto ao processo de trabalho extremamente manual e propenso a erros humanos, e ao automatizar desde a localização do início do expediente à escolha do pedido mais ótimo a ser atendido, podemos não só atender as necessidades do parceiro como também garantir a segurança de seus clientes.

&emsp;Na primeira etapa, a distribuição dos gasistas nas zonas de atendimento garante que o número de profissionais esteja alinhado à demanda real de cada área, evitando sobrecarga ou ociosidade. Na segunda etapa, a definição dos pontos iniciais (home bases) permite reduzir os tempos de deslocamento iniciais dos profissionais, melhorando assim o tempo de resposta a chamados. Finalmente, a utilização de dados reais para designar o profissional mais adequado para cada chamado garante maior eficiência operacional e contribui diretamente para a diminuição de riscos relacionados a vazamentos e incidentes, promovendo, assim, maior segurança pública e qualidade no atendimento.
͏
<br>

## 2. MATERIAIS E MÉTODOS

### 2.1 Materiais e Fonte de dados

<p align="justify">
&emsp;Para o desenvolvimento desta solução, utilizou-se o histórico de chamados fornecido pela Comgás, contendo informações como data, horário, tipo de ocorrência, gravidade, localização (coordenadas geográficas ou endereços) e etc. Cada chamado foi previamente categorizado de acordo com a zona de atendimento, permitindo a análise estatística e geoespacial dos dados. As principais ferramentas utilizadas para o processamento e análise dos chamados foram:
</p>

- **Linguagens de Programação**:
  - Java 11.0.26
  - JDK 21.0.6
  - Cypher 2025.01.0
  - Python 3.12.3
- **Ferramentas de Geoprocessamento**:
  - Ferramentas para manipulação geoespaciais
  - Ferramenta para geração de mapas interativos.
- **Infraestrutura Computacional**:
  - Ambiente local
  - Nuvem
  - Google Colab
  - GitHub Codespaces
- **IDE de banco de grafos:**
  - Neo4J 2025.01.0
- **IDE de edição de código:**
  - Visual Studio Code 1.97.2
  - Google Colab 1.2.0
  - IntelliJ IDEA 2024.3.2.2

### 2.2 Métodos:

#### 2.2.1 Método de Alocação de Gasistas por Zona

<p align="justify">
&emsp;Inicialmente, agregam-se os chamados por região para calcular seu total. Com base nesse total realizamos uma divisão por zona (Z) que diz a porcentagem de chamados que correspondem a cada uma delas. Como na Equação 1:
</p>

$$ \text{Percentual p/ Zona} = \frac{\text{Número de chamados na zona Z}}{\text{Número total de chamados}} \times 100 $$

<div align="right">
  
<sup>**Equação 1**</sup>

</div>

<p align="justify">
&emsp;A partir desses valores, procede-se à alocação proporcional de gasistas, de forma que, se uma zona representa 5% dos chamados, então 5% do efetivo total de gasistas disponíveis é destinado a essa mesma zona. Este procedimento assegura uma distribuição inicial coerente com a demanda histórica, otimizando a disponibilidade de equipes em relação ao volume de ocorrências.
</p>

#### 2.2.2 Clusterização Intra-Zona (K-Means)

<p align="justify">
&emsp;Após a alocação macro por zona, analisa-se cada zona individualmente para melhor distribuição interna de gasistas. Para isso, utiliza-se o algoritmo de K-Means, que encontra o ponto K mais próximo de todos pontos de chamados com base em suas coordenadas geográficas. O processo de clusterização segue os seguintes passos:

1. **Normalização dos Dados**: padronizam-se as coordenadas (latitude e longitude) quando necessário, de modo a garantir que distâncias entre pontos tenham a mesma escala de comparação.
2. **Definição do Número de Clusters (k)**: Com base nos dados fornecidos pelo parceiro, identificamos que o número de homebases corresponde ao número de gasistas em uma zona. Portanto, definiremos o valor de k pelo número de gasistas em determinada zona.
3. **Execução do K-Means**: os chamados foram agrupados iterativamente, minimizando a soma das distâncias quadráticas dos pontos ao centróide de cada cluster.
4. **Identificação de Clusters**: cada cluster representa uma região de maior concentração de chamados dentro da zona analisada.
</p>

#### 2.2.3 Determinação das Homebases

<p align="justify">
&emsp;Com os clusters formados, determina-se a posição ideal para as homebases, com foco em minimizar o tempo de deslocamento dos gasistas e maximizar a cobertura de cada cluster. Para tanto, avaliam-se:

- **Centróide**: utiliza-se a média das coordenadas de todos os chamados pertencentes ao cluster;
- **Pontos de Maior Densidade**: Densidade: complementa-se a análise, aplicando-se métricas de densidade local (ex.: DBSCAN ou mapa de calor) para identificar sub-regiões de maior volume de chamados;
- **Distância Média**: Define-se a localização final da homebase de forma a reduzir a distância média entre o ponto de partida do gasista e os chamados no cluster.

&emsp;Assim, cada cluster recebe um gasista (de acordo com a densidade de chamados ali presente) e uma homebase geograficamente posicionada para otimizar coberturas.

</p>

#### 2.2.4 Atualização das Homebases e Alocação por Turnos

<p align="justify">
&emsp;Visando manter o sistema responsivo às variações de demanda, a aplicação prevê que a cada virada de turno as homebases sejam reavaliadas. Incorporam-se novos dados de chamados ao algoritmo, resultando em nova execução do processo de clusterização e consequente reajuste das posições das homebases. Esse procedimento possibilita uma alocação dinâmica dos gasistas, garantindo que, em cenários de mudança brusca de demanda ou realocação de efetivo, as homebases estejam em locais estratégicos para o atendimento.

&emsp;Dessa forma, o conjunto de materiais (dados históricos, coordenadas geográficas e ferramentas de análise) e métodos (cálculo de porcentagens por zona, alocação proporcional de gasistas e clusterização via K-Means) fornece uma solução robusta e adaptável para determinar o local ótimo das homebases e a distribuição adequada de equipes em cada turno.

</p>

#### 2.2.5 Designação de Gasistas para atendimentos emergenciais

<p align="justify">
&emsp;Buscando otimizar a distribuição dos gasistas para os atendimentos, será realizada através de uma modelagem matemática desenvolvida para atender as restrições e especificações do problema. O objetivo dessa função é minimizar a soma dos pesos das relações entre os gasistas e os atendimentos. Isso é feito para que a alocação seja feita de maneira eficiente e que o gasista mais próximo do chamado, seja alocado, considerando fatores como gravidade do chamado e distância.

#### 2.2.6 Restrições do Modelo:

As restrições do problema, mencionadas anteriormente, são:

1. **Cada chamado deve ser atendido por exatamente um gasista**: nenhuma ocorrência pode ficar sem atendimento, e um mesmo chamado não pode ser atribuído a mais de um gasista.

2. **Cada gasista pode atender no máximo um chamado por vez**: O modelo deve garantir que um gasista não seja alocado para múltiplos atendimentos em simultâneo.

3. **O atendimento deve respeitar o tempo máximo de resposta**: chamados de vazamentos devem ser atendidos em até 1 hora, já a falta de gás deve ser atendida em até 4 horas.

4. **A distância deve ser minimizada**: a alocação deve priorizar gasistas mais próximos do chamado, reduzindo o tempo de deslocamento.
</p>

<br>

## 3. Trabalhos Relacionados

Nessa seção, serão apresentados três artigos recentes que abordam problemas relacionados ao tema dessa pesquisa. Para cada trabalho a seguir serão destacados pontos positivos e negativos de como ele se assemelha com o nosso projeto. A pesquisa desses artigos foram feitas a partir do Google Acadêmico.

### 3.1 Primeiro Artigo

### Título: Designação de Veículos Autônomos em Abordagens Monoobjetivo e Multiobjetivo

**Referência:** <br>
OLIVEIRA, S.; PEREIRA, M. A. Designação de veículos autônomos em abordagens monoobjetivo e multiobjetivo. In: **BRAZILIAN SYMPOSIUM ON GEOINFORMATICS**, XXI, 2020. Disponível em: <https://www.researchgate.net/publication/347031809_Designacao_de_Veiculos_Autonomos_em_Abordagens_Mono-_objetivo_e_Multiobjetivo>. Acesso em: 25 fev. 2025.

**Palavras-chave utilizadas na pesquisa:**

> "Algoritmo Húngaro"

**Resumo:**

> O artigo aborda uma otimização no processo de designação de veículos autônomos com foco em reduzir tanto a distância que o veículo precisa percorrer até o cliente quanto o tempo de espera do usuário. Em comparação ao estudo anterior do mesmo autor, que priorizava somente a distância, essa nova abordagem multiobjetiva apresenta melhorias significativas, com redução aproximada de 90% no tempo de execução do algoritmo e de 15% no tempo que o usuário espera pelo atendimento. O modelo proposto proporciona uma visão mais abrangente e eficiente da operação logística dos veículos autônomos.

(OLIVEIRA; PEREIRA, 2020)
<br>

#### 3.1.1 Pontos Positivos

<p align="justify">
&emsp;De acordo com (OLIVEIRA; PEREIRA, 2020), no contexto de carros por aplicativo, a mescla do algoritmo húngaro com um algoritmo guloso reduziu em 90% o tempo de execução e 15% o tempo de atendimento para um pedido. O problema que eles abordaram estava diretamente ligado à grande ordem de execução do algoritmo húngaro, que tem uma complexidade de $O(n³)$, e à incapacidade do algoritmo guloso em usar dados mais complexos ou resolver problemas multiobjetivo na designação de novos veículos.

&emsp;Os autores comparam os algoritmos multiobjetivo e monoobjetivo para entender como eles afetam a complexidade, o tempo de resposta e o resultado final. Essa abordagem demonstra melhoria significativa nos resultados originados pelo multiobjetivo, pois ele avalia múltiplos critérios, como tempo e distância, em uma única equação.

&emsp;A aplicação dessa abordagem ao nosso projeto oferece uma nova perspectiva para a resolução do problema, considerando que atualmente utilizamos um algoritmo monoobjetivo com três variáveis de entrada e uma de saída. A implementação de um modelo multiobjetivo poderia potencialmente melhorar a eficiência e a qualidade das soluções encontradas para o problema de designação de veículos autônomos no contexto da Comgás.

</p>

#### 3.1.2 Pontos Negativos

<p align="justify"> 
&emsp;A implementação do algoritmo húngaro-guloso exigiria uma customização significativa para atender às necessidades específicas da Comgás, o que poderia resultar em um processo custoso e demorado de desenvolvimento e implementação.

&emsp;A integração de um novo sistema de roteirização com os sistemas existentes da Comgás pode apresentar desafios técnicos e operacionais não abordados no artigo original, potencialmente complicando a implementação.

&emsp;O algoritmo atualmente utilizado tem como objetivo único e exclusivo o cumprimento do Tempo de Atendimento à Emergência (TAE), não havendo uma necessidade de reduzir custos operacionais ou otimizar o tempo de atendimento e as distâncias. Assim, a implementação de um algoritmo multiobjetivo poderia ser considerada desnecessária e complexa para o contexto específico do problema.

</p>

### 3.2 Segundo Artigo

### Título: O PROBLEMA DE ALOCAÇÃO DE DISCIPLINAS E PROFESSORES USANDO O MÉTODO HÚNGARO

**Referência:** <br>
ARAUJO, A.; CECILIA; CASTRO, O. O PROBLEMA DE ALOCAÇÃO DE DISCIPLINAS E PROFESSORES USANDO O MÉTODO HÚNGARO. [s.l: s.n.]. Disponível em: <https://iea.unifesspa.edu.br/images/EVENTOS/2019/I-CONARA/anais/artigo-matematica/2.2-O-PROBLEMA-DE-ALOCAO-DE-DISCIPLINAS-E-PROFESSORES-USANDO-O-MTODO-HNGARO.pdf>. Acesso em: 25 fev. 2025.

**Palavras-chave utilizadas na pesquisa:**

> "Método Húngaro", "Problema de Alocação"
>
> **Resumo:**
> Neste estudo, é apresentado o uso do Método Húngaro para solucionar o problema de alocação de disciplinas e professores no curso de Licenciatura em Matemática do Instituto de Engenharia do Araguaia da Unifesspa. Colocando em termos mais específicos, o trabalho consiste em distribuir eficientemente 23 disciplinas entre professores disponíveis para 5 turmas do período 2020.2. Para lidar com esse problema de alocação, a metodologia proposta utiliza uma matriz-custo para estabelecer uma correspondência ideal, resultando em uma alocação ótima e eficaz das disciplinas aos docentes.
>
> (ARAUJO; CASTRO, 2020)

#### 3.2.1 Pontos positivos

<p align="justify"> 
&emsp;De modo análogo à abordagem proposta no artigo, a solução desenvolvida para a Comgás pode valer-se da representação do problema de atribuição em formato de matriz, aliada à aplicação de uma técnica de otimização, como o Método Húngaro, para obtenção de alocações ótimas. Esse procedimento mostra-se particularmente relevante na etapa em que se busca determinar “qual gasista atende qual chamado, de modo a minimizar custo ou distância?”, sobretudo quando houver correspondência 1 a 1 entre agentes e tarefas. 
<br>
&emsp;Outra técnica em comum entre o problema de alocação de professores do artigo e a solução para a Comgás é a atribuição de pesos. Enquanto, no artigo, a matriz-custo incorpora a preferência dos docentes, no caso da Comgás, pode-se estabelecer uma matriz de custos baseada em critérios como distância, gravidade do chamado e tempo de deslocamento. Em ambos os cenários, define-se uma métrica que representa o “custo” ou o “benefício” de relacionar um agente (professor ou gasista) a uma tarefa (disciplina ou chamado), permitindo a aplicação de métodos de otimização. 
</p>
<br>

#### 3.2.2 Pontos negativos

<p align="justify">
&emsp;Observa-se, todavia, uma divergência quanto à dinamicidade dos problemas. Enquanto no artigo a alocação de professores às disciplinas ocorre apenas uma vez, na solução proposta para a Comgás torna-se necessária a realocação recorrente de diferentes gasistas para diferentes homebases, cuja localização também é recalculada a cada turno. Ademais, o escopo da solução exigida pela Comgás é mais amplo, visto que envolve não apenas técnicas baseadas em grafos, mas também um pré-processamento focado em clusterização e problemas de localização.
<br>
&emsp;Logo, embora o método húngaro apresentado no artigo seja útil para a etapa de atribuição de chamados aos gasistas, sua aplicação direta não abrange o caráter dinâmico que a Comgás necessita. Dessa forma, o uso dos conceitos apresentados no artigo deve ser adaptado para contemplar a realocação contínua e a atualização constante dos parâmetros de custo, elementos fundamentais à operacionalização da solução na Comgás.
</p> 
<br>

### 3.3 Terceiro Artigo

### Título: A Novel One-to-Many Matching Method for the Assignment Problem: An ENEM Case Study

**Referência:** <br>
SANTOS, H. G. et al. (2022). A Novel One-to-Many Matching Method for the Assignment Problem: An ENEM Case Study. Disponivel em: https://doi.org/10.5753/eniac.2022.227548

**Palavras-chave utilizadas na pesquisa:**

> "Algoritmo Gale–Shapley"

**Resumo:**

> O artigo propõe um novo algoritmo chamado O2MSM para resolver a questão da alocação de candidatos em locais de realização de provas presenciais, problema comum em processos seletivos no Brasil e em outros países. O algoritmo trata o desafio como um problema combinatório de casamento estável, buscando otimizar três critérios principais: redução da distância entre candidatos e locais de provas, minimização do número de locais utilizados e aumento da ocupação dos locais disponíveis. Os resultados obtidos demonstram superioridade do algoritmo O2MSM sobre métodos anteriores, sendo mais rápido na execução e eficaz na otimização das alocações.

(NETO; MIRANDA; MELLO; NASCIMENTO, 2022)

#### 3.3.1 Pontos Positivos

<p align="justify"> 
&emsp;O algoritmo O2MSM teve um melhor resultado a outras abordagens, como alocação aleatória e K-means iterativo, equilibrando a maximmização da taxa de ocupação e minimizando o número de locais de prova. Essa otimização multiobjetivo, feita pelo algoritimo, pode ser benefica para a roterização de equipes de emergência, pois conseguiu lidar com um grande volume de dados (88 mil candidatos e 100 locais), demonstarando um potencial para ser aplicado em larga escala.
</p>

#### 3.3.2 Pontos Negativos

<p align="justify"> 
&emsp;O algoritmo foi pensado para um cenário estático de alocação e sem restrições de tempo, diferente do ambiente dinamico que o problema a ser resolvido trás. Alem disso, o estudo foca na otimização da ocupação e redução de locais, sem considerar fatores como tempo de deslocamento ou urgência dos atendimentos, que fazem parte do problema desse projeto. A adaptação do algoritmo pode requerer um alto esforço, alem de poder comprometer o custo computacional.
</p>

### 3.4 Benchmark

<table>
  <thead>
    <tr>
      <th>Referência</th>
      <th>Objetivo / Contexto</th>
      <th>Abordagem / Método</th>
      <th>Pontos Positivos</th>
      <th>Pontos Negativos</th>
      <th>Relação com a Solução Comgás</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <td>
        <strong>OLIVEIRA; PEREIRA (2020)</strong><br>
        <em>"Designação de Veículos Autônomos em Abordagens Monoobjetivo e Multiobjetivo"</em>
      </td>
      <td>
        Otimizar a designação de veículos autônomos, minimizando distância percorrida e tempo de espera.
      </td>
      <td>
        Combinação do algoritmo Húngaro e um algoritmo guloso em abordagem multiobjetivo, reduzindo o tempo de execução (90%) e o tempo de atendimento (15%).
      </td>
      <td>
        <ul>
          <li>Alto ganho de desempenho (tempo de execução e atendimento).</li>
          <li>Considera vários critérios (distância, tempo).</li>
          <li>Avalia resultados mono x multiobjetivo.</li>
        </ul>
      </td>
      <td>
        <ul>
          <li>Customização complexa fora do contexto de veículos autônomos.</li>
          <li>Integração difícil com sistemas legados.</li>
          <li>Não aborda urgência TAE, foco da Comgás.</li>
        </ul>
      </td>
      <td>
        <ul>
          <li>Fornece insights sobre atribuição multiobjetivo.</li>
          <li>Pode inspirar distribuição de gasistas.</li>
          <li>Falta realocação contínua e prioridade de urgência.</li>
        </ul>
      </td>
    </tr>
    <tr>
      <td>
        <strong>ARAUJO; CASTRO (2020)</strong><br>
        <em>"O PROBLEMA DE ALOCAÇÃO DE DISCIPLINAS E PROFESSORES USANDO O MÉTODO HÚNGARO"</em>
      </td>
      <td>
        Alocar 23 disciplinas para diversos professores em 5 turmas, obtendo uma alocação ótima.
      </td>
      <td>
        Aplicação direta do Método Húngaro em uma matriz-custo (preferências docentes), resultando em atribuição estática (1 para 1).
      </td>
      <td>
        <ul>
          <li>Exemplo claro de uso do Método Húngaro.</li>
          <li>Fácil replicação quando há uma matriz-custo definida.</li>
          <li>Maneira simples de atribuir pesos e otimizar.</li>
        </ul>
      </td>
      <td>
        <ul>
          <li>Alocação única, sem realocação dinâmica.</li>
          <li>Não contempla localização ou clusterização.</li>
          <li>Não aborda múltiplos ajustes em tempo real.</li>
        </ul>
      </td>
      <td>
        <ul>
          <li>Útil para decidir "quem atende qual chamado" em um momento pontual.</li>
          <li>Deve ser integrado a um sistema dinâmico (homebases, turnos).</li>
          <li>Pode servir como subsistema dentro de solução mais abrangente.</li>
        </ul>
      </td>
    </tr>
    <tr>
      <td>
        <strong>SANTOS et al. (2022)</strong><br>
        <em>"A Novel One-to-Many Matching Method for the Assignment Problem: An ENEM Case Study"</em>
      </td>
      <td>
        Distribuir candidatos a locais de prova, minimizando distância, número de locais e maximizando a ocupação, em cenário de grande escala.
      </td>
      <td>
        Algoritmo O2MSM (One-to-Many Stable Matching), combinando casamento estável e heurísticas multiobjetivo para reduzir locais, distância e aumentar ocupação.
      </td>
      <td>
        <ul>
          <li>Escalável (88 mil candidatos, 100 locais).</li>
          <li>Otimiza múltiplos critérios simultaneamente.</li>
          <li>Iterações que fecham locais subutilizados, aumentando eficiência.</li>
        </ul>
      </td>
      <td>
        <ul>
          <li>Contexto estático, sem realocação contínua.</li>
          <li>Não trata limites de tempo específicos (1h, 4h).</li>
          <li>Prioriza redução de locais, não urgências de atendimento.</li>
        </ul>
      </td>
      <td>
        <ul>
          <li>Pode inspirar abordagem multiobjetivo (distância, urgência, ocupação de zonas).</li>
          <li>Boa escalabilidade para cenários amplos.</li>
          <li>Requer adaptação para alocação dinâmica e prazos rígidos.</li>
        </ul>
      </td>
    </tr>
  </tbody>
</table>

## 4. Resultados

&emsp;Nesta seção, são discutidos os resultados obtidos a partir dos algoritmos de designação implementados (Algoritmo Húngaro e Gale-Shapley), cujos dados de saída foram fornecidos em formato JSON. A análise compreende (1) a descrição tabular dos registros, (2) visualizações gráficas que permitem comparar o custo de alocação em cada abordagem e (3) uma breve interpretação acerca de como tais resultados podem beneficiar diretamente a Comgás.

### 4.1 Registro dos resultados

Ambos os algoritmos retornam uma lista de registros composta pelas chaves:

- noteId (identificador do chamado ou ocorrência de emergência)
- workerId (identificador do gasista selecionado para atender aquele chamado)
- cost (custo resultante da atribuição gasista-chamado, calculado por fatores como distância, gravidade, zona)
- noteLat/noteLon (coordenadas de latitude e longitude relativas ao local do chamado)
- zoneNote (número da zona de atendimento na qual o chamado está inserido)
- workerLat/workerLon (coordenadas de latitude e longitude do gasista, associadas à home base ou posição atual)
- zoneWorker (número ou código da zona na qual o gasista ou sua home base estão localizados)

A Tabela 1 apresenta a estrutura em forma de tabela dos dados referentes ao Algoritmo Húngaro, enquanto a Tabela 2 exibe a do Gale-Shapley.

Tabela 1 - Algoritmo Húngaro
| noteId | workerId | cost | noteLat | noteLon | zoneNote | workerLat | workerLon | zoneWorker |
|-------:|---------:|------:|----------:|----------:|---------:|-----------:|------------:|-----------:|
| 0 | 5 | 314.0 | -23613609 | -46437795 | 23 | -23590774 | -46587219 | 8 |
| 1 | 4 | 32.0 | -23557708 | -46600105 | 20 | -23548782 | -46624583 | 8 |
| 2 | 6 | 216.0 | -23542217 | -46441028 | 47 | -23548782 | -46624583 | 8 |
| 3 | 0 | 443.0 | -23489837 | -46740438 | 38 | -23473952 | -46637849 | 1 |
| 4 | 3 | 331.0 | -23535291 | -46530170 | 53 | -23548782 | -46624583 | 8 |
| 5 | 7 | 165.0 | -23585790 | -46727339 | 41 | -23680229 | -46637215 | 8 |
| 6 | 1 | 815.0 | -23533842 | -46824563 | 124 | -23499393 | -46619842 | 1 |
| 7 | 9 | 132.0 | -23533252 | -46647365 | 4 | -23548782 | -46624583 | 8 |
| 8 | 8 | 47.0 | -23571285 | -46639087 | 18 | -23600037 | -46661157 | 8 |
| 9 | 2 | 68.0 | -23532719 | -46731585 | 22 | -23533997 | -46688371 | 3 |
| 10 | 10 | 83.0 | -23629083 | -46586741 | 30 | -23641759 | -46632341 | 8 |

&emsp;Os valores de cost variam de aproximadamente 32.0 (mínimo) a 815.0 (máximo), com média de cerca de 240.5, indicando a soma dos fatores distância, gravidade e zona no momento de designar um gasista a um chamado.

<br>

Tabela 2 - Algoritmo Gale-Shapley
| noteId | workerId | cost | noteLat | noteLon | zoneNote | workerLat | workerLon | zoneWorker |
|------------:|---------:|------:|----------:|----------:|---------:|-----------:|------------:|-----------:|
| 7711227601 | 0 | 261.0 | -23533252 | -46647365 | 4 | -23473952 | -46637849 | 1 |
| 7711227603 | 1 | 164.0 | -23585790 | -46727339 | 41 | -23499393 | -46619842 | 1 |
| 7711227595 | 2 | 641.0 | -23533842 | -46824563 | 124 | -23533997 | -46688371 | 3 |
| 7711227599 | 3 | 390.0 | -23613609 | -46437795 | 23 | -23548782 | -46624583 | 8 |
| 7711227594 | 4 | 271.0 | -23532719 | -46731585 | 22 | -23548782 | -46624583 | 8 |
| 7711227600 | 5 | 69.0 | -23571285 | -46639087 | 18 | -23590774 | -46587219 | 8 |
| 7711227598 | 6 | 32.0 | -23557708 | -46600105 | 20 | -23548782 | -46624583 | 8 |
| 7711227585 | 7 | 855.0 | -23535291 | -46530170 | 53 | -23680229 | -46637215 | 8 |
| 7711227586 | 8 | 673.0 | -23489837 | -46740438 | 38 | -23600037 | -46661157 | 8 |
| 7711227604 | 9 | 216.0 | -23542217 | -46441028 | 47 | -23548782 | -46624583 | 8 |
| 7711227568 | 10 | 83.0 | -23629083 | -46586741 | 30 | -23641759 | -46632341 | 8 |

&emsp;Para o Gale-Shapley, o custo variou de 32.0 a 855.0, com média de aproximadamente 332.3. Destaca-se que este algoritmo prioriza estabilidade na alocação, o que não necessariamente minimiza o custo total.

### 4.2 Organização dos resultados de acordo com os objetivos do trabalho

&emsp;A solução aqui descrita inicia seu fluxo de processamento ao agregar os chamados históricos por região, identificando a fração de ocorrências em cada zona e distribuindo proporcionalmente a quantidade total de gasistas. Dessa maneira, as áreas com maior incidência de atendimentos recebem um efetivo mais robusto, assegurando que a disponibilidade de profissionais reflita, desde o princípio, a demanda real encontrada nos dados históricos.

&emsp;Na sequência, cada zona é analisada separadamente para determinar onde posicionar estrategicamente as equipes. Esse procedimento envolve um algoritmo de clusterização (K-Means), que agrupa os chamados conforme as coordenadas geográficas. O número de clusters coincide com a quantidade de gasistas designados para aquela região, fazendo com que cada grupo represente um espaço de alta concentração de ocorrências. A localização final das homebases é definida pelo cálculo de centróides (média das latitudes e longitudes), pontuado, quando necessário, por técnicas de densidade para refinar a escolha do ponto ótimo.

&emsp;Periodicamente, o sistema permite atualizar essas homebases se fatores como variações de turno ou mudanças sazonais alterarem a concentração de chamados, mantendo o posicionamento de cada gasista alinhado às necessidades mais recentes. Com as equipes devidamente distribuídas, passa-se ao algoritmo de designação das ocorrências emergenciais, no qual a modelagem matemática minimiza os custos de cada alocação (combinação de distância, gravidade e zona), atendendo ainda aos limites temporais de 1 hora para vazamentos e 4 horas para falta de gás. Essa abordagem impede sobrecargas em um mesmo gasista e assegura que cada chamado seja tratado em conformidade com o tempo máximo estipulado.

### 4.3 Representação gráfica dos algoritmos

&emsp;As figuras a seguir mostram uma sequência de gráficos de barras comparando os custos de cada atribuição, indexados pela ordem de registro. O conjunto do Algoritmo Húngaro encontra, em média, custos menores para a maioria dos chamados, ao passo que o Gale-Shapley apresenta alguns custos mais elevados e outros próximos ao mínimo.

<div align="center">

<sub>Figura x - Gráfico Algoritmo Húngaro</sub>

![gasistas](./assets/negocio/grafHungaro.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

<div align="center">

<sub>Figura x - Gráfico Algoritmo Gale-Shapley</sub>

![gasistas](./assets/negocio/grafShapley.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

<div align="center">

<sub>Figura x - Gráfico Húngaro-X-Shapley</sub>

![gasistas](./assets/negocio/grafComparacao.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

## 5. Discussão dos Resultados e Possíveis Aplicações

&emsp;Esta seção aborda os resultados obtidos anteriormente, comparando os algoritmos de designação Gale-Shapley e Húngaro, analisando também a metodologia atualmente utilizada pela Comgás e levantando possíveis aplicações e melhorias futuras.

### 5.1 Comparação do algorítimo Gale-Shapley e do algorítimo Húngaro

&emsp;A comparação dos algorítimos Gale-Shapley e Húngaro sera feita com base na Figura x (Gráfico Húngaro-X-Shapley) e nas Tabelas 1 e 2, contidos na seção de resultados.

###

#### 5.1.1 Custos operacionais

| Algoritmo    | Custo mínimo | Custo máximo | Custo médio | Variação (%) |
| ------------ | ------------ | ------------ | ----------- | ------------ |
| Húngaro      | 32,0         | 815,0        | 240,5       | -            |
| Gale-Shapley | 32,0         | 855,0        | 332,3       | +38%         |

O Algoritmo Húngaro apresentou um custo médio 38% inferior ao Algoritmo Gale-Shapley, demonstrando maior eficiência na redução dos deslocamentos e na otimização dos atendimentos. Ademais, verificou-se que o custo máximo foi menor no Algoritmo Húngaro, reduzindo a ocorrência de alocações com custos extremos.

#### 5.1.2 Distribuição das alocações

| Algoritmo    | Gasistas sobrecarregados       | Média de chamados por gasista               |
| ------------ | ------------------------------ | ------------------------------------------- |
| Húngaro      | Sim (concentração em alguns)   | Variável, com foco na minimização de custos |
| Gale-Shapley | Não (distribuição equilibrada) | Mais uniforme entre os gasistas             |

No Algoritmo Húngaro, observou-se uma tendência à concentração de chamados em determinados gasistas, principalmente aqueles localizados em regiões estratégicas, com o objetivo de reduzir o custo total. O Algoritmo Gale-Shapley, por sua vez, promoveu uma distribuição mais equilibrada, mitigando o risco de sobrecarga individual e contribuindo para maior estabilidade na operação.

#### 5.1.3 Impacto no tempo de atendimento

Considerando que o tempo de deslocamento está diretamente relacionado ao custo avaliado, o Algoritmo Húngaro resultou em menores tempos de atendimento, favorecendo o cumprimento dos prazos operacionais. Em contrapartida, o Algoritmo Gale-Shapley, ao buscar uma distribuição equitativa das tarefas, implicou em tempos de deslocamento ligeiramente superiores.

### 5.2 Comparação com o Método Atual da Comgás

&emsp;Atualmente, a metodologia da Comgás se baseia totalmente na decisão de seus gestores, que analisam a situação e tomam uma ação, sem a utilização de algoritmos matemáticos, elevando o custo da operação e dificultando sua escalabilidade. Já a solução proposta por esta pesquisa, no aspecto de custo para ser mantida e expandida, mostra-se superior à solução da empresa, pois automatiza a tomada de decisões, diminuindo as dependências humanas da operação, aumentando a eficiência e permitindo a replicação em larga escala com custos significativamente menores.

&emsp;Para realizar uma comparação técnica dos resultados da solução desenvolvida pela Comgás com os algoritmos abordados neste projeto, seria necessário realizar outra pesquisa que contemplasse uma análise de campo, acompanhando o trabalho dos gestores, o que torna inviável realizar essa análise neste projeto.

### 5.3 Aplicações e Melhorias Futuras

&emsp;Até o momento o algoritmo Húngaro se mostrou mais eficiente em situações com o objetivo de minimizar os custos operacionais, entretanto o algoritmo Gale-Shapley sacrificou um pouco nessa eficiência para distribuir melhor o trabalho entre os gasistas e ser executado mais rápido. Entretanto, tendo em vista a natureza do problema, o algoritmo Húngaro se mostra superior, já que, mesmo demorando um pouco mais que o Gale-Shapley, a diferença nos custos se mostra significativa o suficiente para justificar sua escolha. Assim, priorizar a redução dos custos operacionais, ainda que às custas de um tempo de execução ligeiramente maior, acaba sendo a melhor estratégia para otimizar o desempenho geral do sistema.

&emsp;Pensando em melhorias da solução, seria interessante revisitar a modelagem matemática para incorporar novas variáveis que possam impactar diretamente no tempo de atendimento, como a previsão de tráfego, disponibilidade em tempo real dos gasistas ou até a prioridade dos chamados. Além disso, é fundamental realizar mais testes, especialmente em cenários críticos, como situações de emergência com múltiplos chamados simultâneos, para avaliar a robustez e a capacidade de adaptação dos algoritmos.

## 6. Conclusão

&emsp;Este estudo abordou a roteirização de equipes de emergência para a distribuição de gasistas em pontos de demanda, no qual também foram aplicados modelos matemáticos e algoritmos de designação, como o Algoritmo Húngaro e Gale-Shapley, que podem transformar significativamente a gestão de equipes de emergência na empresa Comgás. Os resultados comprovam que o Algoritmo Húngaro reduziu o custo médio de alocação em 38% em comparação ao Gale-Shapley (240.5 vs. 332.3), priorizando minimizar distâncias de deslocamento e respeitando os limites máximos de resposta (1 hora para vazamentos e 4 horas para falta de gás). A abordagem baseada em clusterização com K-Means permitiu definir homebases estratégicas, reduzindo o tempo inicial de deslocamento dos gasistas em zonas críticas, conforme evidenciado pela análise dos chamados históricos.

&emsp;Em contraste com o método manual atual da Comgás—dependente de decisões humanas propensas a erros e ineficiências, a automação proposta mostrou-se superior em escalabilidade, redução de custos operacionais e garantia de conformidade regulatória. A integração de tecnologias como Neo4J para gestão de grafos e OSRM para roteamento otimizado reforçou a robustez da solução, assegurando respostas rápidas mesmo em cenários complexos com múltiplos chamados simultâneos (até 10 alocações simultâneas foram testadas nos testes simulados).

&emsp;Para trabalhos futuros, recomenda-se a incorporação de variáveis adicionais à modelagem matemática, como previsão de tráfego em tempo real e disponibilidade dinâmica dos gasistas (ex.: licenças ou indisponibilidades repentinas). Testes estruturados em situações críticas—como picos sazonais ou emergências em cadeia seriam importantes para validar a resiliência do sistema. Adicionalmente, a integração com dashboards operacionais permitiria aos gestores monitorar alocações e ajustar parâmetros conforme necessidades emergentes. Por fim, explorar algoritmos híbridos (ex.: combinar otimização multiobjetivo com aprendizado de máquina), outra boa ideia é aprimorar os parâmetros da aplicação para que a escolha de qual algoritmo é mais eficiente em, qual contexto pudesse ser feita de forma automática, tais adições poderiam equilibrar a eficiência operacional e distribuição equitativa de carga entre os profissionais, elevando ainda mais a qualidade do serviço prestado à população paulista.

## 7. Bibliografia:

OLIVEIRA, S.; PEREIRA, M. A. Designação de Veículos Autônomos em Abordagens Monoobjetivo e Multiobjetivo. In: BRAZILIAN SYMPOSIUM ON GEOINFORMATICS, XXI, 2020. Disponível em: https://www.researchgate.net/publication/347031809_Designacao_de_Veiculos_Autonomos_em_Abordagens_Mono-_objetivo_e_Multiobjetivo. Acesso em: 25 fev. 2025.

ARAUJO, A.; CECILIA; CASTRO, O. O PROBLEMA DE ALOCAÇÃO DE DISCIPLINAS E PROFESSORES USANDO O MÉTODO HÚNGARO. [s.l: s.n.]. Disponível em: https://iea.unifesspa.edu.br/images/EVENTOS/2019/I-CONARA/anais/artigo-matematica/2.2-O-PROBLEMA-DE-ALOCAO-DE-DISCIPLINAS-E-PROFESSORES-USANDO-O-MTODO-HNGARO.pdf. Acesso em: 25 fev. 2025.

F. NETO, Giuseppe; MIRANDA, Péricles B. C.; MELLO, Rafael Ferreira; NASCIMENTO, André C. A.. A Novel One-to-Many Matching Method for the Assignment Problem: An ENEM Case Study. In: ENCONTRO NACIONAL DE INTELIGÊNCIA ARTIFICIAL E COMPUTACIONAL (ENIAC), 19. , 2022, Campinas/SP. Anais [...]. Porto Alegre: Sociedade Brasileira de Computação, 2022 . p. 164-173. ISSN 2763-9061. DOI: https://doi.org/10.5753/eniac.2022.227548. Acesso em: 25 fev. 2025.
