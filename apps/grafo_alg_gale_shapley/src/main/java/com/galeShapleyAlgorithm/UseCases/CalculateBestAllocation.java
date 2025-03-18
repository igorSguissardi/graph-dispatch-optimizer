package com.hungarian_algorithm.UseCases;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalTime;
import java.util.List;

import com.hungarian_algorithm.Persistence.Zone;
import com.fasterxml.jackson.databind.ObjectMapper;

import inteli.Service;
import inteli.Worker;
import inteli.DTO.RouteResponse;
import inteli.HungarianAlgorithm.HungarianBipartiteMatching;
import inteli.OSRM.OSRMCalculator;

public class CalculateBestAllocation {

  private Zone zonePersistence = new Zone();

  public double[][] execute(List<Worker> workers, List<Service> notes) {
    if (workers.size() != notes.size()) {
      throw new IllegalArgumentException("The number of workers must be equal to the number of notes");
    }

    double[][] matrixCusto = new double[workers.size()][notes.size()];

    int countNotes = 0;
    for (Service nota : notes) {
      LocalTime horaNota = nota.getOccurrenceDate().toLocalTime();

      int countWorkers = 0;
      for (Worker gasista : workers) {
        if (horaNota.isAfter(gasista.getEndHour()) || horaNota.isBefore(gasista.getInitHour())) {
          matrixCusto[countNotes][countWorkers] = Double.POSITIVE_INFINITY;
          break;
        }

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

        matrixCusto[countNotes][countWorkers] = custo;
        countWorkers++;
      }
    }
    //Mudar essa linha para puxar o meu algorítmo novo;
    HungarianBipartiteMatching hbm = new HungarianBipartiteMatching(matrixCusto);
    int[] result = hbm.execute();
    String csvFile = "apps/grafo_alg1/data/allocations.csv";

    // Suponha que você tenha os dados de alocação

    try (FileWriter writer = new FileWriter(csvFile)) {
        // Escrevendo cabeçalho
        writer.append("Nota,Gasista,LatNota,LongNota,LatGas,LongGas\n");

        for (int i = 0; i < notes.size(); i++) {
            writer.append(i + ",") // Número da Nota
                .append(result[i] + ",") // Nome do Gasista
                .append(notes.get(i).getAddress().getLatitude() + ",") // Latitude
                .append(notes.get(i).getAddress().getLongitude() + ",") // Longitude
                .append(workers.get(result[i]).getHomeBase().getAddress().getLatitude() + ",") // Longitude
                .append(workers.get(result[i]).getHomeBase().getAddress().getLatitude() + "\n"); // Longitude
        }

        System.out.println("CSV gerado com sucesso!");
    } catch (IOException e) {
        e.printStackTrace();
    }
    return matrixCusto;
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
