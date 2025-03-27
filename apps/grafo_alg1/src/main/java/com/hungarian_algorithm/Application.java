package com.hungarian_algorithm;

import java.io.FileReader;
import java.io.Reader;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;

import com.hungarian_algorithm.UseCases.CalculateBestAllocation;

import inteli.Address;
import inteli.Service;

/**
 * The {@code Application} class reads CSV files for service notes and home bases,
 * constructs corresponding {@link inteli.Service} and {@link inteli.Worker} objects,
 * and executes the best allocation calculation using the Hungarian algorithm.
 *
 * <p>
 * This application demonstrates how to process CSV data, build input objects for the
 * allocation algorithm, and compute the optimal assignment.
 * </p>
 */
public class Application {

    /**
     * A mapping of severity labels to their corresponding integer coefficients.
     */
    private static Map<String, Integer> coefGravidade = new HashMap<>() {
        {
            put("A", 1);
            put("B", 2);
            put("C", 3);
        }
    };

    /**
     * Instance of {@link CalculateBestAllocation} used to compute the optimal worker allocation.
     */
    public static CalculateBestAllocation calculateBestAllocation = new CalculateBestAllocation();

    /**
     * The main method reads service notes and home base CSV files, constructs the corresponding
     * {@link inteli.Service} and {@link inteli.Worker} objects, and executes the allocation algorithm.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        try {
            int limitMatix = 10; // Limit the number of records processed for demonstration purposes

            // Read service notes CSV file
            Reader readerNotas = new FileReader("apps/grafo_alg1/data/t_notas_um_ano.csv");
            CSVParser csvNotas = new CSVParser(readerNotas, CSVFormat.DEFAULT.withFirstRecordAsHeader());

            // Read home bases CSV file
            Reader readerHB = new FileReader("apps/grafo_alg1/data/t_home_bases.csv");
            CSVParser csvHB = new CSVParser(readerHB, CSVFormat.DEFAULT.withFirstRecordAsHeader());

            // Create a list to store service notes
            ArrayList<Service> services = new ArrayList<>();
            
            int contNotas = 0;
            // Parse service notes from CSV
            for (var nota : csvNotas) {
                if (contNotas > limitMatix) {
                    break;
                }
                long latNota = (long) (Double.parseDouble(nota.get("LATITUDE")) * 1_000_000);
                long lonNota = (long) (Double.parseDouble(nota.get("LONGITUDE")) * 1_000_000); 
                 
                int gravidade = 1;
                if (coefGravidade.containsKey(nota.get("Gravidade"))) {
                    gravidade = coefGravidade.get(nota.get("Gravidade"));
                }
                
                // Create a new Service object using CSV data
                services.add(new Service(
                    nota.get("DatadaNota"),
                    0,
                    0,
                    0,
                    "rnd", 
                    nota.get("Regio"),
                    "rnd", 
                    gravidade, 
                    new Address( 
                        latNota,
                        lonNota,
                        new inteli.Zone(
                            nota.get("Regio"), 
                            Integer.parseInt(nota.get("CD_ZONA_ATENDIMENTO"))
                        )
                    ),
                    nota.get("IDNota")
                ));
                contNotas++;
            }

            /**
             * Worker
             * Constructs a Worker object with the specified name, region, start time, end time, 
             * and home base information.
             *
             * @param name     the name of the worker
             * @param region   the region where the worker is located
             * @param initHour the start time of the work shift
             * @param endHour  the end time of the work shift
             * @param homeBase the worker's home base details
             */
            // Create a list to store workers
            ArrayList<inteli.Worker> workers = new ArrayList<>();
            int contWorkers = 0;
            // Parse worker data from CSV
            for (var gasista : csvHB) {
                if (contWorkers > limitMatix) {
                    break;
                }
                long latGasista = (long) (Double.parseDouble(gasista.get("LATITUDE")) * 1_000_000);
                long lonGasista = (long) (Double.parseDouble(gasista.get("LONGITUDE")) * 1_000_000);

                LocalTime inicioExpediente = LocalTime.parse(gasista.get("hora_inicio"));
                LocalTime fimExpediente = LocalTime.parse(gasista.get("hora_fim"));

                // Create a new Worker object using CSV data
                workers.add(
                    new inteli.Worker(
                        contWorkers,
                        gasista.get("Nome"),
                        "RMSP",
                        inicioExpediente,
                        fimExpediente,
                        new inteli.Homebase(
                            Integer.parseInt(gasista.get("ZonaHB")),
                            new Address(
                                latGasista,
                                lonGasista,
                                new inteli.Zone(
                                    "RMSP",
                                    Integer.parseInt(gasista.get("ZonaHB"))
                                )
                            )
                        )
                ));
                contWorkers++;
            }
        
            // Execute the allocation calculation using the Hungarian algorithm
            calculateBestAllocation.execute(workers, services);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
