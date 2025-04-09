package com.gale_shapley_algorithm.UseCases;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gale_shapley_algorithm.GaleShapley.GaleShapley;
import com.gale_shapley_algorithm.Persistence.Zone;

import inteli.DTO.Allocation;
import inteli.DTO.RouteResponse;
import inteli.OSRM.OSRMCalculator;
import inteli.Service;
import inteli.Worker;

/**
 * Classe responsável por calcular a melhor alocação entre trabalhadores e serviços utilizando 
 * o algoritmo Gale-Shapley e uma matriz de custos gerada a partir das distâncias entre as localizações.
 * 
 * <p>
 * Esse cálculo baseia-se na criação de uma matriz de custos, onde cada elemento representa o custo de alocar
 * um determinado trabalhador a um serviço, considerando fatores como a distância, a zona e a gravidade do serviço.
 * Em seguida, são geradas matrizes de preferências para trabalhadores (mp) e para serviços (wp), e o algoritmo Gale-Shapley
 * é aplicado para encontrar a melhor correspondência entre estes elementos.
 * </p>
 * 
 * <p>
 * A classe também utiliza o serviço de persistência de zonas para ajustar os coeficientes de custo com base na relação
 * entre zonas de serviços e trabalhadores.
 * </p>
 */
public class CalculateBestAllocation {

    private Zone zonePersistence = new Zone();

    /**
     * Executa o cálculo da melhor alocação entre trabalhadores e serviços utilizando o algoritmo Gale-Shapley.
     * 
     * <p>
     * O método espera que o número de trabalhadores seja igual ao número de serviços. Inicialmente, é gerada uma matriz
     * de custos onde cada elemento representa o custo de alocar um trabalhador para um serviço, calculado com base na
     * distância entre as localizações ajustada por coeficientes de zona e gravidade. Em seguida, são geradas as matrizes
     * de preferências para trabalhadores (mp) e para serviços (wp), ordenadas do menor custo para o maior. O algoritmo
     * Gale-Shapley, então, é utilizado para determinar as correspondências ideais.
     * </p>
     * 
     * <p>
     * Por fim, as alocações são convertidas para objetos do tipo {@link inteli.DTO.Allocation} e retornadas. Adicionalmente,
     * a matriz de custo é salva em um arquivo de texto para fins de debug ou análise.
     * </p>
     *
     * @param workers lista de trabalhadores envolvidos na alocação
     * @param notes lista de serviços (notas) a serem alocados
     * @return uma lista de alocações que representam a melhor correspondência entre trabalhadores e serviços
     * @throws IllegalArgumentException se o número de trabalhadores for diferente do número de notas
     */
    public ArrayList<Allocation> execute(List<Worker> workers, List<Service> notes) {
        if (workers.size() != notes.size()) {
            throw new IllegalArgumentException("The number of workers must be equal to the number of notes");
        }

        double[][] matrixCusto = new double[workers.size()][notes.size()];
        String[] workersIdList = new String[workers.size()];
        String[] notesIdList = new String[notes.size()];
        for (int i = 0; i < workers.size(); i++) {
            workersIdList[i] = String.valueOf(i);
        }
        
        for (int i = 0; i < notes.size(); i++) {
            notesIdList[i] = String.valueOf(i);
        }

        int countNotes = 0;
        for (Service nota : notes) {
            LocalTime horaNota = nota.getOccurrenceDate().toLocalTime();

            int countWorkers = 0;
            for (Worker gasista : workers) {
                // A verificação de horário foi comentada, mas pode ser utilizada para
                // definir um custo infinito caso o horário do serviço não se enquadre na jornada do trabalhador.
                // if (horaNota.isAfter(gasista.getEndHour()) || horaNota.isBefore(gasista.getInitHour())) {
                //   matrixCusto[countNotes][countWorkers] = Double.POSITIVE_INFINITY;
                //   break;
                // }

                int coefZona = calculateZoneCoefficient(
                        nota.getAddress().getZone().getNumber(),
                        gasista.getHomeBase().getId());
                int currCoefGrav = nota.getSeverity();

                long latGasista = gasista.getHomeBase().getAddress().getLatitude();
                long lonGasista = gasista.getHomeBase().getAddress().getLongitude();
                long latNota = nota.getAddress().getLatitude();
                long lonNota = nota.getAddress().getLongitude();
                
                RouteResponse routeResponse = null;
                try {
                    String distancia = OSRMCalculator.getRouteJSON(lonGasista, latGasista, lonNota, latNota);
                    ObjectMapper objectMapper = new ObjectMapper();
                    routeResponse = objectMapper.readValue(distancia, RouteResponse.class);
                } catch (Exception e) {
                    e.printStackTrace();
                }

                int custo = (int) ((routeResponse.getDistance() * coefZona) / currCoefGrav);

                matrixCusto[countNotes][countWorkers] = custo / 100;
                countWorkers++;
            }
            countNotes++;
        }

        // Gerar matriz de preferências para trabalhadores (mp)
        String[][] mp = new String[workers.size()][notes.size()];
        for (int i = 0; i < workers.size(); i++) {
            List<ServiceCost> serviceCosts = new ArrayList<>();

            for (int j = 0; j < notes.size(); j++) {
                serviceCosts.add(new ServiceCost(notesIdList[j], matrixCusto[j][i]));
            }

            // Ordenar serviços por custo (menor custo primeiro)
            serviceCosts.sort(Comparator.comparingDouble(ServiceCost::getCost));

            // Preencher a matriz de preferências do trabalhador
            for (int j = 0; j < notes.size(); j++) {
                mp[i][j] = serviceCosts.get(j).getServiceId();
            }
        }

        // Gerar matriz de preferências para serviços (wp)
        String[][] wp = new String[notes.size()][workers.size()];
        for (int i = 0; i < notes.size(); i++) {
            List<WorkerCost> workerCosts = new ArrayList<>();

            for (int j = 0; j < workers.size(); j++) {
                workerCosts.add(new WorkerCost(workersIdList[j], matrixCusto[i][j]));
            }

            // Ordenar trabalhadores por custo (menor custo primeiro)
            workerCosts.sort(Comparator.comparingDouble(WorkerCost::getCost));

            // Preencher a matriz de preferências do serviço
            for (int j = 0; j < workers.size(); j++) {
                wp[i][j] = workerCosts.get(j).getWorkerId();
            }
        }

        // Execução do algoritmo Gale-Shapley para encontrar as combinações ótimas
        GaleShapley gs = new GaleShapley(workersIdList, notesIdList, mp, wp);
        String[][] matches = gs.calcMatches();

        ArrayList<Allocation> allocations = new ArrayList<>();
        for (String[] couple : matches) {
            Allocation allocation = new Allocation();
            allocation.noteId = notes.get(Integer.parseInt(couple[0])).getNoteId();
            allocation.workerId = Integer.parseInt(couple[1]);
            allocation.noteLocation = notes.get(Integer.parseInt(couple[0])).getAddress();
            allocation.workerLocation = workers.get(Integer.parseInt(couple[1])).getHomeBase().getAddress();
            allocation.cost = matrixCusto[Integer.parseInt(couple[0])][Integer.parseInt(couple[1])];

            allocations.add(allocation);
        }

        // Imprime a matriz de custo em um arquivo para análise
        try {
            FileWriter writer = new FileWriter("matrixCusto_gale_shapley.txt");
            for (int i = 0; i < matrixCusto.length; i++) {
                for (int j = 0; j < matrixCusto[i].length; j++) {
                    writer.write(matrixCusto[i][j] + " ");
                }
                writer.write("\n");
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return allocations;
    }

    /**
     * Calcula o coeficiente de zona para ajustar o custo com base na relação entre a zona do serviço e
     * a zona do trabalhador.
     * 
     * <p>
     * Se o trabalhador pertence à mesma zona do serviço, o coeficiente é 1. Se o trabalhador está em uma zona 
     * relacionada à do serviço, o coeficiente é 2; caso contrário, o coeficiente é 3.
     * </p>
     *
     * @param serviceZone a zona associada ao serviço
     * @param workerZone a zona associada ao trabalhador
     * @return o coeficiente de zona para ajuste do custo
     */
    private int calculateZoneCoefficient(Integer serviceZone, Integer workerZone) {
        List<Integer> relatedZones = zonePersistence.getZonesRelated(serviceZone);
        if (!workerZone.equals(serviceZone)) {
            if (relatedZones.contains(workerZone))
                return 2;
            return 3;
        }
        return 1;
    }

    /**
     * Classe auxiliar para armazenar o custo associado a um serviço, utilizada na geração da matriz de preferências
     * para os trabalhadores.
     */
    class ServiceCost {
        private String serviceId;
        private double cost;

        /**
         * Construtor para inicializar o custo associado a um serviço.
         * 
         * @param serviceId o identificador do serviço
         * @param cost o custo associado
         */
        public ServiceCost(String serviceId, double cost) {
            this.serviceId = serviceId;
            this.cost = cost;
        }

        /**
         * Retorna o identificador do serviço.
         * 
         * @return o identificador do serviço
         */
        public String getServiceId() {
            return serviceId;
        }

        /**
         * Retorna o custo associado ao serviço.
         * 
         * @return o custo
         */
        public double getCost() {
            return cost;
        }
    }

    /**
     * Classe auxiliar para armazenar o custo associado a um trabalhador, utilizada na geração da matriz de preferências
     * para os serviços.
     */
    class WorkerCost {
        private String workerId;
        private double cost;

        /**
         * Construtor para inicializar o custo associado a um trabalhador.
         * 
         * @param workerId o identificador do trabalhador
         * @param cost o custo associado
         */
        public WorkerCost(String workerId, double cost) {
            this.workerId = workerId;
            this.cost = cost;
        }

        /**
         * Retorna o identificador do trabalhador.
         * 
         * @return o identificador do trabalhador
         */
        public String getWorkerId() {
            return workerId;
        }

        /**
         * Retorna o custo associado ao trabalhador.
         * 
         * @return o custo
         */
        public double getCost() {
            return cost;
        }
    }
}
