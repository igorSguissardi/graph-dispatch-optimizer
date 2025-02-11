# Entendimento da experiência do usuário

## Sumário

[1. Personas](#c1)

[2. User Stories](#c2)



## <a name="c1"></a>1. Personas

<div align="justify">
&nbsp;&nbsp;&nbsp;&nbsp;Essa seção tem como objetivo descrever as personas utilizadas no desenvolvimento do projeto. O conceito de personas é importante, pois nos ajuda a compreender o usuário que vamos atender, suas dores e como melhor suportá-lo. A partir disso, podemos criar soluções que atendam às necessidades do usuário, tornando a experiência mais agradável e eficiente.

<br><br>

> &nbsp;&nbsp;&nbsp;&nbsp;Persona é a representação fictícia do seu cliente ideal. Ela é baseada em dados reais sobre comportamento e características demográficas dos seus clientes. Apresenta, também, uma criação de suas histórias pessoais, motivações, objetivos, desafios e preocupações.
&nbsp;&nbsp;&nbsp;&nbsp;Uma boa definição de persona passa justamente pelo contato com o seu público-alvo. Assim, em uma rápida análise, você pode identificar características comuns entre os potenciais compradores.


[Persona: o que é e como criar uma para a sua empresa. Disponível em: https://www.rdstation.com/blog/marketing/persona-o-que-e/.](https://www.rdstation.com/blog/marketing/persona-o-que-e/)
</div>

<br><br>

### Persona 01 - Sandro Macedo dos Santos
<div align="center">

<sub>Figura XX - Persona 01</sub>

![Persona 01](./assets/persona_gestor.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

#### Metas:
- Ter filhos
- Melhorar a satisfação de seus clientes
- Garantir a segurança de seus colaboradores
- Conseguir uma promoção
- Manter a empresa em que trabalha nos rankings de qualidade

#### Dores:
- Cansaço com a alocação manual de gasistas.
- Dificuldade em reduzir o tempo de atendimento (TAE).
- Ferramenta atual insuficiente para as necessidades.
- Erros de alocação que aumentam o TAE.

#### Necessidades:
- Garantir atendimentos seguros e dentro do prazo regulatório.
- Alocar gasistas dinamicamente.
- Distribuir gasistas por região.
- Reduzir o tempo médio de atendimento em emergências.

#### Como a solução afeta a persona / Conclusão:
&nbsp;&nbsp;&nbsp;&nbsp;A solução entregará mais agilidade para o dia a dia do Sandro dado que ele não precisará mais prestar constantemente atenção nas localizações e chamados de seus gasistas. Além disso, o uso de um algoritmo reduz o risco de que haja erros humanos que afetem o SLA de atendimento da empresa. O projeto resolve a principal dor de sandro que está no cumprimento do TAE.

### Persona 02 - Jackson Silva

<div align="center">

<sub>Figura 02 - Persona 02</sub>

![Persona 02](./assets/personaGasista.png)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>

#### Metas:
- Se casar com a noiva;
- Aumentar seu investimento financeiro pessoal;
- Ter filhos;
- Assistir no estádio a final do campeonato brasileiro de futebol;


#### Dores:
- O trânsito é algo que lhe estressa;
- Falta de conexão com Wi-fi e lentidão dos aplicativos é um problema pra ele;
- Tem dificuldade em utilizar o celular;

#### Necessidades:
- Chegar no local indicado no tempo previsto;
- Resolver o problema dentro do prazo;
- Se deslocar com segurança até o destino correto;
- Ficar atento às demandas do aplicativo;
- Atualizar o status do atendimento;
- Reduzir erros no trabalho;

#### Como a solução afeta a persona / Conclusão:

Desenvolver a documentação da persona Jackson Silva é importate para compreender melhor quem será diretamente impactado pela nossa solução. Isso nos auxilia a direcionar esforços para atender suas necessidades específicas e resolver suas dores de maneira eficiente.
Por meio desta persona, entendemos que Jackson valoriza agilidade e eficiência no trabalho, mas enfrenta desafios, como o estresse causado pelo trânsito e dificuldade no uso de aplicativos devido à conexão lenta. A solução impacta sua rotina ao aproximá-lo dos locais de atendimento, garantindo menos tempo de deslocamento, redução do estresse e maior segurança no trânsito, além de contribuir para a melhoria geral de sua qualidade de vida.
Com essa documentação, asseguramos um foco mais claro nos aspectos que realmente fazem a diferença para Jackson e, consequentemente, para o sucesso do projeto como um todo.

<br><br>

## <a name="c2"></a>User Stories

### Introdução

As User Stories são uma ferramenta útil no desenvolvimento ágil, pois traduzem as necessidades reais dos usuários em requisitos funcionais claros e de fácil compreensão para todas as partes envolvidas no projeto. Eles fornecem uma maneira simples e eficaz de capturar o que o usuário deseja alcançar, permitindo que as equipes de desenvolvimento e negócios alinhem suas expectativas e trabalhem de forma colaborativa para atender às demandas do cliente.

Além disso, as User Stories facilitam a priorização de funcionalidades, garantindo que os itens mais valiosos e relevantes sejam entregues primeiro. Elas ajudam a manter o foco no valor gerado para o usuário, promovendo uma abordagem iterativa e incremental na entrega de software. Para saber mais sobre a criação e utilização de User Stories, recomendo visitar este site: 

[Atlassin: Histórias de usuários com exemplos e um template.](https://www.atlassian.com/br/agile/project-management/user-stories)
 .
<div align='center'>

<sub>Quadro XX - User Stories</sub>

<div align="justify">


>User Stories relacionadas ao Gasista: 
>- Eu como gasista de emergência, quero ser requisitado para ir até uma chamada que eu consiga chegar antes do Tempo de Atendimento de Emergência (TAE) se esgotar, para que eu atenda o chamado de foma segura;
>-  Eu como gasista de emergência, quero ser designado a chamados na minha própria zona de atendimento, para que eu não tenha que ficar me deslocando por muito tempo até o local de atendimento;

>User Stories relacionadas ao Gestor: 
>- Eu como gestor, quero ter mais acesso a dados sobre qual gasista vai ser enviado pra qual local de ocorrência, para que eu consiga tomar decisões mais certeiras de como vou deslocar as 'home bases' estrategicamente.
>- Eu como gestor, quero que as alocações dos gasista seja executadas rapidamente, para não perder tempo no momento que a escolha da alocação é feita. 
>- eu como gestor, quero que o gasista que está melhor posicionado seja designado até a chamada, para que o gasista consiga se deslocar até o local de atendimento não ultrapassando o Tempo de Atendimento de Emergência (TAE).
>- Eu como gestor, quero que as alocações dos gasistas sejam feitas automaticamente, para que essa tarefa fique menos propensa a erros humanos e eu consiga alocar meus esforços em outras tarefas.
&nbsp;&nbsp;&nbsp;&nbsp;



</div>


<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>

</div>
