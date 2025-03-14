<div align="center">

# Roteirização de Equipes de Emergência para Distribuição de Gasistas em Pontos de Demanda

**Vinicius T. Passos, Pedro P. Rodrigues, Pedro A. B. Martins, Felipe M. Elgenneni, Lucas R. Jorge, Igor P. S. Oliveira**

</div>

## 1. Introdução

&emsp;Esse artigo explora o modelo de distribuição e alocação de gasistas em chamados de emergência relacionados a gás encanado. O modelo tem como objetivo otimizar o processo de atendimento de chamados emergenciais por gasistas e, por conseguinte, diminuir o tempo de atendimento de emergências (TAE). Esse problema é relevante pois ele otimiza o tempo de atendimento diminuindo a possibilidade de acidentes como vazamentos ou a falta de gás.

&emsp;Dessa forma, a relevância desse problema está na busca por uma abordagem que otimize e proporcione maior agilidade na gestão dos gasistas. Uma solução eficiente pode contribuir para a redução de custos operacionais, a melhora na qualidade do serviço prestado, a diminuição de riscos associados a vazamentos de gás, outras emergências, além de proporcionar melhor escalabilidade e reduzir o TAE.

&emsp;Para minimizar esse problema, o modelo busca otimizar três diferentes partes do processo de alocação de gasistas em chamados. Primeiramente, ele define quantos gasistas devem ser alocados em cada Zona de Atendimento (de acordo com a demanda de cada zona), em sequência, são definidos os pontos onde cada gasista deve iniciar seu horário de trabalho, as _home bases_. Por fim, à medida que surgem chamados, dentre os gasistas disponíveis, o modelo define qual o melhor funcionário para cada chamado. Para isso, leva-se em conta dados como a distância, tempo, gravidade e zona de atendimento do chamado e do gasista.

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

**Referência:**  <br>
OLIVEIRA, S.; PEREIRA, M. A. Designação de veículos autônomos em abordagens monoobjetivo e multiobjetivo. In: **BRAZILIAN SYMPOSIUM ON GEOINFORMATICS**, XXI, 2020. Disponível em: <https://www.researchgate.net/publication/347031809_Designacao_de_Veiculos_Autonomos_em_Abordagens_Mono-_objetivo_e_Multiobjetivo>. Acesso em: 25 fev. 2025.  

**Palavras-chave utilizadas na pesquisa:**  
> "Algoritmo Húngaro" 

**Resumo:**
>Este trabalho propõe alternativas para otimização da designação de veículos autônomos, em termos da distância percorrida pelo veículo até o solicitante e o tempo que este cliente espera para que o veículo chegue para atender ao chamado. O estudo em questão é a continuidade de outro trabalho, o qual focava exclusivamente na minimização da distância que os veículos devem percorrer para atender o cliente. A ferramenta proposta nesse artigo apresenta melhorias tanto no tempo de execução quanto uma análise mais completa: o modelo de otimização usado agora é multiobjetivo, minimizando tanto o tempo de atendimento quanto a distância a ser percorrida. Os resultados apresentam um ganho da ordem de 90% no tempo de execução e em 15% no tempo de atendimento, em relação à versão anterior.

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
**Referência:**  <br>
ARAUJO, A.; CECILIA; CASTRO, O. O PROBLEMA DE ALOCAÇÃO DE DISCIPLINAS E PROFESSORES USANDO O MÉTODO HÚNGARO. [s.l: s.n.]. Disponível em: <https://iea.unifesspa.edu.br/images/EVENTOS/2019/I-CONARA/anais/artigo-matematica/2.2-O-PROBLEMA-DE-ALOCAO-DE-DISCIPLINAS-E-PROFESSORES-USANDO-O-MTODO-HNGARO.pdf>. Acesso em: 25 fev. 2025.

**Palavras-chave utilizadas na pesquisa:**
> "Método Húngaro", "Problema de Alocação"
>
**Resumo:**
> Este trabalho propõe uma forma de resolução para o problema de alocação de professores e disciplinas no curso
de Licenciatura em Matemática no Instituto de Engenharia do Araguaia da Unifesspa. O problema consiste em
alocar 23 disciplinas que serão ofertadas em 5 turmas no período 2020.2 para um determinado número de
docentes disponíveis no instituto. Objetivando a resolução do problema, utiliza-se um algoritmo denominado
Método Húngaro que consiste em operações realizadas sobre uma matriz-custo com correspondência única até
que seja admissível uma alocação ótima.
> 
(ARAUJO; CASTRO, 2020)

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

**Referência:**  <br>
SANTOS, H. G. et al. (2022). A Novel One-to-Many Matching Method for the Assignment Problem: An ENEM Case Study. Disponivel em: https://doi.org/10.5753/eniac.2022.227548

**Palavras-chave utilizadas na pesquisa:**

> "Algoritmo Gale–Shapley"

**Resumo:**
>&emsp;A distribuição de candidatos em locais de provas é um problema logístico relevante e afeta diversos países, inclusive o Brasil, que realizam exames de seleção por meio de avaliações presenciais. Definir uma distribuição adequada considerando critérios como distância, custo e ocupação é uma tarefa desafiadora. Este trabalho trata a tarefa em questão como um problema combinatório de casamento estável e propõe um novo algoritmo de otimização (O2MSM) para a distribuição automática de candidatos a locais de teste. O O2MSM visa encontrar uma correspondência estável entre candidatos e locais de prova, minimizando a distância entre eles e o número de locais de prova e maximizando a taxa de ocupação desses locais. Os resultados mostraram que o O2MSM superou a abordagem baseline, sendo mais eficiente, realizando a distribuição dos candidatos em segundos, e mais eficaz, reduzindo ao máximo o número de locais de prova, vagas e distância dos candidatos.

(NETO; MIRANDA; MELLO; NASCIMENTO, 2022)

#### 3.3.1 Pontos Positivos
<p align="justify"> 
&emsp;O algoritmo O2MSM demonstrou superioridade em relação às abordagens tradicionais, como alocação aleatória e K-means iterativo, ao equilibrar eficientemente a maximização da taxa de ocupação e a minimização do número de locais de prova. Esta capacidade de otimização multiobjetivo pode ser valiosa para o projeto da Comgás, potencialmente melhorando a alocação de recursos e reduzindo custos operacionais.

&emsp;A abordagem iterativa do algoritmo, que progressivamente desabilita locais com baixa taxa de ocupação, resultou em uma significativa melhoria na eficiência da alocação. Na quarta iteração, por exemplo, o número de locais de prova foi reduzido de 100 para 89, atingindo uma taxa de ocupação média de 98,86%. Esta característica adaptativa poderia ser útil para a Comgás na otimização dinâmica da distribuição de equipes de emergência.

&emsp;O método proposto demonstrou capacidade de lidar com um grande volume de dados (88 mil candidatos e 100 locais), sugerindo sua potencial aplicabilidade em cenários de larga escala, como o da Comgás, que lida com múltiplas equipes e chamados em uma extensa área geográfica.
</p>

#### 3.3.2 Pontos Negativos

<p align="justify"> 
&emsp;O algoritmo foi desenvolvido para um cenário estático de alocação acadêmica, diferindo significativamente do ambiente dinâmico e em tempo real enfrentado pela Comgás na distribuição de equipes de emergência. A adaptação para um contexto de alocação em tempo real pode exigir modificações substanciais no algoritmo.

&emsp;O artigo não aborda restrições temporais específicas, como os limites de 1 hora para vazamentos e 4 horas para falta de gás, que são cruciais no contexto da Comgás. A incorporação dessas restrições no algoritmo pode aumentar significativamente sua complexidade.

&emsp;O foco do estudo está na otimização da ocupação e redução de locais, sem considerar fatores como tempo de deslocamento ou urgência dos atendimentos, que são essenciais para o problema da Comgás. A adaptação do algoritmo para incluir estas variáveis pode requerer um esforço considerável de desenvolvimento e teste.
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


## 4. Bibliografia:
OLIVEIRA, S.; PEREIRA, M. A. Designação de Veículos Autônomos em Abordagens Monoobjetivo e Multiobjetivo. In: BRAZILIAN SYMPOSIUM ON GEOINFORMATICS, XXI, 2020. Disponível em: https://www.researchgate.net/publication/347031809_Designacao_de_Veiculos_Autonomos_em_Abordagens_Mono-_objetivo_e_Multiobjetivo. Acesso em: 25 fev. 2025.

ARAUJO, A.; CECILIA; CASTRO, O. O PROBLEMA DE ALOCAÇÃO DE DISCIPLINAS E PROFESSORES USANDO O MÉTODO HÚNGARO. [s.l: s.n.]. Disponível em: https://iea.unifesspa.edu.br/images/EVENTOS/2019/I-CONARA/anais/artigo-matematica/2.2-O-PROBLEMA-DE-ALOCAO-DE-DISCIPLINAS-E-PROFESSORES-USANDO-O-MTODO-HNGARO.pdf. Acesso em: 25 fev. 2025.

F. NETO, Giuseppe; MIRANDA, Péricles B. C.; MELLO, Rafael Ferreira; NASCIMENTO, André C. A.. A Novel One-to-Many Matching Method for the Assignment Problem: An ENEM Case Study. In: ENCONTRO NACIONAL DE INTELIGÊNCIA ARTIFICIAL E COMPUTACIONAL (ENIAC), 19. , 2022, Campinas/SP. Anais [...]. Porto Alegre: Sociedade Brasileira de Computação, 2022 . p. 164-173. ISSN 2763-9061. DOI: https://doi.org/10.5753/eniac.2022.227548. Acesso em: 25 fev. 2025.