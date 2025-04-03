## Análise de Corretude do Algoritmo


### Definição do algoritmo a ser analisado

&emsp;O algoritmo selecionado para fazer uma análise de corretude, dentre os dois que selecionamos previamente, será o Gale-Shapley. Seu objetivo é encontrar uma forma de parear dois grupos (no caso, gasistas e chamados) de maneira que nenhum par prefira estar junto a outro a não ser com seu parceiro atual. 


---

### Introdução ao Invariante de Laço

&emsp;A invariante de laço é uma propriedade lógica que permanece verdadeira antes e depois de cada iteração de um laço em um algoritmo. Ele é uma ferramenta fundamental na análise de corretude de algoritmos, pois ajuda a demonstrar que o laço está funcionando conforme o esperado em todas as etapas da sua execução.

---

### Invariante Específico do Algoritmo

Dentre as varíaveis presentes na implementação do algoritmo Gale-Shapley, N, men, women, menPref e womenPref são variáveis, que ao longo do laço são fixas e não sofrem nenhuma alteração. Além delas tem as variáveis "engagedCount", "menEngaged" e "womenPartner", que diferentemente das outras elas mudam durante as iterações. 

**Introdução a Variáveis da Invariante**:
- **engagedCount**: número de pares (casais) já definidos
- **N**: valor total de homens e mulheres em cada grupo (assumindo grupos de mesmo tamanho)
- **wpNull**: quantidade de valores nulos dentro do array `womenPartner`
- **meFalse**: quantidade de índices falsos dentro do array `menEngaged`

**Invariante do Laço (Hipótese)**:

$N - engagedCount_k = \frac{wpNull_k + meFalse_k}{2}$

---

### Justificativa

[Explique logicamente por que este invariante é válido, demonstrando as três etapas: inicialização, manutenção e término]

#### 1. Inicialização

- No início, temos:
 - `engagedCount = 0` (nenhum casal formado)
 - `meFalse = N` (todos os homens estão não engajados)
 - `wpNull = N` (todas as mulheres estão sem parceiro)

- Substituindo na invariante:
 - `N - engagedCount = (wpNull + meFalse)/2`
 - `N - 0 = (N + N)/2`
 - `N = 2N/2`
 - `N = N` ✓

#### 2. Relações entre variáveis
 
- $engagedCount_{k+1} = engagedCount_k + 1$
- $wpNull_{k+1} = wpNull_{k} - 1$
- $meFalse_{k+1} = meFalse_{k} - 1$
- $N - engagedCount_k = \frac{wpNull_k + meFalse_k}{2}$

#### 3. Demonstração da Hipótese de Invariante

- $N - engagedCount_{k+1}$

- $N - engagedCount_k + 1$

- $\frac{wpNull_k + meFalse_k}{2} - 1$
xs
- $\frac{wpNull_k + meFalse_k - 2}{2}$

- $\frac{wpNull_{k+1} + meFalse_{k+1}}{2}$
