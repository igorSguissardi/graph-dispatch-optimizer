# Análise Geral dos Algoritmos Gráficos Implementados

## Introdução 

&emsp;Esta documentação técnica descreve a implementação e avaliação dos Algoritmos Gráficos implementados no projeto, abrangendo quatro macro-tópicos: Descrição dos algoritmos implantados, métricas de desempenho obtidas, análise comparativa e avaliação da complexidade (notação Big-O, Ômega e Theta). O conteúdo foi criado como material de referência para desenvolvedores e partes interessadas relacionadas à empresa Comgás, organizado em seções dedicadas à especificação técnica das implementações.

# Algorítmos Implementados

## O que são algorítmos gráficos?
// AINDA ADAPTAR ESSES TEXTOS
&emsp;Algoritmos de grafos constituem uma classe de operações matemáticas projetadas para resolver problemas estruturados em vértices (nós) e arestas (conexões), modelando relações entre entidades discretas. Esses mecanismos abordam desde desafios básicos como travessia de grafos (DFS/BFS) até problemas complexos de otimização combinatória, adaptando-se a contextos que vão de redes logísticas a sistemas de recomendação. Variantes notáveis incluem o algoritmo de Dijkstra para caminhos mínimos, o de Kruskal para árvores geradoras mínimas e o de Ford-Fulkerson para fluxo máximo, cada qual diferenciando-se pelo objetivo primário (otimização topológica vs. capacitiva) e estratégias de implementação (abordagens gananciosas versus programação dinâmica).

&emsp;Dentre essas categorias destacam-se os algoritmos gráficos de designação, especializados em resolver problemas de correspondência ótima em grafos bipartidos ponderados. Esses métodos determinam como alocar recursos limitados a demandas específicas minimizando custos ou maximizando eficiências – como atribuir tarefas a funcionários considerando competências distintas ou vincular máquinas a processos produtivos com restrições temporais. A versão clássica (Algoritmo Húngaro) emprega técnicas de redução matricial e ajuste iterativo de pesos para alcançar complexidade polinomial (O(n³)), característica que o torna preferencial em cenários com matrizes quadradas densas.

&emsp;No contexto deste projeto, adotou-se uma variante adaptativa desse paradigma para otimizar alocações em sistemas com restrições dinâmicas múltiplas – particularmente útil em ambientes onde fatores como priorizações heterogêneas e janelas temporais assimétricas exigem não apenas eficiência computacional mas também flexibilidade operacional estrutural. Essa escolha fundamenta-se na capacidade comprovada desses algoritmos em equilibrar precisão e desempenho quando aplicados a problemas NP-Difíceis sob condições realistas de escalabilidade e atualização incremental dos parâmetros do sistema.
## Algoritmo Húngaro

## Algoritmo Gale Shapley


# Resultados Obtidos e Comparações 

# Análise de Complexidade