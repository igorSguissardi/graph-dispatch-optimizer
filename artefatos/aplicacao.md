
# Documentação da solução de roteirização e alocação de gasistas

Esta documentação descreve a solução desenvolvida para otimizar o atendimento emergencial da Comgás. A solução integra técnicas de modelagem matemática e algoritmos de grafos para definir:

- A alocação proporcional de gasistas por zona com base na demanda histórica.
- A definição das _home bases_ de cada gasista utilizando algoritmos de clusterização (K-Means).
- A designação ótima de gasistas aos chamados emergenciais, resolvida por meio de dois algoritmos:
  - **Algoritmo Húngaro**: para minimizar o custo total (baseado em distância, zona e gravidade).
  - **Algoritmo Gale–Shapley**: para obter um pareamento estável entre gasistas e chamados.


---

## 1. Introdução

&emsp;O projeto visa reduzir o Tempo de Atendimento à Emergência (TAE) da Comgás, garantindo que os chamados – como vazamentos ou falta de gás – sejam atendidos dentro dos prazos regulamentares (1 hora para vazamentos e 4 horas para falta de gás). Para isso, a solução divide-se em três estágios:

1. **Pré-processamento de Dados**  
   - Alocação proporcional de gasistas por zona com base na análise dos chamados históricos.
   - Definição das _home bases_ a partir da clusterização dos pontos de atendimento (utilizando técnicas como K-Means e triangulação dos centroides).
   
A _home base_ é definida como o ponto geográfico mais estratégico para posicionar o gasista, com base na distribuição histórica dos chamados em cada zona. Para isso, utilizamos algoritmos de clusterização — em especial o **K-Means** — que agrupam os chamados e determinam o centroide ideal de cada grupo. Dessa forma, cada gasista é alocado a uma _home base_ próxima dos locais com maior incidência de atendimentos, reduzindo o tempo médio de deslocamento.


2. **Designação Ótima via Algoritmos de Grafos**  
   - Utilização do **Algoritmo Húngaro** para minimizar a função de custo que relaciona distância, zona e gravidade.
   - Alternativamente, uso do **Algoritmo Gale–Shapley** para garantir um pareamento estável entre gasistas e chamados, priorizando a distribuição equilibrada.

3. **Integração com Banco de Dados e Front-end**  
   - Conexão com o banco de dados Neo4j para armazenar e consultar informações sobre zonas e suas relações.
   - Exposição de endpoints REST para fornecer os resultados das alocações.
   - Desenvolvimento de uma interface em **Streamlit** para visualização dos dados, mapas e indicadores operacionais.

---

## 2. Estrutura de Pastas

A solução está organizada em diferentes módulos dentro da pasta principal **/apps**:

- **/apps/web_api**  
  Contém a aplicação back-end desenvolvida em Spring Boot, com a integração ao Neo4j. Nesta pasta você encontrará:
  - **src/main/java/com/inteli/web_api**: código-fonte das entidades, repositórios, serviços e controladores.
  - Arquivo **application.properties** em `src/main/resources`, contendo as configurações de conexão com o banco Neo4j.

- **/apps/grafo_alg1** e **/apps/grafo_alg2**  
  Contêm implementações dos algoritmos de designação:
  - **Algoritmo Húngaro** (grafo_alg1)
  - **Algoritmo Gale–Shapley** (grafo_alg2)

- **/apps/data-engineering**  
  Inclui scripts (em Python) para o pré-processamento dos dados, definição de novas zonas e _home bases_ a partir dos registros históricos dos chamados.

- **/apps/ux/frontend**  
  Possui os arquivos do front-end desenvolvido em Streamlit e protótipos (wireframes, guia de estilo e protótipos de média fidelidade).

---

## 3. Arquitetura da Aplicação

### Back-end

- **Spring Boot & Spring Data Neo4j**  
  A aplicação back-end foi construída com Spring Boot para facilitar a criação e a execução de uma API REST. Utilizamos o Spring Data Neo4j para mapear as entidades Java para o modelo de grafo do Neo4j e realizar consultas e operações de persistência.  
  
- **Algoritmos de Designação**  
  Dois algoritmos foram implementados para a alocação de gasistas:
- **Algoritmo Húngaro**: Calcula a atribuição ótima minimizando a função de custo definida por:
  
$$
\alpha_{ij} = \frac{d \times Z}{G}
$$ 

  onde:
  - \( d \) é a distância (calculada via OSRM) entre a _home base_ do gasista e o local do chamado;
  - \( Z \) é o coeficiente de zona (1 se o gasista está na mesma zona, 2 se é zona vizinha e 3 se não faz divisa);
  - \( G \) é o coeficiente de gravidade (1 para alta gravidade, 2 ou 3 conforme o nível).

  - **Algoritmo Gale–Shapley**: Garante um pareamento estável entre gasistas e chamados, utilizando matrizes de preferências geradas a partir dos custos calculados.

- **Integração com Neo4j**  
  O banco de dados Neo4j (deployado em nuvem) armazena informações sobre as zonas e suas relações (por exemplo, zonas vizinhas). Endpoints REST expostos (ex.: `/zones/related?zoneId=1`) permitem buscar zonas relacionadas, o que é utilizado para calcular o coeficiente de zona nos algoritmos.

### Front-end

- **Streamlit**  
  O front-end foi desenvolvido em Streamlit (Python) para criar interfaces interativas que exibam:
  - Uma tabela com os dados dos gasistas e chamados.
  - Um mapa interativo com as _home bases_ e a distribuição dos chamados por zona.
  - Indicadores e gráficos com métricas operacionais (como tempo de atendimento, distribuição de status, etc.).
  
  Os endpoints REST já expostos possibilitam a futura conexão e visualização dos resultados.

  ### Evidências de Funcionamento

  - **Página "Allocations"**
  
<div align="center">

<sub>Página Allocations</sub>

![gasistas](./assets/docsGerais/allocations.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

  - **Página "Homebases"**

<div align="center">


<sub>Página Homebases - Algoritmo em funcionamento</sub>

![gasistas](./assets/docsGerais/homebase1.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>


<div align="center">

<sub>Página Homebases - Resultado do algoritmo</sub>

![gasistas](./assets/docsGerais/homebase2.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

### Comunicação entre Componentes

- **Controladores (Controllers)**:  
  Expondo endpoints REST que recebem requisições e acionam a lógica de negócio (ex.: `/allocations/hungarian-algorithm` e `/allocations/gale-shapley`).

- **Serviços (Services)**:  
  Encapsulam a lógica dos algoritmos de designação e interagem com os repositórios para acessar os dados no Neo4j.

- **Repositórios (Repositories)**:  
  Utilizam Spring Data Neo4j para executar consultas customizadas e operações de persistência no grafo.

  

---

## 4. Procedimento de Execução

### 4.1 Configuração do Banco de Dados

O banco de dados Neo4j está configurado para conexão remota (credenciais e URL configuradas no arquivo `application.properties`). Certifique-se de que o acesso à instância em nuvem esteja liberado e que as credenciais estejam corretas.

### 4.2 Execução da Aplicação Back-end

1. **Compilação e Execução**  
   Navegue até a pasta **/apps/web_api** e execute:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```
   Isso iniciará a API REST, com a porta padrão **8080**.

2. **Endpoints Disponíveis**  
   Para testar os algoritmos e outras funcionalidades, utilize as seguintes URLs:
   - **Algoritmo Húngaro**:
     ```
     http://localhost:8080/allocations/hungarian-algorithm
     ```
   - **Algoritmo Gale–Shapley**:
     ```
     http://localhost:8080/allocations/gale-shapley
     ```
   - **Exemplo de consulta Neo4j (zonas relacionadas)**:
     ```
     http://localhost:8080/zones/related?zoneId=1
     ```

3. **Testes**  
   Utilize ferramentas como **Postman** ou seu navegador para testar os endpoints.

### 4.3 Execução do Front-end (Streamlit)

Para executar a interface web:

1. Certifique-se de ter o **Streamlit** instalado (pode ser instalado via pip: `pip install streamlit`).
2. Navegue até a pasta **/apps/ux/front**.
3. Execute o comando:
   ```bash
   streamlit run Gasista.py
   ```
   Este comando iniciará a interface que exibirá as informações dos gasistas, _home bases_ e gráficos operacionais. Lembre-se que a conexão com o back-end já deve estar ativa para que os dados sejam consumidos via endpoints.

### 4.4 Execução Rápida via CodeSpaces

Se você deseja executar o projeto sem baixá-lo localmente, pode utilizar o CodeSpace do repositório GitHub. Basta abrir o CodeSpace e executar:
```
apps/web_api/src/main/java/com/inteli/web_api/WebApiApplication.java
```
para iniciar a API, e seguir os passos acima para o front-end.

---

## 5. Considerações Adicionais

### Testes Automatizados

- Ainda não foram implementados testes automatizados, mas é recomendada a futura criação de **testes unitários e de integração** para validar o comportamento dos algoritmos (Húngaro e Gale–Shapley) e a comunicação com o banco de dados Neo4j.

### Integração com Serviços Externos

- A aplicação utiliza a API do **OSRM** para o cálculo das rotas (distâncias) entre as localizações dos gasistas e os chamados.
- Futuramente, poderão ser integrados outros serviços (ex.: Trello para gerenciamento de tarefas) conforme a necessidade.

### Futuras Melhorias

- Otimizar os algoritmos de designação e ajustar a função de custo com base em testes em cenários reais.
- Ampliar a cobertura dos testes automatizados e realizar validações com dados reais da Comgás.
- Implementar dashboards operacionais com atualizações em tempo real.

---

## 6. Conclusão

Esta documentação apresenta a arquitetura, a estrutura de pastas e o procedimento de execução da solução de otimização de atendimento emergencial para a Comgás. Em resumo, a aplicação oferece:

1. **Integração com Neo4j**: Mapeamento e consulta de zonas e suas relações.
2. **Algoritmos de Designação**:  
   - O **Algoritmo Húngaro** para minimizar o custo total das alocações.
   - O **Algoritmo Gale–Shapley** para gerar pareamentos estáveis.
3. **Back-end com Spring Boot**: Exposição de endpoints REST para a lógica de negócio.
4. **Front-end (em desenvolvimento)**: Interface em Streamlit para visualização dos dados operacionais e alocações.
5. **Pré-processamento de Dados**: Envolve a definição das zonas de atendimento e das _home bases_ dos gasistas. A _home base_ representa o ponto geográfico mais estratégico onde um gasista deve se posicionar, sendo definida a partir da clusterização dos chamados históricos por zona, utilizando algoritmos como o K-Means.
 

A aplicação está preparada para ser executada via Maven e para expor os resultados dos algoritmos através dos endpoints indicados. Futuramente, a integração com o front-end será concluída para proporcionar uma experiência completa de visualização e monitoramento.
