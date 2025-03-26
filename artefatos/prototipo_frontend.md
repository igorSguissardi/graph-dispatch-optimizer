# Frontend

## <a name="c1"></a>1. Front End

&emsp;Nesta seção, apresentamos o Front End da solução, detalhando os principais aspectos visuais e interativos do sistema. Abordamos o guia de estilo, que define cores, tipografia e componentes gráficos para garantir uma identidade visual consistente. Também discutimos o wireframe, representando a estrutura básica das telas, e o fluxo do usuário, que descreve a jornada dentro da aplicação. Por fim, apresentamos um protótipo de média fidelidade, que simula a experiência do usuário e serve como base para refinamentos antes do desenvolvimento final.

### 1.1 Guia de estilo

&emsp;O guia de estilo tem como função garantir uma coerencia visual da solução por toda interface atravez de regras e padrões. Essa padronização é importante, pois melhora a usabilidade, facilita a navegação do usuário e transmite uma identidade visual consistente.

<div align="center">

<sub>Figura x - Guia de estilo - Paleta de cores</sub>

![paleta de cores](./assets/ux/front/prototipo/Cores.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

&emsp;A escolha da paleta de cores foi cuidadosamente pensada para refletir a identidade visual do nosso parceiro, garantindo coerência e reforçando sua imagem no ambiente digital. As cores selecionadas foram combinadas de forma estratégica para criar uma harmonia visual agradável, facilitando a navegação e proporcionando uma experiência intuitiva para os usuários.

&emsp;Além da estética, a paleta também foi definida com base em critérios de legibilidade e acessibilidade, assegurando um contraste adequado e tornando as informações mais claras e compreensíveis. Dessa forma, as cores não apenas representam a marca, mas também contribuem para a funcionalidade e a usabilidade do sistema.

(descrição da paleta de cores)

<div align="center">

<sub>Figura x - Guia de estilo - Tipografia</sub>

![tipografia](./assets/ux/front/prototipo/tipografia.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

&emsp;A escolha da tipografia foi feita para alinhar-se à identidade visual do nosso parceiro, garantindo uma comunicação clara, moderna e profissional. Optamos por uma fonte que equilibra legibilidade e sofisticação, proporcionando uma experiência fluida e intuitiva para os usuários.

&emsp;Além da estética, a tipografia foi selecionada considerando acessibilidade e conforto visual, com tamanhos e pesos bem distribuídos para diferenciar informações essenciais e auxiliar na hierarquia do conteúdo. Dessa forma, ela não apenas reforça a identidade da marca, mas também melhora a usabilidade e a leitura em diferentes dispositivos.

<div align="center">

<sub>Figura x - Guia de estilo - iconografia</sub>

![iconografia](./assets/ux/front/prototipo/ícones.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

&emsp;A iconografia foi desenvolvida para garantir uma comunicação intuitiva e acessível. Os ícones escolhidos seguem um estilo coeso, moderno e minimalista, facilitando a identificação rápida das informações e ações dentro do sistema. Cada ícone foi pensado para transmitir seu significado de forma clara e objetiva, reduzindo a necessidade de texto e tornando a navegação mais eficiente.

### 1.2 Wireframe

&emsp;O wireframe é uma representação visual simplificada que define a estrutura básica de uma interface, funcionando como um esboço do layout e da organização dos elementos. Essa ferramenta permite o planejamento e validação da disposição dos conteúdos e a hierarquia das informações de forma clara e eficiente. Ao identificar potenciais problemas de usabilidade e alinhando as expectativas da equipe, o wireframe economiza tempo e recursos ao evitar retrabalhos futuros, garantindo que a solução final atenda tanto às necessidades dos usuários quanto aos objetivos do negócio.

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

&emsp;Nosso wireframe inicial busca explicitar a principal maneira com que o gestor irá interagir com a solução, visualizando informações sobre os gasistas, as homebases e também a distribuição das mesmas no mapa. No caso dos gasistas, o gestor poderá saber seu nome, sua zona de atuação e a homebase para qual ele foi alocado, a visualização das homebases se limita ao seu nome de identificação e sua localização, pois assim caso o gestor preciso informar os gasistas o endereço de sua homebase designada, ele pode. Em uma terceira aba será possível interagir com um mapa de todas as zonas de atuação da Comgás, ao clicar em uma zona o mapa focará nela e o gestor poderá saber como os chamados estão sendo subdivididos em clusters e onde exatamente cada homebase se encontra dentro dos clusters.

### 1.3 Fluxo do usuário

1. **Fluxo de geração automática de home bases a partir dos chamados**:

&emsp;Neste fluxo, o gestor inicia sua análise na aba “Infos”, onde visualiza relatórios detalhados sobre os chamados por zona. A partir dessas informações, ele identifica as áreas de maior demanda e, em seguida, acessa a aba “Home Base”. Nessa tela, o gestor clica no botão “Gerar Home Bases” e insere o relatório de chamados para que o sistema processe os dados. Com base nos padrões de chamados e na distribuição das ocorrências, a aplicação sugere novas localizações estratégicas para as home bases, exibindo-as no mapa para fácil visualização. Por fim, o gestor pode conferir um relatório atualizado, validar a nova distribuição proposta e, caso necessário, ajustar detalhes antes de oficializar as novas home bases. Esse processo otimiza o posicionamento das equipes sem exigir configurações manuais extensas, garantindo uma alocação mais eficiente dos recursos.
&emsp;Valor agregado: Otimiza automaticamente as home bases, garantindo um posicionamento mais eficiente sem necessidade de ajustes manuais.

2. **Fluxo de designação automática do gasista**:

&emsp;Para agilizar o atendimento aos chamados, neste fluxo, o gestor acessa a aba “Gasista”, onde encontra uma lista de profissionais com seus respectivos status (Livre ou Ocupado) e a relação de chamados em andamento. Quando surge a necessidade de alocar um gasista, o gestor clica em “Gerar Alocação” e preenche as informações do chamado, como localidade e prioridade. A aplicação então processa os dados e sugere automaticamente o gasista ideal, levando em conta fatores como proximidade, disponibilidade e o Tempo de Atendimento de Emergência (TAE). Dessa forma, o gestor consegue reduzir atrasos, distribuir a carga de trabalho de maneira inteligente e manter o foco em outras tarefas estratégicas, enquanto o sistema cuida da alocação com eficiência.
&emsp;Valor agregado: Reduz atrasos e melhora a eficiência operacional.

3. **Fluxo de análise de Informações**:

&emsp;No terceiro fluxo, o gestor volta à aba “Infos” para ter acesso a um painel completo de métricas e relatórios operacionais. Ali, é possível verificar a quantidade de chamados por zona, o número de gasistas livres e ocupados, bem como o TAE geral e segmentado por região. Além disso, o gestor visualiza o status dos chamados em andamento, identificando aqueles que estão pendentes ou já em atendimento. Esses indicadores fornecem uma visão clara do desempenho operacional e servem como base para ajustes proativos na estratégia de alocação de recursos, contribuindo para uma melhoria contínua no atendimento e na satisfação dos clientes
&emsp;Valor agregado: O gestor tem uma visão clara da operação, permitindo ajustes proativos para melhorar a eficiência do atendimento.


### 1.4 Protótipo de média fidelidade

&emsp;Esse prototipo é uma representação funcional da solução, focando na estrutura das telas, fluxos de navegações e interações basicas. Ele foi desenvolvido utilizando o Figma, permitindo a validação do design e da experiência do usuário antes da implementação final.


<div align="center">

<sub>Figura x - Tela de gasistas</sub>

![gasista](./assets/ux/front/prototipo/gasistas.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

&emsp;Na tela dos gasistas, há um elemento principal central. A tabela exibida possui cinco colunas: Nome do gasista, Zona de atuação, Endereço da homebase, Status (ocupado ou livre) e Chamado atribuído (caso esteja ocupado).

&emsp;É possível atribuir um novo chamado por meio de um botão, que abre um pop-up para preenchimento das informações do chamado. Além disso, a tabela conta com funcionalidades de pesquisa e filtros para facilitar a localização de elementos específicos.

<div align="center">

<sub>Figura x - Tela de homebase</sub>

![Homebase](./assets/ux/front/prototipo/home%20base.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

&emsp;Na tela Homebase, é possível visualizar um mapa da área de atuação da Comgás, dividido em zonas predeterminadas. Com base no histórico de chamados, é possível criar homebases por meio de um botão dedicado. O mapa é interativo, permitindo zoom e deslocamento, além de exibir pins em locais específicos que representam as homebases de cada gasista. Ao passar o mouse sobre um pin, são exibidos mais detalhes, como o nome do gasista e o endereço.

<div align="center">

<sub>Figura x - Infos</sub>

![Infos](./assets/ux/front/prototipo/Infos.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

&emsp;Na tela de informações (**Infos**), são exibidos **três gráficos** e **dois contadores**, oferecendo uma visão detalhada dos dados operacionais.  
<div align="left">

Os **gráficos** incluem:  
 - **Chamados por zonas**: exibe a distribuição dos chamados em diferentes áreas de atuação.  
 - **Número de gasistas**: diferencia entre ocupados e livres, permitindo filtros por zonas.  
 - **Chamados em andamento**: destaca chamados **alocados** e **pendentes**, diferenciando-os pelas cores verde e vermelha. Esses chamados são categorizados em três tipos: **Total**, **Falta de gás** e **Vazamento**, com opção de filtragem por zonas.  

Os **contadores** incluem:  
 - **TAE geral**: exibe o Tempo de Atendimento Emergencial médio considerando todos os chamados.  
 - **TAE específico**: permite visualizar o TAE por zona, com opções de filtragem.
</div>

Para acessar o guia de estilos, o wireframe e o protótipo no Figma utilize o seguinte link: [Link para o figma](https://www.figma.com/design/lm7I1zc7vHNpxZ2OA8MS0X/Wireframe-Prot%C3%B3tipo-G3?m=auto&t=SSc6HB7iUKb2AVEd-1).