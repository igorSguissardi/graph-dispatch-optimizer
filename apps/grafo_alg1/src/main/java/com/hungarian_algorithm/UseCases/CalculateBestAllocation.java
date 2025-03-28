package com.hungarian_algorithm.UseCases;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import com.hungarian_algorithm.Persistence.Zone;
import com.fasterxml.jackson.databind.ObjectMapper;
import inteli.Service;
import inteli.Worker;
import inteli.DTO.Allocation;
import inteli.DTO.RouteResponse;
import inteli.HungarianAlgorithm.HungarianBipartiteMatching;
import inteli.OSRM.OSRMCalculator;

/**
 * A classe {@code CalculateBestAllocation} fornece funcionalidades para calcular a alocação ótima
 * de trabalhadores para as notas de serviço utilizando o algoritmo húngaro. A alocação é baseada em vários fatores,
 * como a distância da rota, coeficientes de zona e gravidade do serviço.
 *
 * <p>
 * O processo envolve:
 * <ul>
 *   <li>Construir uma matriz de custos com base nas distâncias das rotas ajustadas pelos coeficientes de zona e pela gravidade do serviço.</li>
 *   <li>Executar o algoritmo húngaro para computar a atribuição ótima.</li>
 *   <li>Criar uma lista de objetos {@link inteli.DTO.Allocation} com os detalhes da atribuição.</li>
 * </ul>
 * </p>
 */
public class CalculateBestAllocation {

  private Zone zonePersistence = new Zone();

  /**
   * Executa o processo de alocação calculando a melhor atribuição entre trabalhadores e notas de serviço.
   *
   * @param workers Uma lista de trabalhadores disponíveis para alocação.
   * @param notes Uma lista de notas de serviço que necessitam de alocação.
   * @return Um {@code ArrayList} de {@link inteli.DTO.Allocation} representando a atribuição ótima.
   * @throws IllegalArgumentException se o número de trabalhadores for diferente do número de notas.
   */
  public ArrayList<Allocation> execute(List<Worker> workers, List<Service> notes) {
    if (workers.size() != notes.size()) {
      throw new IllegalArgumentException("O número de trabalhadores deve ser igual ao número de notas");
    }

    // Cria a matriz de custos e os arrays de identificação correspondentes para trabalhadores e notas.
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
        // Descomente abaixo se restrições de horário devem ser aplicadas.
        // if (horaNota.isAfter(gasista.getEndHour()) || horaNota.isBefore(gasista.getInitHour())) {
        //   matrixCusto[countNotes][countWorkers] = Double.POSITIVE_INFINITY;
        //   break;
        // }

        // Calcula o coeficiente de zona com base na zona do serviço e na zona da base do trabalhador.
        int coefZona = calculateZoneCoefficient(
            nota.getAddress().getZone().getNumber(),
            gasista.getHomeBase().getId());
        int currCoefGrav = nota.getSeverity();

        // Recupera as coordenadas geográficas para o cálculo da rota.
        long latGasista = gasista.getHomeBase().getAddress().getLatitude();
        long lonGasista = gasista.getHomeBase().getAddress().getLongitude();
        long latNota = nota.getAddress().getLatitude();
        long lonNota = nota.getAddress().getLongitude();
        
        // Calcula a distância da rota utilizando o OSRM.
        RouteResponse routeResponse = null;
        try {
          String distancia = OSRMCalculator.getRouteJSON(lonGasista, latGasista, lonNota, latNota);
          ObjectMapper objectMapper = new ObjectMapper();
          routeResponse = objectMapper.readValue(distancia, RouteResponse.class);
        } catch (Exception e) {
          e.printStackTrace();
        }

        // Calcula o custo para a atribuição com base na distância da rota, coeficiente de zona e gravidade.
        int custo = (int) ((routeResponse.getDistance() * coefZona) / currCoefGrav);
        matrixCusto[countNotes][countWorkers] = custo / 100;
        countWorkers++;
      }
      countNotes++;
    }

    // Executa o algoritmo húngaro na matriz de custos.
    HungarianBipartiteMatching hbm = new HungarianBipartiteMatching(matrixCusto);
    int[] result = hbm.execute();
    
    // Constrói a lista de alocações com base no resultado do algoritmo.
    ArrayList<Allocation> allocations = new ArrayList<>();
    for (int i = 0; i < result.length; i++) {
      Allocation allocation = new Allocation();
      allocation.noteId = String.valueOf(i);
      allocation.workerId = result[i];
      allocation.noteLocation = notes.get(i).getAddress();
      allocation.workerLocation = workers.get(result[i]).getHomeBase().getAddress();
      allocation.cost = matrixCusto[i][result[i]];
      allocations.add(allocation);
    }
    
    return allocations;
  }

  /**
   * Calcula um coeficiente de zona que ajusta o custo com base na relação entre a zona do serviço
   * e a zona da base do trabalhador.
   *
   * @param serviceZone O número da zona da nota de serviço.
   * @param workerZone O número da zona da base do trabalhador.
   * @return Um coeficiente inteiro: 1 se as zonas forem iguais, 2 se a zona do trabalhador for relacionada, 3 caso contrário.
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
}
