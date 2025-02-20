## Introdução
&emsp;O desenvolvimento do modelo de domínio é uma etapa importante para o desenvolvimento de um sistema, pois é a partir dele que se define as classes e entidades que serão utilizadas no sistema. O modelo de domínio é composto por classes e entidades que representam os objetos do mundo real que serão manipulados pelo sistema. Para isso nós divimos o desenvolvimento do domínio em três partes:
- Geração dos principais casos de uso e identificação de classes/ entidades
- Geração do diagrama UML que mostra o relacionamento das classes/ entidades
- Desenvolvimento do domínio da aplicação.

<br>

## Casos de uso:
### Use Case #1 - Quais e quantos gasistas devem ficar na zona X?

#### Descrição:
&emsp; O sistema deve calcular quantos e quais gasistas devem ficar em cada zona, para isso nós devemos criar um caso de uso que diga baseado no histórico de uma zona e na distancia de um gasista até a mesma, onde cada gasista vai se localizar. 

#### Classes/ Entidades:
- Gasista
- Zona
- Atendimento

<br>

### Use Case #2 - Qual chamado o gasista Y deve atender?

#### Descrição:
&emsp;O sistema deve calcular qual chamado o gasista Y deve atender baseado no peso de sua relação com o atendimento levando em conta dados de distância, gravidade, etc.

#### Classes/ Entidades:
- Gasista
- Atendimento
- Zona
<br>

### Use Case #3 - Quais gasistas estão desocupadas?

#### Descrição:
&emsp;O sistema deve identificar gasistas oceosos para que possam ser alocados em novas zonas que tenham mais demanda.

#### Classes/ Entidades:
- Gasista
- Atendimento

<br>

### Use Case #4 - Qual o local de homebase mais próximo da média dos chamados?

#### Descrição:
&emsp;O sistema deve identificar onde deve ser alocado o local de homebase baseado na média da posição dos antigos chamados.

#### Classes/ Entidades:
- Atendimento
- Zona

<br>

### Use Case #5 - Qual zona tem mais chamados em aberto?

#### Descrição:
&emsp;O sistema deve identificar e rankear as zonas que possuem um hitórico de chamados em aberto mais recorrente.

#### Classes/ Entidades:
- Atendimento
- Zona

<br>

## Diagrama de classes:
