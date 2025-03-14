# Modelagem e Representação do Problema

## 1. Modelagem do Problema

### a) Contexto do Problema

&emsp;A Comgás tem como necessidade cumprir a TAE (Tempo de Atendimento à Emergência) em caso de qualquer chamado emergencial feito por um de seus clientes. Nossos parceiros devem enviar um gasista em até uma hora do momento de chamado. O tempo de atendimento pode ser otimizado e reduzido através da alocação eficiente dos recursos disponíveis. 

&emsp;Para isso, implementamos um algoritmo de designação baseado no Algoritmo Húngaro, que otimiza a alocação dos gasistas às emergências, considerando diversos fatores, como distância, zona de atendimento e gravidade do chamado.

## 2. Estrutura de Dados

A estrutura de dados utilizada no projeto inclui:

- **Grafo de Zonas**: Representa as zonas de atendimento e suas conexões baseadas na proximidade geográfica.
- **Lista de Serviços (Chamados)**: Contém os chamados emergenciais, suas localizações e gravidade.
- **Lista de Gasistas**: Contém os trabalhadores disponíveis, suas home bases e horários de trabalho.

## 3. Algoritmo Implementado

### a) Preparação dos Dados

Os dados utilizados no algoritmo são extraídos de arquivos CSV contendo informações sobre os chamados e a localização dos gasistas. Esses dados são lidos e estruturados em objetos da aplicação para facilitar o processamento. 

Os seguintes passos são executados:

1. **Leitura dos dados dos chamados e dos gasistas** a partir dos arquivos CSV.
2. **Conversão das coordenadas geográficas** para um formato apropriado.
3. **Geração da matriz de custos** considerando:
   - Distância entre gasistas e chamados, utilizando um serviço OSRM para cálculo de rotas.
   - Coeficiente de zona, baseado nas relações entre diferentes zonas no grafo.
   - Coeficiente de gravidade, atribuído de acordo com a criticidade do chamado.
4. **Criação da equação de custo**:
   
   $$ \alpha_{ij} = \frac{d \cdot Z}{G} $$
   
   Onde:
   - \( d \) é a distância calculada via OSRM.
   - \( Z \) é o coeficiente de zona.
   - \( G \) é o coeficiente de gravidade do chamado.

### b) Execução do Algoritmo Húngaro

Com a matriz de custos gerada, o Algoritmo Húngaro é aplicado para determinar a melhor alocação dos gasistas aos chamados emergenciais. A saída do algoritmo é um arquivo CSV contendo a correspondência entre gasistas e chamados, com as coordenadas geográficas correspondentes.

## 4. Resultados Obtidos

Os resultados gerados pelo algoritmo incluem:

- **Arquivo CSV com alocações otimizadas**.
- **Comparação com alocações manuais** (caso a empresa forneça benchmarks).
- **Análise da precisão e consistência das alocações**.

### a) Tabela de Alocações

A tabela abaixo apresenta um exemplo das alocações geradas pelo algoritmo:

| Gasista | Chamado | Latitude Chamado | Longitude Chamado | Distância |
|---------|--------|-----------------|------------------|-----------|
| João    | 12345  | -23.55052       | -46.63331        | 5.2 km    |
| Maria   | 12346  | -23.55100       | -46.63000        | 3.8 km    |
| Pedro   | 12347  | -23.55230       | -46.62950        | 6.1 km    |

*Os dados acima são meramente ilustrativos e foram retirados do CSV de alocações.*

## 5. Conclusão

O uso do Algoritmo Húngaro demonstrou eficiência na alocação dos gasistas aos chamados emergenciais, reduzindo o tempo de resposta e otimizando os recursos disponíveis. No entanto, identificamos que o tempo necessário para a geração das alocações ainda está alto, o que exige otimizações futuras no código e na estrutura de cálculo para melhorar a performance. Ajustes futuros podem incluir melhorias no modelo de zona e na consideração de outros fatores logísticos. 

---

*Este documento descreve a primeira versão do algoritmo implementado na pasta `/apps/grafo_alg1` e sua documentação associada foi salva em `/artefatos/grafo_alg1.md`.*

