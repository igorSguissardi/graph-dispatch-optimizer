# Análise de Corretude do Algoritmo

&emsp;Nesse arquivo vamos colocar alguns invariantes que encontramos no algoritmo Gale-Shapley, comprova-los e efetuar sua demonstração para comprovar o funcionamento das características do algoritmo. 

### Definição do algoritmo a ser analisado

&emsp;O algoritmo selecionado para fazer uma análise de corretude, dentre os dois que selecionamos previamente, será o Gale-Shapley. Seu objetivo é encontrar uma forma de parear dois grupos (no caso, gasistas e chamados) de maneira que nenhum par prefira estar junto a outro a não ser com seu parceiro atual.

---

### Introdução ao Invariante de Laço

&emsp;A invariante de laço é uma propriedade lógica que permanece verdadeira antes e depois de cada iteração de um laço em um algoritmo. Ele é uma ferramenta fundamental na análise de corretude de algoritmos, pois ajuda a demonstrar que o laço está funcionando conforme o esperado em todas as etapas da sua execução.

---
## Invariantes de Laço

Segue as invariantes de laço que foram encontradas junto de suas devidas demonstrações.

### Invariante 1.0 -- Todos os Casais serão Pareados

Dentre as varíaveis presentes na implementação do algoritmo Gale-Shapley, N, men, women, menPref e womenPref são variáveis, que ao longo do laço são fixas e não sofrem nenhuma alteração. Além delas tem as variáveis "engagedCount", "menEngaged" e "womenPartner", que diferentemente das outras elas mudam durante as iterações. 

**Introdução a Variáveis da Invariante**:
- **engagedCount**: número de pares (casais) já definidos
- **N**: valor total de homens e mulheres em cada grupo (assumindo grupos de mesmo tamanho)
- **wpNull**: quantidade de valores nulos dentro do array `womenPartner`
- **meFalse**: quantidade de índices falsos dentro do array `menEngaged`

**Invariante do Laço (Hipótese)**:

$N - engagedCount_k = \frac{wpNull_k + meFalse_k}{2}$

&emsp;Em algumas etapas diferentes do laço será aplicado a invariante com objetivo de comprovar a validade do invariante ao longo do laço. 

#### 1.1 Inicialização

- No início, temos:
 - `engagedCount = 0` (nenhum casal formado)
 - `meFalse = N` (todos os homens estão não engajados)
 - `wpNull = N` (todas as mulheres estão sem parceiro)

- Substituindo na invariante:
 - `N - engagedCount = (wpNull + meFalse)/2`
 - `N - 0 = (N + N)/2`
 - `N = 2N/2`
 - `N = N` ✓

#### 1.2 Relações entre variáveis
 
- $engagedCount_{k+1} = engagedCount_k + 1$
- $wpNull_{k+1} = wpNull_{k} - 1$
- $meFalse_{k+1} = meFalse_{k} - 1$
- $N - engagedCount_k = \frac{wpNull_k + meFalse_k}{2}$

#### 1.3 Demonstração da Hipótese de Invariante

- $N - engagedCount_{k+1}$

- $N - engagedCount_k + 1$

- $\frac{wpNull_k + meFalse_k}{2} - 1$
xs
- $\frac{wpNull_k + meFalse_k - 2}{2}$

- $\frac{wpNull_{k+1} + meFalse_{k+1}}{2}$

#### 1.4 Última iteração

No início desta iteração:

- `engagedCount = N - 1`  
  (faltando apenas um casal para ser formado)
- `meFalse = 1`  
  (há apenas 1 homem livre)
- `wpNull = 1`  
  (há apenas 1 mulher livre)

**Substituindo na invariante**:

$$
N - engagedCount 
= 
\frac{wpNull + meFalse}{2}
$$

$$
N - (N - 1)
= 
\frac{1 + 1}{2}
$$

$$
1 = 1 \quad \checkmark
$$

Assim, o invariante se mantém **antes** de formarmos o último casal.

---

*Formando o último casal*

Seguindo as relações:

$$
engagedCount_{k+1} = engagedCount_k + 1,
$$

$$
wpNull_{k+1} = wpNull_k - 1,
$$

$$
meFalse_{k+1} = meFalse_k - 1,
$$

obtemos:

$$
engagedCount_{k+1} 
= (N - 1) + 1 
= N,
$$

$$
wpNull_{k+1} 
= 1 - 1 
= 0,
$$

$$
meFalse_{k+1} 
= 1 - 1 
= 0.
$$

---

*Verificação final*

$$
N - engagedCount_{k+1} 
= 
N - N 
= 
0,
$$

$$
\frac{wpNull_{k+1} + meFalse_{k+1}}{2}
= 
\frac{0 + 0}{2}
= 
0.
$$

Portanto,

$$
N - engagedCount_{k+1} 
= 
\frac{wpNull_{k+1} + meFalse_{k+1}}{2}
\quad\Longrightarrow\quad
0 = 0,
$$

o que confirma que **o invariante permanece verdadeiro**. Agora não há mais homem livre (`meFalse = 0`), e o laço **termina**.

---

### Invariante 2.0 – Crescente Preferência das Mulheres Comprometidas

Nesta abordagem, buscamos demonstrar que, para cada mulher, a qualidade do parceiro não piora ao longo das iterações e melhora obrigatoriamente sempre que há troca de parceiro.

---

#### Introdução às Variáveis da Invariante

- **womenPartner**: array que armazena o parceiro atual de cada mulher. Inicialmente, todas as posições são `null`, significando que nenhuma mulher está comprometida.
- **womenPref**: array que contém, para cada mulher, a ordem de preferência entre os homens (onde um índice menor indica uma preferência maior).
- **rank(M, H)**: função que, para uma dada mulher `M` e um homem `H`, retorna a posição (ou índice) de `H` na lista de preferências de `M`. Índices menores correspondem a uma melhor preferência.
- **r_M**: denota o valor do rank do parceiro atual de uma mulher `M`.
    - No começo, quando uma mulher não tem parceiro algum, deve-se considerar r_M como o máximo valor possível, para que qualquer valor (que obrigatoriamente será menor que isso), será considerado uma melhoria.

---

#### Invariante do Laço (Hipótese)

Para cada mulher `M`, seja `r_M(k)` o valor do rank do parceiro com quem `M` está comprometida na iteração `k` do algoritmo. A hipótese a ser mantida em cada iteração é:

$$
r_M(k+1) \leq r_M(k)
$$

Além disso, se `M` efetivamente troca de parceiro (ou seja, passa de estar sem parceiro para ter um ou troca de um parceiro para outro), então:

$$
r_M(k+1) < r_M(k)
$$

Ou seja, a nova posição na lista de preferência é estritamente melhor (menor) que a anterior.

---

#### 2.1 Inicialização

No início do algoritmo:

- Para uma mulher `M`:
  - `womenPartner[M] = null`, ou seja, `M` não possui parceiro.
  - Definimos `r_M(0) = MAX.Integer` (um valor que simboliza “nenhum parceiro”, onde qualquer proposta resultará em melhoria).

Neste estado, a invariante é trivialmente satisfeita, pois `r_M(0) = MAX.Integer` garante que qualquer proposta que resulte num valor finito para `r_M(1)` obedecerá à condição `r_M(1) < MAX.Integer`.

---

#### 2.2 Relações entre as Variáveis e Manutenção da Invariante

Durante cada iteração, podem ocorrer dois casos para uma mulher `M`:

1. **Caso 1 – Sem Troca de Parceiro**:  
   Se `M` não recebe nenhuma proposta melhor que a atual (ou não recebe proposta), ela permanece com o mesmo parceiro e, portanto, mantém:
   
   $$
   r_M(k+1) = r_M(k).
   $$
   
   Assim, a invariante  $r_M(k+1) \leq r_M(k)$  é mantida.

2. **Caso 2 – Troca de Parceiro**:  
   Se `M` recebe uma proposta de um homem `H` tal que:
   
   $$
   \text{rank}(M, H) < r_M(k),
   $$
   
   então `M` aceita a nova proposta (desfazendo o engajamento anterior, se houver) e atualiza seu valor:
   
   $$
   r_M(k+1) = \text{rank}(M, H).
   $$
   
   Neste caso, ocorre:
   
   $$
   r_M(k+1) < r_M(k),
   $$
   
   o que confirma a melhoria na posição de preferência.

Em ambos os casos, a propriedade 

$$
r_M(k+1) \leq r_M(k)
$$

é satisfeita para cada mulher `M`.

---

#### 2.3 Demonstração da Hipótese de Invariante

Considere uma mulher `M` em uma iteração arbitrária `k`:

- **Situação Inicial**:  
  Se `M` está sem parceiro, então `r_M(k) = MAX.Integer`.

- **Primeira Proposta Aceita**:  
  Ao receber uma proposta do homem `H`:
  
  $$
  r_M(k+1) = \text{rank}(M, H) \quad \text{e} \quad \text{rank}(M, H) < MAX.Integer,
  $$
  
  de modo que
  
  $$
  r_M(k+1) < r_M(k).
  $$

- **Subsequentes Propostas**:  
  Suponha que na iteração `k` `M` está comprometida com um parceiro `H_atual` e, portanto, tem:
  
  $$
  r_M(k) = \text{rank}(M, H_atual).
  $$
  
  Se, na iteração `k+1`, `M` recebe uma proposta de `H_novo` com:
  
  $$
  \text{rank}(M, H_novo) < \text{rank}(M, H_atual),
  $$
  
  então:
  
  $$
  r_M(k+1) = \text{rank}(M, H_novo) < r_M(k).
  $$
  
  Caso contrário, se não recebe uma proposta melhor, permanece:
  
  $$
  r_M(k+1) = r_M(k).
  $$

Portanto, a transição entre iterações garante que, para qualquer mulher `M`:

$$
r_M(k+1) \leq r_M(k)
$$

e a melhoria estrita (`r_M(k+1) < r_M(k)`) ocorre sempre que `M` troca de parceiro.

---

#### 2.4 Última Iteração

No estado final do algoritmo, todas as mulheres estão engajadas com seus parceiros finais. Portanto, para cada mulher `M`, `r_M` representa a posição do homem com quem ela se comprometeu, e nenhuma proposta adicional pode melhorar `r_M`.

Nesta situação, para cada mulher `M`:

$$
r_M(\text{final}) \leq r_M(\text{final})
$$

o que é uma igualdade trivial. A invariante se mantém, pois o algoritmo não permite que um novo parceiro ofereça uma posição melhor que aquela já atingida.

---

### Resumo Final

1. **Inicialização**:  
   Cada mulher inicia sem parceiro, com `r_M(0) = MAX.Integer`.

2. **Atualização Durante o Laço**:  
   - Se `M` recebe uma proposta de `H` com `rank(M, H) < r_M(k)`, então atualiza para:
     
     $$
     r_M(k+1) = \text{rank}(M, H).
     $$
     
   - Se não, permanece:
     
     $$
     r_M(k+1) = r_M(k).
     $$

3. **Demonstração**:  
   Em cada iteração, temos
   
   $$
   r_M(k+1) \leq r_M(k)
   $$
   
   com uma melhoria estrita (`r_M(k+1) < r_M(k)`) ocorrendo apenas quando há troca de parceiro.

4. **Término**:  
   Ao final, cada mulher está comprometida com o parceiro que representa a melhor opção dentre aquelas que a propuseram, confirmando a propriedade de que a qualidade (posição na lista de preferência) não piora, e sempre melhora quando possível.

Este invariante é fundamental para garantir que, ao término do algoritmo Gale-Shapley, cada mulher tenha alcançado a melhor opção possível para elas, dentre os parceiros que a propuseram, contribuindo para a estabilidade do casamento final.
