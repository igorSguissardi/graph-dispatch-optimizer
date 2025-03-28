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
 * A classe {@code Application} lê arquivos CSV de notas de serviço e home bases,
 * constrói os objetos correspondentes {@link inteli.Service} e {@link inteli.Worker},
 * e executa o cálculo da melhor alocação utilizando o algoritmo húngaro.
 *
 * <p>
 * Esta aplicação demonstra como processar dados CSV, construir os objetos de entrada para
 * o algoritmo de alocação e computar a atribuição ótima.
 * </p>
 */
public class Application {

    /**
     * Um mapeamento de rótulos de gravidade para seus coeficientes inteiros correspondentes.
     */
    private static Map<String, Integer> coefGravidade = new HashMap<>() {
        {
            put("A", 1);
            put("B", 2);
            put("C", 3);
        }
    };

    /**
     * Instância de {@link CalculateBestAllocation} utilizada para computar a alocação ótima de trabalhadores.
     */
    public static CalculateBestAllocation calculateBestAllocation = new CalculateBestAllocation();

    /**
     * O método principal lê arquivos CSV de notas de serviço e home bases, constrói os objetos correspondentes
     * {@link inteli.Service} e {@link inteli.Worker}, e executa o algoritmo de alocação.
     *
     * @param args Argumentos da linha de comando (não utilizados).
     */
    public static void main(String[] args) {
        try {
            int limitMatix = 10; // Limita o número de registros processados para fins de demonstração

            // Lê o arquivo CSV de notas de serviço
            Reader readerNotas = new FileReader("apps/grafo_alg1/data/t_notas_um_ano.csv");
            CSVParser csvNotas = new CSVParser(readerNotas, CSVFormat.DEFAULT.withFirstRecordAsHeader());

            // Lê o arquivo CSV de home bases
            Reader readerHB = new FileReader("apps/grafo_alg1/data/t_home_bases.csv");
            CSVParser csvHB = new CSVParser(readerHB, CSVFormat.DEFAULT.withFirstRecordAsHeader());

            // Cria uma lista para armazenar as notas de serviço
            ArrayList<Service> services = new ArrayList<>();
            
            int contNotas = 0;
            // Processa as notas de serviço a partir do CSV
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
                
                // Cria um novo objeto Service utilizando os dados do CSV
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
             * Constrói um objeto Worker com o nome, região, horário de início, horário de término e a base de atuação.
             *
             * @param name     o nome do trabalhador
             * @param region   a região onde o trabalhador está localizado
             * @param initHour o horário de início do expediente
             * @param endHour  o horário de término do expediente
             * @param homeBase os detalhes da base de atuação do trabalhador
             */
            // Cria uma lista para armazenar os trabalhadores
            ArrayList<inteli.Worker> workers = new ArrayList<>();
            int contWorkers = 0;
            // Processa os dados dos trabalhadores a partir do CSV
            for (var gasista : csvHB) {
                if (contWorkers > limitMatix) {
                    break;
                }
                long latGasista = (long) (Double.parseDouble(gasista.get("LATITUDE")) * 1_000_000);
                long lonGasista = (long) (Double.parseDouble(gasista.get("LONGITUDE")) * 1_000_000);

                LocalTime inicioExpediente = LocalTime.parse(gasista.get("hora_inicio"));
                LocalTime fimExpediente = LocalTime.parse(gasista.get("hora_fim"));

                // Cria um novo objeto Worker utilizando os dados do CSV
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
        
            // Executa o cálculo da melhor alocação utilizando o algoritmo húngaro
            calculateBestAllocation.execute(workers, services);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
