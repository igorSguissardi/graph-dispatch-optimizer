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

public class CalculateBestAllocation {

  private Zone zonePersistence = new Zone();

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

    GaleShapley gs = new GaleShapley(workersIdList, notesIdList, mp, wp);
    String[][] matches = gs.calcMatches();

    ArrayList<Allocation> allocations = new ArrayList<>();
    for (String[] couple: matches) {
      Allocation allocation = new Allocation();
      allocation.noteId = notes.get(Integer.parseInt(couple[0])).getNoteId();
      allocation.workerId = Integer.parseInt(couple[1]);
      allocation.noteLocation = notes.get(Integer.parseInt(couple[0])).getAddress();
      allocation.workerLocation = workers.get(Integer.parseInt(couple[1])).getHomeBase().getAddress();
      allocation.cost = matrixCusto[Integer.parseInt(couple[0])][Integer.parseInt(couple[1])];

      allocations.add(allocation);
    }

    // imprime matriz de custo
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

  // Classes auxiliares para armazenar custos e IDs
  class ServiceCost {
    private String serviceId;
    private double cost;

    public ServiceCost(String serviceId, double cost) {
        this.serviceId = serviceId;
        this.cost = cost;
    }

    public String getServiceId() {
        return serviceId;
    }

    public double getCost() {
        return cost;
    }
  }

  class WorkerCost {
    private String workerId;
    private double cost;

    public WorkerCost(String workerId, double cost) {
        this.workerId = workerId;
        this.cost = cost;
    }

    public String getWorkerId() {
        return workerId;
    }

    public double getCost() {
        return cost;
    }
  }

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
