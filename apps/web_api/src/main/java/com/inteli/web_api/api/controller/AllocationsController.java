package com.inteli.web_api.api.controller;

import com.hungarian_algorithm.UseCases.CalculateBestAllocation;
import inteli.Address;
import inteli.DTO.Allocation;
import inteli.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileReader;
import java.io.Reader;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;

@RestController()
public class AllocationsController {

    private static Map<String, Integer> coefGravidade = new HashMap<>() {
        {
            put("A", 1);
            put("B", 2);
            put("C", 3);
        }
    };

    public static CalculateBestAllocation calcBestAlocHA = new CalculateBestAllocation();
    public static com.gale_shapley_algorithm.UseCases.CalculateBestAllocation calcBestAlocGS = new com.gale_shapley_algorithm.UseCases.CalculateBestAllocation();

<<<<<<< Updated upstream
    private static final int limitMatix = 6;
=======
    private static final int limitMatix = 2;
>>>>>>> Stashed changes

    @GetMapping("/allocations/hungarian-algorithm")
    public ArrayList<Allocation> HungarianAlgorithm() {
        try {
            Reader readerNotas = new FileReader("apps/data-engineering/data/t_notas_um_ano.csv");
            CSVParser csvNotas = new CSVParser(readerNotas, CSVFormat.DEFAULT.withFirstRecordAsHeader());

            Reader readerHB = new FileReader("apps/data-engineering/data/t_home_bases_atualizado_com_chance.csv");
            CSVParser csvHB = new CSVParser(readerHB, CSVFormat.DEFAULT.withFirstRecordAsHeader());

            ArrayList<Service> services = new ArrayList<>();

            int contNotas = 0;
            for (var nota : csvNotas) {
                if(contNotas > limitMatix) {
                    break;
                }
                long latNota = (long) (Double.parseDouble(nota.get("LATITUDE")) * 1_000_000);
                long lonNota = (long) (Double.parseDouble(nota.get("LONGITUDE")) * 1_000_000);

                int gravidade = 1;

                if (coefGravidade.containsKey(nota.get("Gravidade"))) {
                    gravidade = coefGravidade.get(nota.get("Gravidade"));
                }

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

            /** Worker
             * Constrói um objeto Worker com o nome, região, horário de início, horário de término e a base de atuação especificados.
             *
             * @param name     o nome do trabalhador
             * @param region   a região do trabalhador
             * @param initHour o horário de início do trabalho
             * @param endHour  o horário de término do trabalho
             * @param homeBase a base de atuação do trabalhador
             */
            ArrayList<inteli.Worker> workers = new ArrayList<>();
            int contWorkers = 0;
            for (var gasista : csvHB) {
                if(contWorkers > limitMatix) {
                    break;
                }
                long latGasista = (long) (Double.parseDouble(gasista.get("LATITUDE")) * 1_000_000);
                long lonGasista = (long) (Double.parseDouble(gasista.get("LONGITUDE")) * 1_000_000);

                LocalTime inicioExpediente = LocalTime.parse(gasista.get("hora_inicio"));
                LocalTime fimExpediente = LocalTime.parse(gasista.get("hora_fim"));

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

            return calcBestAlocHA.execute(workers, services);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    @GetMapping("/allocations/gale-shapley")
    public ArrayList<Allocation> GaleShapley() {
        try {
            Reader readerNotas = new FileReader("apps/data-engineering/data/t_notas_um_ano.csv");
            CSVParser csvNotas = new CSVParser(readerNotas, CSVFormat.DEFAULT.withFirstRecordAsHeader());

            Reader readerHB = new FileReader("apps/data-engineering/data/t_home_bases_atualizado_com_chance.csv");
            CSVParser csvHB = new CSVParser(readerHB, CSVFormat.DEFAULT.withFirstRecordAsHeader());

            ArrayList<Service> services = new ArrayList<>();     
            
            int contNotas = 0;
            for (var nota : csvNotas) {
                if(contNotas > limitMatix) {
                    break;
                }
                long latNota = (long) (Double.parseDouble(nota.get("LATITUDE")) * 1_000_000);
                long lonNota = (long) (Double.parseDouble(nota.get("LONGITUDE")) * 1_000_000); 
                 
                int gravidade = 1;
                
                if (coefGravidade.containsKey(nota.get("Gravidade"))) {
                    gravidade = coefGravidade.get(nota.get("Gravidade"));
                }
                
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

            /** WOrker
             * Constrói um objeto Worker com o nome, região, horário de início, horário de término e a base de atuação especificados.
             *
             * @param name     o nome do trabalhador
             * @param region   a região do trabalhador
             * @param initHour o horário de início do trabalho
             * @param endHour  o horário de término do trabalho
             * @param homeBase a base de atuação do trabalhador
             */
            ArrayList<inteli.Worker> workers = new ArrayList<>();
            int contWorkers = 0;
            for (var gasista : csvHB) {
                if(contWorkers > limitMatix) {
                    break;
                }
                long latGasista = (long) (Double.parseDouble(gasista.get("LATITUDE")) * 1_000_000);
                long lonGasista = (long) (Double.parseDouble(gasista.get("LONGITUDE")) * 1_000_000);

                LocalTime inicioExpediente = LocalTime.parse(gasista.get("hora_inicio"));
                LocalTime fimExpediente = LocalTime.parse(gasista.get("hora_fim"));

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
        
            return calcBestAlocGS.execute(workers, services);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }
}
