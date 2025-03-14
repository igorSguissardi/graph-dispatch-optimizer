# Front-End

&emsp;Nessa seção, apresentaremos a implementação do Front-End da nossa solução. Aqui serão descritas as implementações realizadas, tecnologias empregadas no desenvolvimento e as funcionalidades construídas em conformidade com as Personas e User Stories que foram definidas anteriormente. 

&emsp;Para suprir as necessidades das nossas Personas e suas demandas descritas nas User Stories, foram desenvolvidas três telas na aplicação: **Gasista**, **HomeBase** e **Infos**. A tela **Gasista** oferece uma tabela contendo uma listagem de informações dos profissionais, como nome, zona de atendimento, _home base_, status (livre ou ocupado) e, caso entejam ocupados, número do chamado atual, além de permitir filtrar resultados e gerar alocações. A tela **HomeBase** apresenta um mapa com as localizações de chamados e gasistas, para que o usuário possa ter um melhor entendimento da situação atual de trabahadores e chamados. Já a tela **Infos** dispõe de gráficos que mostram o status em tempo real da operação, fazendo com que o usuário tenha mais dados do momento presente e, com isso, possa tomar decisões mais velozes e eficientes. 

---

## 1. Estrutura do Front-end Implementado

&emsp;A estrutura do front-end contempla três telas principais, elas foram desenvolvidas com base nas User Stories do gestor, visando atender suas demandas específicas. 

**User Stories do Gestor:**

- 1. **Como gestor**, quero ter acesso a dados sobre qual gasista vai ser enviado para qual local de ocorrência, para que eu consiga tomar decisões mais certeiras de como vou definir as 'home bases' estrategicamente.
- 2. **Como gestor**, quero que o gasista que está melhor posicionado seja designado à chamada, para que o deslocamento até o local de atendimento não ultrapasse o Tempo de Atendimento de Emergência (TAE).
- 3. **Como gestor**, quero que as alocações dos gasistas sejam feitas automaticamente, para que essa tarefa fique menos propensa a erros humanos e eu consiga direcionar meus esforços para outras atividades.

### 1.1 Página Gasista

<div align="center">

<sub>Figura 1 - Página Gasistas</sub>

![gasistas](./assets/ux/front/gasista.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

### Objetivos e Funcionalidades
- Nessa tela, o gestor é capaz de visualizar informações de cada um de seus gasistas, ativos ou inativos. Os dados são: nome, zona de atuação, endereço da homebase, status (ocupado ou livre) e chamado atribuído. Isso está diretamente relacionado com a **User Story 1**.
- Além disso, o gestor também pode gerar novas alocações de homebases rapidamente por meio de um botão, atendendo à necessidade de automatização descrita na **User Story 3**.
- A solução também prioriza a otimização da busca por gasistas ou chamados específicos através de filtros e uma barra de pesquisa.

### Elementos Visuais
- **Tabela Central**:  
  - **Colunas**:  
    1. **Nome do Gasista**  
    2. **Zona** (informando a região de atendimento)  
    3. **Homebase** (endereço inicial do gasista)  
    4. **Status** (Ocupado/Livre)  
    5. **Chamado** (caso o gasista esteja ocupado, apresenta o ID do chamado)
- **Botões de ação**:
  - **Botão “Gerar Alocação“**: gera uma nova alocação automática de gasistas às homebases (**User Story 3**).
  - **Filtro/Pesquisa**: localizados acima ou ao lado da tabela, permitem filtrar por zona, status ou buscar pelo nome do gasista.

### Possíveis casos de uso para a Comgás
- A página dos Gasistas proporciona uma maior agilidade no gerenciamento de alocações, permitindo que o gestor identifique rapidamente quem está livre e atribuindo novos chamados em segundos, alinhando-se às **User Stories 1 e 2**.  
- Com uma visão centralizada em uma tabela consolidada, evitamos confusões e erros de alocação, reduzindo o tempo de decisão.  
- Ao filtrar por gasistas livres, pode-se realocar rapidamente pessoal para atender picos de demanda.

---

### 1.2 Página Home Bases

<div align="center">

<sub>Figura 2 - Página HomeBases</sub>

![iconografia](./assets/ux/front/homebase.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

### Objetivos e Funcionalidades
- A segunda tela é dedicada a exibir o mapa da área de atuação da Comgás com as zonas pré-determinadas, possibilitando ao gestor visualizar claramente a relação entre localização de gasistas e locais de chamados, essencial para a definição estratégica das homebases (**User Story 1**).
- O gestor pode gerar novas homebases automaticamente, tendo como referência o histórico de chamados (**User Story 3**).
- Deixando o processo de gerenciamento de homebases mais intuitivo, a página conta com a exibição da posição das homebases e dos chamados existentes por meio de pins, tornando o posicionamento visual e intuitivo.

### Elementos Visuais
- **Mapa Interativo** (utilizando um serviço de mapas, por exemplo, Leaflet ou Google Maps):  
  - **Zoom e Deslocamento**: o usuário pode navegar pela área de São Paulo (ou região desejada) para visualizar detalhes de cada zona.  
  - **Pins de Homebase**: cada pin representa a localização de um gasista ou de uma homebase central, exibindo nome e endereço quando o usuário passa o mouse sobre o ícone.
- **Botão “Gerar Homebases”**:  
  - Ao clicar, o sistema avalia automaticamente o histórico de chamados e sugere pontos ideais para criação de novas homebases, alinhando-se diretamente à **User Story 3**.

### Possíveis casos de uso para a Comgás
- O gestor visualiza imediatamente quais regiões têm maior concentração de chamados, definindo homebases estratégicas (**User Story 1**).  
- Ao posicionar os gasistas mais próximos de áreas críticas, o tempo de atendimento diminui (**User Story 2**).  
- Com a possibilidade de recriar homebases periodicamente, a Comgás consegue adequar-se a mudanças sazonais ou repentinas na distribuição de chamados (**User Story 3**).

---

### 1.3 Página Infos

<div align="center">

<sub>Figura 3 - Página Infos</sub>

![iconografia](./assets/ux/front/info.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

### Objetivos e Funcionalidades
- Fornecer visões analíticas dos indicadores operacionais em tempo real, com foco nas principais métricas de atendimento e ocupação, contribuindo diretamente para que o gestor possa tomar decisões assertivas sobre alocação e definição estratégica de recursos (**User Stories 1 e 2**).
- Agregar dados de chamados e status dos gasistas, apresentando-os de forma clara por meio de gráficos e contadores, permitindo visualizar rapidamente quais gasistas estão melhor posicionados e verificar a eficácia das alocações automáticas (**User Stories 2 e 3**).

### Elementos Visuais
1. **Gráficos Principais**:
   - **Chamados por Zonas**: exibe quantos chamados ocorreram em cada zona, permitindo identificar demandas concentradas (**User Story 1**).  
   - **Número de Gasistas (Livres x Ocupados)**: barra ou pizza ilustrando quantos estão disponíveis em cada momento, ajudando na rápida decisão de alocação (**User Story 2**).  
   - **Chamados em Andamento**: separa os chamados entre “Pendentes” e “Em Atendimento”, com cores distintas. Esses chamados podem ser categorizados como “Falta de Gás”, “Vazamento” ou “Total”.  
2. **Contadores**:
   - **TAE Geral**: mostra o Tempo de Atendimento Emergencial médio para todos os chamados em aberto, facilitando o monitoramento global da eficiência (**User Story 2**).  
   - **TAE por Zona**: possibilita filtrar e verificar o desempenho de cada região, respeitando prazos como 1h para vazamento e 4h para falta de gás (**User Story 2**).

### Possíveis casos de uso para a Comgás
- Gerentes acompanham a performance em tempo real, detectando gargalos de atendimento rapidamente (**User Story 2**).  
- Zonas com altos índices de espera podem receber gasistas adicionais rapidamente.  
- Métricas claras para tomada de decisão e justificativas de realocação automática de pessoal (**User Story 3**).
---

## 2. Tecnologias Usadas

&emsp;Para o desenvolvimento das páginas do nosso Front-End, a tecnologia majoritariamente utilizada foi o **Streamlit**. Trata-se de um _framework_ em Python que proporciona simplicidade e rapidez no desenvolvimento de aplicações web, destacando-se na criação de interfaces para representação e visualização de dados. Sua escolha como principal ferramenta para o desenvolvimento do nosso Front-End partiu da necessidade de oferecer uma solução rápida e altamente visual, objetivando um fácil entendimento dos dados e do nosso algoritmo pelos usuários finais. 

&emsp;Em sequência, foi utilizado, na página de **Gasista**, o _framework_ **Folium** para o desenvolvimento de um mapa contendo as localidades dos chamados e _home bases_ dos gasistas. Ele foi escolhido por também ser desenvolvido em Python, a mesma linguagem utilizada anteriormente com **Streamlit**, além de ser de fácil utilização, possuir integração eficiente com outros _frameworks_ e criar um mapa interativo, no qual o usuário pode facilmente explorar, sem estar limitado por uma definição inicial, visualizar as ruas e ver os chamados e gasistas dispostos no mapa. Com isso, o usuário pode compreender mais facilmente como estão dispostos seus recursos e suas demandas apenas ao enxergar o mapa.

&emsp;Por fim, na página de **Infos**, foi utilizado o _framework_ **Matplotlib**, que tem como função a criação de gráficos. O fato de ser também desenvolvido em Python facilita sua integração com outras ferramentas utilizadas no projeto, como o **Streamlit**. Além disso, o **Matplotlib** permite a geração de visualizações customizáveis, possibilitando que o usuário acompanhe dados da operação em tempo real, como o número de chamados em andamento, a distribuição por zonas de atendimento e a porcentagem dos status dos gasistas. Essa abordagem garante uma análise rápida e acessível das informações pelos gestores — nossas personas —, contribuindo para uma melhor tomada de decisão.