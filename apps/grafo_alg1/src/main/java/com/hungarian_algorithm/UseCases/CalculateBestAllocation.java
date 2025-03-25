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

    HungarianBipartiteMatching hbm = new HungarianBipartiteMatching(matrixCusto);
    int[] result = hbm.execute();
    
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
