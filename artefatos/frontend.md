# Front-End

&emsp;Nesse arquivo apresentamos a nossa implementação do Front-End da solução, descrevendo cada tela

## Introdução

&emsp;Nessa seção, apresentaremos a implementação do Front-End da nossa solução. Aqui serão descritas as implementações realizadas, tecnologias empregadas no desenvolvimento e as funcionalidades construídas em conformidade com as Personas e User Stories que foram definidas anteriormente. 

&emsp;Para suprir as necessidades das nossas Personas e suas demandas descritas nas User Stories, foram desenvolvidas três telas na aplicação: **Gasista**, **HomeBase** e **Infos**. A tela **Gasista** oferece uma tabela contendo uma listagem de informações dos profissionais, como nome, zona de atendimento, _home base_, status (livre ou ocupado) e, caso entejam ocupados, número do chamado atual, além de permitir filtrar resultados e gerar alocações. A tela **HomeBase** apresenta um mapa com as localizações de chamados e gasistas, para que o usuário possa ter um melhor entendimento da situação atual de trabahadores e chamados. Já a tela **Infos** dispõe de gráficos que mostram o status em tempo real da operação, fazendo com que o usuário tenha mais dados do momento presente e, com isso, possa tomar decisões mais velozes e eficientes. 

---

## 1. Estrutura do Front-end Implementado

A estrutura do front-end contempla três telas principais:

### 1.1 Página Gasista

### 1.2 Página Home Bases

### 1.3 Página Infos

---

## 2. Tecnologias Usadas

&emsp;Para o desenvolvimento das páginas do nosso Front-End, a tecnologia majoritariamente utilizada foi o **Streamlit**. Trata-se de um _framework_ em Python que proporciona simplicidade e rapidez no desenvolvimento de aplicações web, destacando-se na criação de interfaces para representação e visualização de dados. Sua escolha como principal ferramenta para o desenvolvimento do nosso Front-End partiu da necessidade de oferecer uma solução rápida e altamente visual, objetivando um fácil entendimento dos dados e do nosso algoritmo pelos usuários finais. 

&emsp;Em sequência, foi utilizado, na página de **Gasista**, o _framework_ **Folium** para o desenvolvimento de um mapa contendo as localidades dos chamados e _home bases_ dos gasistas. Ele foi escolhido por também ser desenvolvido em Python, a mesma linguagem utilizada anteriormente com **Streamlit**, além de ser de fácil utilização, possuir integração eficiente com outros _frameworks_ e criar um mapa interativo, no qual o usuário pode facilmente explorar, sem estar limitado por uma definição inicial, visualizar as ruas e ver os chamados e gasistas dispostos no mapa. Com isso, o usuário pode compreender mais facilmente como estão dispostos seus recursos e suas demandas apenas ao enxergar o mapa.

&emsp;Por fim, na página de **Infos**, foi utilizado o _framework_ **Matplotlib**, que tem como função a criação de gráficos. O fato de ser também desenvolvido em Python facilita sua integração com outras ferramentas utilizadas no projeto, como o **Streamlit**. Além disso, o **Matplotlib** permite a geração de visualizações customizáveis, possibilitando que o usuário acompanhe dados da operação em tempo real, como o número de chamados em andamento, a distribuição por zonas de atendimento e a porcentagem dos status dos gasistas. Essa abordagem garante uma análise rápida e acessível das informações pelos gestores — nossas personas —, contribuindo para uma melhor tomada de decisão.

---

**Conclusão:**

