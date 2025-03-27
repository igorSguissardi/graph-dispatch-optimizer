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
 * The {@code CalculateBestAllocation} class provides functionality to calculate the optimal allocation 
 * of workers to service notes using the Hungarian algorithm. The allocation is based on several factors, 
 * such as route distance, zone coefficients, and service severity.
 *
 * <p>
 * The process involves:
 * <ul>
 *   <li>Building a cost matrix based on route distances adjusted by zone coefficients and service severity.</li>
 *   <li>Executing the Hungarian algorithm to compute the optimal assignment.</li>
 *   <li>Creating a list of {@link inteli.DTO.Allocation} objects with the assignment details.</li>
 * </ul>
 * </p>
 */
public class CalculateBestAllocation {

  private Zone zonePersistence = new Zone();

  /**
   * Executes the allocation process by computing the best assignment between workers and service notes.
   *
   * @param workers A list of workers available for allocation.
   * @param notes A list of service notes that require assignment.
   * @return An {@code ArrayList} of {@link inteli.DTO.Allocation} representing the optimal assignment.
   * @throws IllegalArgumentException if the number of workers is not equal to the number of notes.
   */
  public ArrayList<Allocation> execute(List<Worker> workers, List<Service> notes) {
    if (workers.size() != notes.size()) {
      throw new IllegalArgumentException("The number of workers must be equal to the number of notes");
    }

    // Create cost matrix and corresponding id arrays for workers and notes.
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
        // Uncomment below if time constraints must be applied.
        // if (horaNota.isAfter(gasista.getEndHour()) || horaNota.isBefore(gasista.getInitHour())) {
        //   matrixCusto[countNotes][countWorkers] = Double.POSITIVE_INFINITY;
        //   break;
        // }

        // Calculate zone coefficient based on the service zone and worker's home base zone.
        int coefZona = calculateZoneCoefficient(
            nota.getAddress().getZone().getNumber(),
            gasista.getHomeBase().getId());
        int currCoefGrav = nota.getSeverity();

        // Retrieve geographical coordinates for route calculation.
        long latGasista = gasista.getHomeBase().getAddress().getLatitude();
        long lonGasista = gasista.getHomeBase().getAddress().getLongitude();
        long latNota = nota.getAddress().getLatitude();
        long lonNota = nota.getAddress().getLongitude();
        
        // Calculate route distance using OSRM.
        RouteResponse routeResponse = null;
        try {
          String distancia = OSRMCalculator.getRouteJSON(lonGasista, latGasista, lonNota, latNota);
          ObjectMapper objectMapper = new ObjectMapper();
          routeResponse = objectMapper.readValue(distancia, RouteResponse.class);
        } catch (Exception e) {
          e.printStackTrace();
        }

        // Calculate cost for the assignment based on route distance, zone coefficient and severity.
        int custo = (int) ((routeResponse.getDistance() * coefZona) / currCoefGrav);
        matrixCusto[countNotes][countWorkers] = custo / 100;
        countWorkers++;
      }
      countNotes++;
    }

    // Execute the Hungarian algorithm on the cost matrix.
    HungarianBipartiteMatching hbm = new HungarianBipartiteMatching(matrixCusto);
    int[] result = hbm.execute();
    
    // Build the list of allocations based on the result of the algorithm.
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
   * Calculates a zone coefficient that adjusts the cost based on the relationship between the service zone 
   * and the worker's zone.
   *
   * @param serviceZone The zone number of the service note.
   * @param workerZone The zone number of the worker's home base.
   * @return An integer coefficient: 1 if the zones match, 2 if the worker's zone is related, 3 otherwise.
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
