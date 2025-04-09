# 2025-1A-T11-CC05-G03
Repositório do grupo 2025-1A-T11-CC05-G03

<table>
    <tr>
        <td>
            <a href="https://www.comgas.com.br/">
                <img src="./artefatos/assets/logos/logo_comgás_colorido.png" alt="Inteli - Instituto de Tecnologia e Liderança" border="0" width="20%">
            </a>
        </td>
    </tr>
    <tr>
        <td>
            <a href="https://www.inteli.edu.br/">
                <img src="./artefatos/assets/logos/logo_inteli.png" alt="Inteli - Instituto de Tecnologia e Liderança" border="0" width="20%">
            </a>
        </td>
    </tr>
</table>

# Introdução

Este é um dos repositórios do projeto de alunos do Inteli em parceria com a Comgás no 1º semestre de 2025. Este projeto está sendo desenvolvido por alunos do Módulo 5 do curso de Ciência da Computação.


# Projeto: Roteirização de Equipes de Emergência para Distribuição de Gasistas em Pontos de Demanda

# Grupo: *100gas (Grupo 3)* 

# Integrantes:

* <a href="https://www.linkedin.com/in/igor-sguissardi/">Igor Sguissardi</a>
* <a href="https://www.linkedin.com/in/pedro-auler-a3b23021a/">Pedro Auler</a>
* <a href="https://www.linkedin.com/in/lucas-ramenzoni-jorge-083770302/">Lucas Ramenzoni</a>
* <a href="https://www.linkedin.com/in/felipe-elgenneni/">Felipe Elgenneni</a>
* <a href="https://www.linkedin.com/in/vinicius-testa-passos/">Vinicius Testa Passos</a>
* <a href="https://www.linkedin.com/in/pedro-pinheiro-rodrigues-b129b62b7/">Pedro Pinheiro Rodrigues</a>

# Descrição
&emsp;A Comgás enfrenta desafios na roteirização de suas equipes de emergência, que precisam atender chamados de vazamento ou falta de gás dentro dos prazos regulatórios para evitar penalidades. Atualmente, a alocação dos técnicos depende fortemente de decisões manuais, limitando a eficiência operacional. O grupo desenvolveu um modelo de otimização baseado na Teoria dos Grafos para distribuir as equipes de forma mais eficiente, reduzindo o tempo de deslocamento e garantindo uma melhor alocação dos recursos. A solução automatiza a roteirização, aumentando a produtividade e melhorando a experiência dos clientes.


# Configuração de desenvolvimento
Todo o código se encontra dentro da pasta /apps

### Dominio da aplicação:
**Ferramentas:**
- Java 11.0.26
- JDK 21.0.6
- IDE de código
- Um computador com acesso a internet
- Git

#### Como executar:
- Baixe o repositório:
  `git clone https://github.com/Inteli-College/2025-1A-T11-CC05-G03.git`
- Acesse a pasta /apps
- Recomendamos o uso da IDE **IntelliJ IDEA** (Community ou Ultimate), com suporte a projetos **Maven** e **Java 11+**.
- Certifique-se de que a extensão **Java Language Support** esteja habilitada.
- Com a IDE aberta, entre no terminal, e execute `py install requirements.txt`.
- No diretório `apps/comgas-modelo` e rode `mvn clean install`.
- No terminal, entre em `apps/web_api` e rode `mvn clean install`.
- Navegue até o arquivo `apps/comgas-modelo/src/main/java/inteli/Application.java` e clique em `run`.
- Navegue até o arquivo `apps/web_api/src/main/java/com/inteli/web_api/WebApiApplication.java` e clique em `run`.
- Para executar o _front-end_, no terminal Python entre no diretório `apps/frontend` e execute um `streamlit run Gasista.py`.

# Releases

* SPRINT 1 - :
    - *Entendimento da Experiência do Usuário*;
    - *Modelagem matemática e representação do problema em grafos*; 
    - *Entendimento do Negócio*;
* SPRINT 2: 29/02/2025:
    - *Artigo - versão inicial*;
    - *Classes de domínio do problema*;
    - *Repositório do Código*;
    - *Prototipo Frontend*;
    - *Entendimento do contexto do problema*;
* SPRINT 3: 14/03/2025:
    - *Front-end da Aplicação*;
    - *Artigo - versão 2*;
    - *Estrutura do Grafo e Algoritmo*;
    - *Repositório do Código*;
* SPRINT 4: 28/03/2025:
    - *Integração da Aplicação (Front-end e algoritmos)*;
    - *Análise de Complexidade e Completude - Artigo*;
    - *Apresentação de Resultados e Conclusões - Artigo*;
    - *Documentação e melhoria do repositório*;
* SPRINT 5: 11/04/2025:
    - *Análise de Corretude de Algoritmo*;
    - *Refinamneto da Aplicação e Documentação*;
    - *Correção e Aprimoramento do Artigo*;
    - *Desenvolvimento da Apresentação Final (Pitch)*;

## 📋 Licença/License

<img style="height:22px!important;margin-left:3px;vertical-align:text-bottom;" src="https://mirrors.creativecommons.org/presskit/icons/cc.svg?ref=chooser-v1"><img style="height:22px!important;margin-left:3px;vertical-align:text-bottom;" src="https://mirrors.creativecommons.org/presskit/icons/by.svg?ref=chooser-v1"><p xmlns:cc="http://creativecommons.org/ns#" xmlns:dct="http://purl.org/dc/terms/">

<a property="dct:title" rel="cc:attributionURL">Comgás</a> by <a rel="cc:attributionURL dct:creator" prope  rty="cc:attributionName">Inteli, <a href="https://www.linkedin.com/in/igor-sguissardi/">Igor Sguissardi</a>, <a href="https://www.linkedin.com/in/lucas-ramenzoni-jorge-083770302/">Lucas Ramenzoni</a>, <a href="https://www.linkedin.com/in/felipe-elgenneni/">Felipe Elgennenu</a>, <a href="https://www.linkedin.com/in/pedro-auler-a3b23021a/">Pedro Auler</a>, <a href="https://www.linkedin.com/in/vinicius-testa-passos/">Vinicius Testa</a> and <a href="https://www.linkedin.com/in/pedro-pinheiro-rodrigues-b129b62b7/">Pedro Rodrigues</a></a> is licensed under <a href="https://creativecommons.org/licenses/by/4.0/" rel="license noopener noreferrer" style="display:inline-block;">Attribution 4.0 International</a>.</p>
