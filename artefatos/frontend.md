# Front-End

&emsp;Nesse arquivo apresentamos a nossa implementação do Front-End da solução, descrevendo cada tela

## Introdução

&emsp;Nessa seção, apresentaremos a implementação do Front-End da nossa solução. Aqui serão descritas as implementações realizadas, tecnologias empregadas no desenvolvimento e as funcionalidades construídas em conformidade com as Personas e User Stories que foram definidas anteriormente. 

&emsp;Para suprir as necessidades das nossas Personas e suas demandas descritas nas User Stories, foram desenvolvidas três telas na aplicação: **Gasista**, **HomeBase** e **Infos**. A tela **Gasista** oferece uma tabela contendo uma listagem de informações dos profissionais, como nome, zona de atendimento, _home base_, status (livre ou ocupado) e, caso entejam ocupados, número do chamado atual, além de permitir filtrar resultados e gerar alocações. A tela **HomeBase** apresenta um mapa com as localizações de chamados e gasistas, para que o usuário possa ter um melhor entendimento da situação atual de trabahadores e chamados. Já a tela **Infos** dispõe de gráficos que mostram o status em tempo real da operação, fazendo com que o usuário tenha mais dados do momento presente e, com isso, possa tomar decisões mais velozes e eficientes. 

---

## 1. Estrutura do Front-end Implementado

A estrutura do front-end contempla três telas principais:

### 1.1 Página Gasista

<div align="center">

<sub>Figura x - Página Gasistas</sub>

![gasistas](./assets/ux/front/gasistas.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

### Objetivos e Funcionalidades
- Nessa tela, o gestor é capaz de visualizar informações de cada um de seus gasistas, ativos ou inativos. Os dados são: nome, zona de atuação, endereço da homebase, status (ocupado ou livre) e chamado atribuído.
- Além disso também pode gerar novas alocações de homebases rapidamente por meio de um botão.
- A solução também prioriza a otimização da busca por gasistas ou chamados específicos através de filtros e uma barra de pesquisa.

### Elementos Visuais
- **Tabela Central**:  
  - **Colunas**:  
    1. **Nome do Gasista**  
    2. **Zona** (informando a região de atendimento)  
    3. **Homebase** (endereço principal do gasista)  
    4. **Status** (Ocupado/Livre)  
    5. **Chamado** (caso o gasista esteja ocupado)
- **Botões de ação**:  
  - **Botão “Gerar Alocação” ou “Atribuir Chamado”**: abre um pop-up para cadastro do chamado.
  - **Filtro/Pesquisa**: localizados acima ou ao lado da tabela, permitem filtrar por zona, status ou buscar pelo nome do gasista.

### Possíveis casos de uso para a Comgás
- A página dos Gasistas proporciona uma maior agilidade no gerenciamento de alocações, permitindo que o gestor identifique rapidamente quem está livre e atribuindo novos chamados em segundos.  
- Com uma visão centralizada em uma tabela consolidada, evitamoa confusões e erros de alocação, reduzindo o tempo de decisão.  
- Ao filtrar por gasistas livres, pode-se realocar rapidamente pessoal para atender picos de demanda.

---


### 1.2 Página Home Bases

<div align="center">

<sub>Figura x - Página HomeBases</sub>

![iconografia](./assets/ux/front/homebase.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

### Objetivos e Funcionalidades
- A segunda tela é dedicada a exibir o mapa da área de atuação da Comgás com as zonas pré-determinadas.
- Além de poder gerar novas homebases, tendo como referência o histórico de chamados.
- Deixando o processo de gerenciamento de homebases mais intuitivo, a página conta com a exibição da posição das homebases e dos chamados existentes por meio de pins, tornando o posicionamento visual e intuitivo.

### Elementos Visuais
- **Mapa Interativo** (utilizando um serviço de mapas, por exemplo, Leaflet ou Google Maps):  
  - **Zoom e Deslocamento**: o usuário pode navegar pela área de São Paulo (ou região desejada) para visualizar detalhes de cada zona.  
  - **Pins de Homebase**: cada pin representa a localização de um gasista ou de uma homebase central, exibindo nome e endereço quando o usuário passa o mouse sobre o ícone.
- **Botão “Gerar Homebases”**:  
  - Ao clicar, o sistema avalia o histórico de chamados e sugere pontos ideais para criação de novas homebases.  

### Possíveis casos de uso para a Comgás
- O gestor visualiza imediatamente quais regiões têm maior concentração de chamados, definindo homebases estratégicas.  
- Ao posicionar os gasistas mais próximos de áreas críticas, o tempo de atendimento diminui.  
- Com a possibilidade de recriar homebases periodicamente, a Comgás consegue adequar-se a mudanças sazonais ou repentinas na distribuição de chamados.

---

### 1.3 Página Infos

<div align="center">

<sub>Figura x - Página Infos</sub>

![iconografia](./assets/ux/front/info.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

### Objetivos e Funcionalidades
- Fornecer visões analíticas dos indicadores operacionais em tempo real, com foco nos principais métricas de atendimento e ocupação.
- Agregar dados de chamados e status dos gasistas, apresentando-os de forma clara por meio de gráficos e contadores.

### Elementos Visuais
1. **Gráficos Principais**:
   - **Chamados por Zonas**: exibe quantos chamados ocorreram em cada zona, permitindo identificar demandas concentradas.  
   - **Número de Gasistas (Livres x Ocupados)**: barra ou pizza ilustrando quantos estão disponíveis em cada momento.  
   - **Chamados em Andamento**: separa os chamados entre “Pendentes” e “Em Atendimento”, com cores distintas (por exemplo, verde para em atendimento, vermelho para pendente). Esses chamados podem ser categorizados como “Falta de Gás”, “Vazamento” ou “Total”.  
2. **Contadores**:
   - **TAE Geral**: mostra o Tempo de Atendimento Emergencial médio para todos os chamados em aberto, facilitando o monitoramento global de eficiência.  
   - **TAE por Zona**: possibilita filtrar e verificar o desempenho de cada região, respeitando prazos como 1h para vazamento e 4h para falta de gás.

### Possíveis casos de uso para a Comgás
- Gerentes acompanham a performance em tempo reaL, detectando gargalos de atendimento rapidamente.  
- Zonas com altos índices de espera podem receber gasistas adicionais.  
- Métricas claras para tomada de decisão e justificativas de realocação de pessoal.

---

## 2. Tecnologias Usadas

&emsp;Para o desenvolvimento das páginas do nosso Front-End, a tecnologia majoritariamente utilizada foi o **Streamlit**. Trata-se de um _framework_ em Python que proporciona simplicidade e rapidez no desenvolvimento de aplicações web, destacando-se na criação de interfaces para representação e visualização de dados. Sua escolha como principal ferramenta para o desenvolvimento do nosso Front-End partiu da necessidade de oferecer uma solução rápida e altamente visual, objetivando um fácil entendimento dos dados e do nosso algoritmo pelos usuários finais. 

&emsp;Em sequência, foi utilizado, na página de **Gasista**, o _framework_ **Folium** para o desenvolvimento de um mapa contendo as localidades dos chamados e _home bases_ dos gasistas. Ele foi escolhido por também ser desenvolvido em Python, a mesma linguagem utilizada anteriormente com **Streamlit**, além de ser de fácil utilização, possuir integração eficiente com outros _frameworks_ e criar um mapa interativo, no qual o usuário pode facilmente explorar, sem estar limitado por uma definição inicial, visualizar as ruas e ver os chamados e gasistas dispostos no mapa. Com isso, o usuário pode compreender mais facilmente como estão dispostos seus recursos e suas demandas apenas ao enxergar o mapa.

&emsp;Por fim, na página de **Infos**, foi utilizado o _framework_ **Matplotlib**, que tem como função a criação de gráficos. O fato de ser também desenvolvido em Python facilita sua integração com outras ferramentas utilizadas no projeto, como o **Streamlit**. Além disso, o **Matplotlib** permite a geração de visualizações customizáveis, possibilitando que o usuário acompanhe dados da operação em tempo real, como o número de chamados em andamento, a distribuição por zonas de atendimento e a porcentagem dos status dos gasistas. Essa abordagem garante uma análise rápida e acessível das informações pelos gestores — nossas personas —, contribuindo para uma melhor tomada de decisão.

---

**Conclusão:**

