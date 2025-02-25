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
[link para o terceiro artigo de referência](https://sol.sbc.org.br/index.php/eniac/article/view/22779)

As bases bibliográficas consultadas foram: 
<br>
&emsp; - EBESCO e Google Acadêmico. Esse artigo em específico for encontrado por meio de pesquisas no **Google Acadêmico**.
<br>
<br>
Palavras chave utilizadas na pesquisa/querie:
<br>
> "Algoritmo Gale–Shapley "

### Benchmark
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
    <!-- Artigo 1 -->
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



