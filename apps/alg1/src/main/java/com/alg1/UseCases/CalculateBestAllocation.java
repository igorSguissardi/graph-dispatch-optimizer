package com.alg1.UseCases;

import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alg1.Persistence.Zone;
import com.fasterxml.jackson.databind.ObjectMapper;

import inteli.Service;
import inteli.Worker;
import inteli.DTO.RouteResponse;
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
