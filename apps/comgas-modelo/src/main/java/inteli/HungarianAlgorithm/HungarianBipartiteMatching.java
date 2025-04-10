/**
 * Módulo/Classe: HungarianBipartiteMatching
 * Responsabilidade: Implementar o algoritmo Húngaro (Hungarian Algorithm) para encontrar o emparelhamento
 * ótimo entre trabalhadores (workers) e tarefas (jobs) a partir de uma matriz de custo.
 */
package inteli.HungarianAlgorithm;
 
import java.util.Arrays;
import java.util.Scanner;
 
public class HungarianBipartiteMatching
{
    /*
     * Matriz de custo (costMatrix). Pode ser expandida para garantir forma quadrada.
     */
    private final double[][] costMatrix;
    /*
     * rows e cols representam o número original de linhas e colunas.
     * dim é a dimensão efetiva (matriz quadrada).
     */
    private final int        rows, cols, dim;
    /*
     * labelByWorker e labelByJob são rótulos duals para trabalhadores e tarefas, respectivamente.
     */
    private final double[]   labelByWorker, labelByJob;
    /*
     * minSlackWorkerByJob e minSlackValueByJob guardam informações de "slack" mínimo.
     */
    private final int[]      minSlackWorkerByJob;
    private final double[]   minSlackValueByJob;
    /*
     * matchJobByWorker e matchWorkerByJob armazenam o emparelhamento atual.
     */
    private final int[]      matchJobByWorker, matchWorkerByJob;
    /*
     * parentWorkerByCommittedJob e committedWorkers auxiliam no processo de busca de caminhos aumentantes.
     */
    private final int[]      parentWorkerByCommittedJob;
    private final boolean[]  committedWorkers;
 
    /**
     * Construtor da classe HungarianBipartiteMatching.
     * Processa a matriz de custo para garantir que seja quadrada e inicializa estruturas auxiliares.
     * @param costMatrix matriz de custo original (costMatrix[w][j] é o custo de atribuir trabalhador w à tarefa j)
     * @throws IllegalArgumentException se a matriz de custo for irregular.
     */
    public HungarianBipartiteMatching(double[][] costMatrix)
    {
        this.dim = Math.max(costMatrix.length, costMatrix[0].length);
        this.rows = costMatrix.length;
        this.cols = costMatrix[0].length;
        this.costMatrix = new double[this.dim][this.dim];
        for (int w = 0; w < this.dim; w++)
        {
            if (w < costMatrix.length)
            {
                if (costMatrix[w].length != this.cols)
                {
                    throw new IllegalArgumentException("Irregular cost matrix");
                }
                this.costMatrix[w] = Arrays.copyOf(costMatrix[w], this.dim);
            }
            else
            {
                this.costMatrix[w] = new double[this.dim];
            }
        }
        labelByWorker = new double[this.dim];
        labelByJob = new double[this.dim];
        minSlackWorkerByJob = new int[this.dim];
        minSlackValueByJob = new double[this.dim];
        committedWorkers = new boolean[this.dim];
        parentWorkerByCommittedJob = new int[this.dim];
        matchJobByWorker = new int[this.dim];
        Arrays.fill(matchJobByWorker, -1);
        matchWorkerByJob = new int[this.dim];
        Arrays.fill(matchWorkerByJob, -1);
    }
 
    /**
     * Ajusta as labels de cada tarefa (labelByJob) para viabilizar
     * uma solução dual inicial consistente, com base nos valores mínimos em cada coluna.
     */
    protected void computeInitialFeasibleSolution()
    {
        for (int j = 0; j < dim; j++)
        {
            labelByJob[j] = Double.POSITIVE_INFINITY;
        }
        for (int w = 0; w < dim; w++)
        {
            for (int j = 0; j < dim; j++)
            {
                if (costMatrix[w][j] < labelByJob[j])
                {
                    labelByJob[j] = costMatrix[w][j];
                }
            }
        }
    }
 
    /**
     * Executa o algoritmo Húngaro para encontrar o emparelhamento ótimo.
     * 1) Reduz as linhas/colunas.
     * 2) Calcula solução inicial factível.
     * 3) Emparelha de forma gananciosa (greedyMatch).
     * 4) Busca trabalhadores não emparelhados e executa fases de ajuste até todos estarem emparelhados.
     * @return um vetor onde o índice é o trabalhador e o valor é a tarefa designada.
     *         Se for -1, o trabalhador não possui tarefa válida.
     */
    public int[] execute()
    {
        /*
         * Heuristics to improve performance: Reduce rows and columns by their
         * smallest element, compute an initial non-zero dual feasible solution
         * and
         * create a greedy matching from workers to jobs of the cost matrix.
         */
        reduce();
        computeInitialFeasibleSolution();
        greedyMatch();
        int w = fetchUnmatchedWorker();
        while (w < dim)
        {
            initializePhase(w);
            executePhase();
            w = fetchUnmatchedWorker();
        }
        int[] result = Arrays.copyOf(matchJobByWorker, rows);
        for (w = 0; w < result.length; w++)
        {
            if (result[w] >= cols)
            {
                result[w] = -1;
            }
        }
        return result;
    }
 
    /**
     * Executa a fase de crescimento de caminhos aumentantes.
     * Mantém laço até encontrar um caminho que conecte trabalhador e tarefa livres
     * ou esgotar as possibilidades de expansão.
     */
    protected void executePhase()
    {
        while (true)
        {
            int minSlackWorker = -1, minSlackJob = -1;
            double minSlackValue = Double.POSITIVE_INFINITY;
            for (int j = 0; j < dim; j++)
            {
                if (parentWorkerByCommittedJob[j] == -1)
                {
                    if (minSlackValueByJob[j] < minSlackValue)
                    {
                        minSlackValue = minSlackValueByJob[j];
                        minSlackWorker = minSlackWorkerByJob[j];
                        minSlackJob = j;
                    }
                }
            }
            if (minSlackValue > 0)
            {
                updateLabeling(minSlackValue);
            }
            parentWorkerByCommittedJob[minSlackJob] = minSlackWorker;
            if (matchWorkerByJob[minSlackJob] == -1)
            {
                /*
                 * An augmenting path has been found.
                 */
                int committedJob = minSlackJob;
                int parentWorker = parentWorkerByCommittedJob[committedJob];
                while (true)
                {
                    int temp = matchJobByWorker[parentWorker];
                    match(parentWorker, committedJob);
                    committedJob = temp;
                    if (committedJob == -1)
                    {
                        break;
                    }
                    parentWorker = parentWorkerByCommittedJob[committedJob];
                }
                return;
            }
            else
            {
                /*
                 * Update slack values since we increased the size of the
                 * committed
                 * workers set.
                 */
                int worker = matchWorkerByJob[minSlackJob];
                committedWorkers[worker] = true;
                for (int j = 0; j < dim; j++)
                {
                    if (parentWorkerByCommittedJob[j] == -1)
                    {
                        double slack = costMatrix[worker][j]
                                - labelByWorker[worker] - labelByJob[j];
                        if (minSlackValueByJob[j] > slack)
                        {
                            minSlackValueByJob[j] = slack;
                            minSlackWorkerByJob[j] = worker;
                        }
                    }
                }
            }
        }
    }
 
    /**
     * Retorna o índice do primeiro trabalhador que ainda não foi emparelhado.
     * @return índice do trabalhador ou 'dim' caso todos estejam emparelhados.
     */
    protected int fetchUnmatchedWorker()
    {
        int w;
        for (w = 0; w < dim; w++)
        {
            if (matchJobByWorker[w] == -1)
            {
                break;
            }
        }
        return w;
    }
 
    /**
     * Tenta realizar um emparelhamento inicial baseado em custo zero (linhas/colunas reduzidas).
     */
    protected void greedyMatch()
    {
        for (int w = 0; w < dim; w++)
        {
            for (int j = 0; j < dim; j++)
            {
                if (matchJobByWorker[w] == -1
                        && matchWorkerByJob[j] == -1
                        && costMatrix[w][j] - labelByWorker[w] - labelByJob[j] == 0)
                {
                    match(w, j);
                }
            }
        }
    }
 
    /**
     * Inicializa a fase do algoritmo para um trabalhador w não emparelhado.
     * Limpa vetores de controle e atualiza valores iniciais de slack.
     * @param w índice do trabalhador que será o ponto de partida.
     */
    protected void initializePhase(int w)
    {
        Arrays.fill(committedWorkers, false);
        Arrays.fill(parentWorkerByCommittedJob, -1);
        committedWorkers[w] = true;
        for (int j = 0; j < dim; j++)
        {
            minSlackValueByJob[j] = costMatrix[w][j] - labelByWorker[w]
                    - labelByJob[j];
            minSlackWorkerByJob[j] = w;
        }
    }
 
    /**
     * Emparelha diretamente o trabalhador w com a tarefa j.
     * @param w índice do trabalhador
     * @param j índice da tarefa
     */
    protected void match(int w, int j)
    {
        matchJobByWorker[w] = j;
        matchWorkerByJob[j] = w;
    }
 
    /**
     * Aplica uma redução na matriz de custo por linha e depois por coluna,
     * subtraindo o mínimo encontrado em cada linha e cada coluna.
     */
    protected void reduce()
    {
        for (int w = 0; w < dim; w++)
        {
            double min = Double.POSITIVE_INFINITY;
            for (int j = 0; j < dim; j++)
            {
                if (costMatrix[w][j] < min)
                {
                    min = costMatrix[w][j];
                }
            }
            for (int j = 0; j < dim; j++)
            {
                costMatrix[w][j] -= min;
            }
        }
        double[] min = new double[dim];
        for (int j = 0; j < dim; j++)
        {
            min[j] = Double.POSITIVE_INFINITY;
        }
        for (int w = 0; w < dim; w++)
        {
            for (int j = 0; j < dim; j++)
            {
                if (costMatrix[w][j] < min[j])
                {
                    min[j] = costMatrix[w][j];
                }
            }
        }
        for (int w = 0; w < dim; w++)
        {
            for (int j = 0; j < dim; j++)
            {
                costMatrix[w][j] -= min[j];
            }
        }
    }
 
    /**
     * Atualiza as labels (rótulos) de trabalhadores e tarefas com base no menor slack encontrado.
     * @param slack valor mínimo de slack que será usado para ajustar as labels.
     */
    protected void updateLabeling(double slack)
    {
        for (int w = 0; w < dim; w++)
        {
            if (committedWorkers[w])
            {
                labelByWorker[w] += slack;
            }
        }
        for (int j = 0; j < dim; j++)
        {
            if (parentWorkerByCommittedJob[j] != -1)
            {
                labelByJob[j] -= slack;
            }
            else
            {
                minSlackValueByJob[j] -= slack;
            }
        }
    }
 
    /**
     * Método main para teste via terminal:
     * Lê dimensões e matriz de custo, executa o algoritmo Húngaro
     * e imprime o resultado do emparelhamento.
     * @param args não utilizado.
     */
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the dimentsions of the cost matrix: ");
        System.out.println("r:");
        int r = sc.nextInt();
        System.out.println("c:");
        int c = sc.nextInt();
        System.out.println("Enter the cost matrix: <row wise>");
        double[][] cost = new double[r][c];
        for (int i = 0; i < r; i++)
        {
            for (int j = 0; j < c; j++)
            {
                cost[i][j] = sc.nextDouble();
            }
        }
        HungarianBipartiteMatching hbm = new HungarianBipartiteMatching(cost);
        int[] result = hbm.execute();
        System.out.println("Bipartite Matching: " + Arrays.toString(result));
        sc.close();
    }
}
