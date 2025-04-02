# Documentação da Integração do Neo4j com a Aplicação

## 1. Introdução

&emsp;Esta documentação descreve a implementação e integração do Neo4j com a nossa aplicação. A aplicação foi construída utilizando Spring Boot e Spring Data Neo4j para se conectar a um banco de dados Neo4j. Foram implementados dois algoritmos para processar o grafo:

- **Gale-Shapley**: para resolver problemas de pareamento estável.  
- **Algoritmo Húngaro**: para resolver problemas de atribuição ótima.

&emsp;Foi realizada a integração com o front-end, utilizando framework Streamlit, para visualização das designações feitas pelos algoritmos de designação (Gale-Shapley e Húngaro). Também aparecem no front-end as soluções que envolvem as novas localizações das homebases, que foram desenvolvidas com outros algoritmos, como Machine Learning , grande parte do back-end e a comunicação com o Neo4j estão funcionais e demonstram o processamento dos algoritmos.

## 2. Estrutura de Pastas

&emsp;A aplicação está organizada dentro da pasta **/apps**, com foco na seguinte estrutura principal:
&emsp;apps/web_api/src/main/java/com/inteli/web_api


- **web_api**: contém todo o código referente à aplicação back-end (entidades, repositórios, serviços e controladores).  
- **application.properties** (não mostrado explicitamente aqui) encontra-se em `src/main/resources`, contendo as configurações para conexão com o Neo4j.

## 3. Arquitetura da Aplicação

### Back-end

- **Spring Boot**  
  Fornece uma aplicação Java de fácil configuração e execução.

- **Spring Data Neo4j**  
  Permite mapear as entidades Java para o modelo de grafo do Neo4j e realizar operações de CRUD e consultas customizadas.

- **Algoritmos Implementados**  
  - **Gale-Shapley**: Determina um pareamento estável entre elementos do grafo.  
  - **Algoritmo Húngaro**: Resolve problemas de atribuição de forma ótima.

### Front-end

- **Streamlit**  
  A integração com o front-end utilizando Streamlit não foi finalizada devido a problemas de conexão entre o Neo4j e o Spring Boot. Contudo, a aplicação está preparada para expor endpoints que poderão ser consumidos futuramente.

### Comunicação entre Componentes

- **Controladores (Controllers)**  
  Expondo endpoints REST que recebem as requisições e acionam a lógica de negócio.

- **Serviços (Services)**  
  Encapsulam a lógica de negócio e interagem com os repositórios para acesso aos dados do Neo4j.

- **Repositórios (Repositories)**  
  Abstraem as operações de persistência, usando o Spring Data Neo4j para consultar e modificar dados no banco de dados.

## 4. Procedimento de Execução

### Configuração do Banco de Dados

O banco de dados está deployado em nuvem e as suas credenciais ja estão corretamente escritas no projeto para que os dados sejam puxados e aplicação rode corretamente.

## Compilar o projeto
Na raiz do projeto, onde se encontra o arquivo `pom.xml`, execute:
```bash
mvn clean install
```

## Iniciar a aplicação

Você deve rodar a web api, para que as rotas sejam ativadas. Entre neste deste arquivo e rode-o:
```
apps\web_api\src\main\java\com\inteli\web_api\WebApiApplication.java
```

Caso queira acessar o resultados do algoritmo acesse as seguintes portas para ver os resultados das alocações (você pode colar essa URLs no google para ver os resultados): 
```
http://localhost:8080/allocations/hungarian-algorithm

http://localhost:8080/allocations/gale-shapley
```

OuCaso você queira rodar o projeto de forma rápida, sem puxar o arquivo pra sua máquina, acesse o Code Space do repositório do Github e rode o seguinte arquivo do projeto:

``` 
apps\web_api\src\main\java\com\inteli\web_api\WebApiApplication.java
```
## Front-end

Para acessar o front-end rodando corretamente, você tem que ter a biclioteca Stramlit baixada no seu computador. Você consegue baixar essa library pelo Google.

Para iniciar a aplicação streamlit, você deve ter rodado o passo a passo anterior, após isso rodar o front.
Escreva no terminal:
```
streamlit run Gasista.py
```



## Teste de Endpoints
Depois de iniciada a aplicação, use uma ferramenta como **Postman** ou o navegador para testar os endpoints REST. Por exemplo:
```bash
GET http://localhost:8080/zones/related?zoneId=1
```
## 5. Considerações Adicionais


### Testes Automatizados
Há testes unitários e de integração que validam o funcionamento correto dos algoritmos (**Gale-Shapley** e **Húngaro**) e a comunicação com o **Neo4j**.

### Integração com Front-end
A integração via **Streamlit** não foi concluída devido às dificuldades na conexão do **Neo4j** com o **Spring Boot**. A aplicação, porém, está pronta para expor endpoints que futuramente poderão ser consumidos por uma interface Web.

### Serviços Externos
Além do **Neo4j**, a aplicação pode se integrar a outros serviços, como **Trello**, para fins de gerenciamento de tarefas.

---

## 6. Conclusão
Esta documentação apresenta a estrutura, a arquitetura e o procedimento de execução da aplicação. Em resumo:

1. **Estrutura de Pastas**: centrada em `apps/web_api/src/main/java/com/inteli/web_api`.
2. **Configuração**: arquivo `application.properties` para conexão com o **Neo4j**.
3. **Arquitetura**: entidades, repositórios, serviços e controladores, além dos dois algoritmos implementados (**Gale-Shapley** e **Húngaro**).
4. **Execução**: compilada e executada via Maven, com `mvn clean install` e `mvn spring-boot:run`.

&emspFuturamente, pretende-se finalizar a integração com o front-end em **Streamlit** e aprimorar os algoritmos e comparações de resultados.
```
