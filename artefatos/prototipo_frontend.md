# Frontend

## <a name="c1"></a>1. Front End

&emsp;Esta seção tem como objetivo apresentar o Front End da solução, abrangendo os seguintes pontos: o guia de estilo, o wireframe, o fluxo do usuário e um protótipo de média fidelidade.

### 3.1 Guia de estilo

<div align="center">

<sub>Figura x - Guia de estilo</sub>

![Guia de estilo](./assets/ux/...)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

(descrição do guia de estilo)

### 3.2 Wireframe

<div align="center">

<sub>Figura x - Wireframe</sub>

![Wireframe](./assets/ux/wireframe1.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

<div align="center">

<sub>Figura x - Wireframe</sub>

![Wireframe](./assets/ux/wireframe2.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

&emsp;Wireframes mostram sua utilidade ao voltar o foco inicial da equipe para os requisitos funcionais da aplicação, sem preocupação com a parte estética e uma boa disposição visual, uma simples visão preliminar das telas ou páginas de um projeto, que demonstra apenas a organização dos elementos e hierarquia das informações, sem detalhar aspectos visuais. Ter um wireframe é útil para testar ideias e apontar eventuais ajustes antes de se investir em etapas mais elaboradas de design e desenvolvimento, facilitando a validação de funcionalidades, reduzindo futuros custos e direcionando a equipe nas fases seguintes do projeto.
<br>
<br>
&emsp;Nosso wireframe inicial busca explicitar a principal maneira com que o gestor irá interagir com a solução, visualizando informações sobre os gasistas, as homebases e também a distribuição das mesmas no mapa. No caso dos gasistas, o gestor poderá saber seu nome, sua zona de atuação e a homebase para qual ele foi alocado, a visualização das homebases se limita ao seu nome de identificação e sua localização, pois assim caso o gestor preciso informar os gasistas o endereço de sua homebase designada, ele pode. Em uma terceira aba será possível interagir com um mapa de todas as zonas de atuação da Comgás, ao clicar em uma zona o mapa focará nela e o gestor poderá saber como os chamados estão sendo subdivididos em clusters e onde exatamente cada homebase se encontra dentro dos clusters.

### 3.3 Fluxo do usuário

1. **Fluxo de geração automática de home bases a partir dos chamados**:

&emsp;Neste fluxo, o gestor inicia sua análise na aba “Infos”, onde visualiza relatórios detalhados sobre os chamados por zona. A partir dessas informações, ele identifica as áreas de maior demanda e, em seguida, acessa a aba “Home Base”. Nessa tela, o gestor clica no botão “Gerar Home Bases” e insere o relatório de chamados para que o sistema processe os dados. Com base nos padrões de chamados e na distribuição das ocorrências, a aplicação sugere novas localizações estratégicas para as home bases, exibindo-as no mapa para fácil visualização. Por fim, o gestor pode conferir um relatório atualizado, validar a nova distribuição proposta e, caso necessário, ajustar detalhes antes de oficializar as novas home bases. Esse processo otimiza o posicionamento das equipes sem exigir configurações manuais extensas, garantindo uma alocação mais eficiente dos recursos.
&emsp;Valor agregado: Otimiza automaticamente as home bases, garantindo um posicionamento mais eficiente sem necessidade de ajustes manuais.

2. **Fluxo de designação automática do gasista**:

&emsp;Para agilizar o atendimento aos chamados, neste fluxo, o gestor acessa a aba “Gasista”, onde encontra uma lista de profissionais com seus respectivos status (Livre ou Ocupado) e a relação de chamados em andamento. Quando surge a necessidade de alocar um gasista, o gestor clica em “Gerar Alocação” e preenche as informações do chamado, como localidade e prioridade. A aplicação então processa os dados e sugere automaticamente o gasista ideal, levando em conta fatores como proximidade, disponibilidade e o Tempo de Atendimento de Emergência (TAE). Dessa forma, o gestor consegue reduzir atrasos, distribuir a carga de trabalho de maneira inteligente e manter o foco em outras tarefas estratégicas, enquanto o sistema cuida da alocação com eficiência.
&emsp;Valor agregado: Reduz atrasos e melhora a eficiência operacional.

3. **Fluxo de análise de Informações**:

&emsp;No terceiro fluxo, o gestor volta à aba “Infos” para ter acesso a um painel completo de métricas e relatórios operacionais. Ali, é possível verificar a quantidade de chamados por zona, o número de gasistas livres e ocupados, bem como o TAE geral e segmentado por região. Além disso, o gestor visualiza o status dos chamados em andamento, identificando aqueles que estão pendentes ou já em atendimento. Esses indicadores fornecem uma visão clara do desempenho operacional e servem como base para ajustes proativos na estratégia de alocação de recursos, contribuindo para uma melhoria contínua no atendimento e na satisfação dos clientes
&emsp;Valor agregado: O gestor tem uma visão clara da operação, permitindo ajustes proativos para melhorar a eficiência do atendimento.


### 3.4 Protótipo de média fidelidade

<div align="center">

<sub>Figura x - Protótipo de alta fidelidade</sub>

![Protótipo de média fidelidade](./assets/ux/...)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

(descrição do protótipo)
