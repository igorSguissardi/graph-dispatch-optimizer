## Sumário

[1. Casos de Uso](#casos_de_uso)

[2. Diagrama de Classes](#classes_dominio)

<br>

<a name="casos_de_uso"></a>
## 1. Casos de Uso:

### Introdução:
&emsp;O desenvolvimento do modelo de domínio é uma etapa importante para o desenvolvimento de um sistema, pois é a partir dele que se define as classes e entidades que serão utilizadas no sistema. O modelo de domínio é composto por classes e entidades que representam os objetos do mundo real que serão manipulados pelo sistema. Para isso nós divimos o desenvolvimento do domínio em três partes:
- Geração dos principais casos de uso e identificação de classes/ entidades
- Geração do diagrama UML que mostra o relacionamento das classes/ entidades
- Desenvolvimento do domínio da aplicação.

&emsp;Nessa seção buscamos estudar os principais casos de uso da aplicação para que facilite a identificação de futuras classes baseadas nos mesmos.

<br>

### Casos de uso:
#### Use Case #1 - Quais e quantos gasistas devem ficar na zona X?

#### Descrição:
&emsp; O sistema deve calcular quantos e quais gasistas devem ficar em cada zona, para isso nós devemos criar um caso de uso que diga baseado no histórico de uma zona e na distancia de um gasista até a mesma, onde cada gasista vai se localizar. 

#### Classes/ Entidades:
- Gasista
- Zona
- Atendimento

<br>

#### Use Case #2 - Qual chamado o gasista Y deve atender?

#### Descrição:
&emsp;O sistema deve calcular qual chamado o gasista Y deve atender baseado no peso de sua relação com o atendimento levando em conta dados de distância, gravidade, etc.

#### Classes/ Entidades:
- Gasista
- Atendimento
- Zona
<br>

#### Use Case #3 - Quais gasistas estão desocupadas?

#### Descrição:
&emsp;O sistema deve identificar gasistas oceosos para que possam ser alocados em novas zonas que tenham mais demanda.

#### Classes/ Entidades:
- Gasista
- Atendimento

<br>

#### Use Case #4 - Qual o local de homebase mais próximo da média dos chamados?

#### Descrição:
&emsp;O sistema deve identificar onde deve ser alocado o local de homebase baseado na média da posição dos antigos chamados.

#### Classes/ Entidades:
- Atendimento
- Zona

<br>

#### Use Case #5 - Qual zona tem mais chamados em aberto?

#### Descrição:
&emsp;O sistema deve identificar e rankear as zonas que possuem um hitórico de chamados em aberto mais recorrente.

#### Classes/ Entidades:
- Atendimento
- Zona

<br>

<a name="classes_dominio"></a>
## 2. Diagrama de Classes
### Introdução:
&emsp;A IBM definiu diagrama de classes em artigo no ano de 2021 da seguinte forma:

>Em UML, diagramas de classes são um dos seis tipos de diagramas estruturais. Os diagramas de classe são fundamentais para o processo de modelagem de objetos e modelam a estrutura estática de um sistema. Dependendo da complexidade de um sistema, é possível utilizar um único diagrama de classe para modelar um sistema inteiro ou vários diagramas de classe para modelar os componentes de um sistema.
Os diagramas de classe são as cópias do sistema ou subsistema. Você pode utilizar os diagramas de classe para modelar os objetos que compõem o sistema, para exibir os relacionamentos entre os objetos e para descrever o que esses objetos fazem e os serviços que eles fornecem. [[1]](#ref1)

>Os diagramas de classe são úteis em muitos estágios do design do sistema. No estágio de análise, um diagrama de classe pode ajudá-lo a compreender os requisitos do domínio do problema e a identificar seus componentes. Em um projeto de software orientado a objetos, os diagramas de classe criados durante os estágios iniciais do projeto contêm classes que normalmente são convertidas em classes e objetos de software reais quando você grava o código. Posteriormente, é possível refinar a análise e os modelos conceituais anteriores em diagramas de classe que mostrem as partes específicas do sistema, interfaces com o usuário, implementações lógicas e assim por diante. Os diagramas de classe tornam-se, então, uma captura instantânea que descreve exatamente como o sistema funciona, os relacionamentos entre os componentes do sistema em vários níveis e como planeja implementar esses componentes. [[1]](#ref1)

### Diagrama de Classes
&emsp;O diagrama seguinte (Figura 1) demonstra o domínio da aplicação de forma gráfica baseada nos dados enviados pelo parceiro e também nos estudos realizados pelo grupo. O diagrama foi desenvolvido utilizando a biblioteca D2.

<br>

<div align="center">

<sub>Figura 1 - Diagrama UML</sub>

![5 Forças de Porter](./assets/arquitetura/diagrama_de_classes.svg)

<sup>Fonte: Material produzido pelo Grupo 3 (2025)</sup>
</div>

### Descrição do diagrama:

&emsp;O diagrama de classes apresentado na Figura 1 é composto por classes que representam os principais elementos do domínio da aplicação. A seguir, são apresentadas as classes e suas respectivas descrições:

- **`Worker`**: Classe que representa a abstração do gasista. Nos ajuda a identificar dados como posição, nome, email, telefone, entre outros. 
- **`Service`**: Classe que representa a abstração do atendiment/ nota. Nos ajuda a idenficar os dados como localização, número da nota, gravidade, entre outros.
- **`Zone`**: Classe que representa a abstração da zona. Ela auxilia muito mais na relação de outras classes. Como uma classe que não tem muita significancia sozinha ela é mais útil demonstrando relações dos gasistas e atendimentos com suas localizações.
- **`HomeBase`**: Classe que representa a abstração da base. Assim como a classe de zona, ela é mais útil demonstrando relações dos gasistas com suas localizações.
- **`Address`**: Classe que representa a abstração do endereço. Criada com a ideia de representar um tipo com endereço e também localização geográfica.
<br>

### Dados:
&emsp;Os dados presentes nas classes são representados por atributos. A seguir, são apresentados os atributos presentes nas classes:

- **`Worker`**: 
  - **name:** String
  - **region:** String
  - **zone:** Zone
  - **initHour:** long
  - **endHour:** long
  - **homeBase:** HomeBase
  - **address:** Address
<br>

- **`Service`**: 
  - **occurrenceUnix:** long
  - **initUnix:** long
  - **endUnix:** long
  - **typeCode:** String
  - **category:** char
  - **idNote:** String
  - **city:** String
  - **region:** String
  - **status:** String
  - **severity:** String
  - **worker:** Worker
  - **address:** Address
<br>

- **`Zone`**: 
  - **region:** string
  - **city:** string
<br>

- **`HomeBase`**: 
  - **id:** int
  - **address:** Address
<br>

- **`Address`**: 
  - **latitude:** long
  - **longitude:** long
  - **street:** string
  - **city:** string
  - **state:** string
  - **cep:** long
  - **zone:** Zone

<br>

### Relacionamentos:
&emsp;Os relacionamentos entre as classes são representados por linhas que ligam as classes. A seguir, são apresentados os relacionamentos presentes no diagrama:

- **`Service` e `Worker`**: Nesse relacionamento a classe `Service` implementa a classe `Worker` demonstrando que todo atendimento tem um gasista realizando a manutenção.

- **`Worker` e `HomeBase`**: Nesse relacionamento a classe `Worker` implementa a classe `HomeBase` demonstrando que todo gasista tem uma base de atuação. Ela também nos ajuda a encontrar a localização e zona do gasista através da relação **`HomeBase` e `Address`**

- **`HomeBase` e `Address`**: Nesse relacionamento a classe `HomeBase` implementa a classe `Address`. Assim podemos identifcar a localização exata que uma base se encontra. A necessidade de um novo tipo para o dado de endereço se deve a responsabilidade única de cada classe e reutilização de código.

- **`Address` e `Zone`**: Nesse relacionamento a classe `Address` implementa a classe `Zone`. O mesmo da classe `Address` ocorre para a classe `Zone` pois podemos representar muito dados dentro da zona como região (Interior, Baixada, RMSP) que ela se encontra e também cidade.


### Conclusão:
&emsp;Através da análise detalhada do diagrama de classes podemos prêver melhor como ficará nosso domínio da aplicação e ainda entender como nossa regra de negócio se aplica ao problema. Através do diagrama podemos identificar as classes, seus atributos e relacionamentos. Com isso, podemos ter uma visão mais clara do que será necessário para a implementação do sistema.

&emsp;Através do mesmo identificamos por exemplo a necessidade de classes para auxiliar na localização de gasistas e atendimentos. A classe `Zone` e `HomeBase` são exemplos disso. A classe `Address` também foi criada para representar um tipo com endereço e localização geográfica. Isso ajuda na manutenção do código e evita repetição continua do mesmo, podendo ser reutilizada em diversos contextos.

<hr>

## Referências

[1] <a name="ref1"></a> Diagramas de Classes. Disponível em: <https://www.ibm.com/docs/pt-br/rsas/7.5.0?topic=structure-class-diagrams>.
