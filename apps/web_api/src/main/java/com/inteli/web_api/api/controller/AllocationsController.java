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

/**
 * Controller responsável pelas requisições de alocações utilizando 
 * os algoritmos Hungarian e Gale-Shapley.
 * 
 * <p>
 * Essa classe expõe dois endpoints REST:
 * <ul>
 *   <li>{@code /allocations/hungarian-algorithm}: calcula a alocação utilizando o algoritmo Hungarian.</li>
 *   <li>{@code /allocations/gale-shapley}: calcula a alocação utilizando o algoritmo Gale-Shapley.</li>
 * </ul>
 * </p>
 * 
 * <p>
 * Os dados são lidos de arquivos CSV localizados em <code>apps/data-engineering/data/</code>.
 * Cada endpoint processa os dados para criar listas de serviços e trabalhadores, e então
 * executa o respectivo algoritmo de alocação, retornando uma lista de objetos do tipo {@link inteli.DTO.Allocation}.
 * </p>
 */
@RestController()
public class AllocationsController {

    /**
     * Mapeamento dos coeficientes de gravidade conforme o nível definido.
     * As chaves "A", "B" e "C" representam os níveis de gravidade com valores 1, 2 e 3, respectivamente.
     */
    private static Map<String, Integer> coefGravidade = new HashMap<>() {
        {
            put("A", 1);
            put("B", 2);
            put("C", 3);
        }
    };

    /**
     * Instância do caso de uso para calcular a melhor alocação utilizando o algoritmo Hungarian.
     */
    public static CalculateBestAllocation calcBestAlocHA = new CalculateBestAllocation();
    
    /**
     * Instância do caso de uso para calcular a melhor alocação utilizando o algoritmo Gale-Shapley.
     */
    public static com.gale_shapley_algorithm.UseCases.CalculateBestAllocation calcBestAlocGS = new com.gale_shapley_algorithm.UseCases.CalculateBestAllocation();

    /**
     * Limite para a quantidade de registros processados de cada arquivo CSV.
     */
    private static final int limitMatix = 6;

    /**
     * Endpoint que calcula as alocações utilizando o algoritmo Hungarian.
     * 
     * <p>
     * O método realiza a leitura dos dados de notas e home bases a partir de arquivos CSV,
     * cria as listas de serviços e trabalhadores, e então executa o algoritmo Hungarian para 
     * determinar as melhores alocações.
     * </p>
     *
     * @return uma lista de {@link inteli.DTO.Allocation} resultante da execução do algoritmo Hungarian.
     */
    @GetMapping("/allocations/hungarian-algorithm")
    public ArrayList<Allocation> HungarianAlgorithm() {
        try {
            // Leitura e processamento dos dados de notas
            Reader readerNotas = new FileReader("apps/data-engineering/data/t_notas_um_ano.csv");
            CSVParser csvNotas = new CSVParser(readerNotas, CSVFormat.DEFAULT.withFirstRecordAsHeader());

            
            // Leitura e processamento dos dados de home bases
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

    /**
     * Endpoint que calcula as alocações utilizando o algoritmo Gale-Shapley.
     * 
     * <p>
     * O método realiza a leitura dos dados de notas e home bases a partir de arquivos CSV,
     * cria as listas de serviços e trabalhadores, e então executa o algoritmo Gale-Shapley para 
     * determinar as melhores alocações.
     * </p>
     *
     * @return uma lista de {@link inteli.DTO.Allocation} resultante da execução do algoritmo Gale-Shapley.
     */
    @GetMapping("/allocations/gale-shapley")
    public ArrayList<Allocation> GaleShapley() {
        try {
            // Leitura e processamento dos dados de notas
            Reader readerNotas = new FileReader("apps/data-engineering/data/t_notas_um_ano.csv");
            CSVParser csvNotas = new CSVParser(readerNotas, CSVFormat.DEFAULT.withFirstRecordAsHeader());

            // Leitura e processamento dos dados de home bases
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
