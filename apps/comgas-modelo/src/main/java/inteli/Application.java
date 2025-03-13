package inteli;

import inteli.DTO.*;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.GraphDatabase;
import org.neo4j.driver.QueryConfig;

import com.fasterxml.jackson.databind.ObjectMapper;

import inteli.DTO.RouteResponse;
import inteli.HungarianAlgorithm.HungarianBipartiteMatching;
import inteli.OSRM.OSRMCalculator;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.apache.commons.csv.*;

import static java.lang.System.out;

public class Application {

    static String dbUri = "neo4j://localhost";
    static String dbUser = "neo4j";
    static String dbPassword = "123abc!@#";
    static Map<String, Integer> coefGravidade = new HashMap<>() {
        {
            put("A", 1);
            put("B", 2);
            put("C", 3);
        }
    };

    public static void main(String[] args) {
        int maxNotes = 4;
        int maxWorkers = 4;
        double[][] matrixCusto = new double[maxNotes][maxWorkers];

        try (var driver = GraphDatabase.driver(dbUri, AuthTokens.basic(dbUser, dbPassword))) {
            Reader readerNotas = new FileReader("apps/comgas-modelo/data/t_notas_um_ano.csv");
            CSVParser csvNotas = new CSVParser(readerNotas, CSVFormat.DEFAULT.withFirstRecordAsHeader());

            Reader readerHB = new FileReader("apps/comgas-modelo/data/t_home_bases.csv");
            CSVParser csvHB = new CSVParser(readerHB, CSVFormat.DEFAULT.withFirstRecordAsHeader());

            int countNotes = 0;
            for (CSVRecord nota : csvNotas) {
                if (countNotes >= maxNotes) break;
                int countWorkers = 0;

                DateTimeFormatter isoFormatter = DateTimeFormatter.ISO_DATE_TIME;
                ZonedDateTime dateTime = ZonedDateTime.parse(nota.get("DatadaNota"), isoFormatter);
                LocalTime horaNota = dateTime.toLocalTime();  

                for (CSVRecord gasista : csvHB) {
                    if (countWorkers >= maxWorkers) break;

                    List<Integer> relatedZones = new ArrayList<>();

                    LocalTime inicioExpediente = LocalTime.parse(gasista.get("hora_inicio"));
                    LocalTime fimExpediente = LocalTime.parse(gasista.get("hora_fim"));

                    // if(horaNota.isAfter(inicioExpediente) || horaNota.isBefore(fimExpediente)) {
                    //     matrixCusto[countNotes][countWorkers] = Double.POSITIVE_INFINITY;
                    //     break;
                    // }

                    String query = "MATCH (:Zone {id: $zoneId})-[:HAS_CURRENCY]->(related:Zone) RETURN related.id AS id";
                    var result = driver.executableQuery(query)
                            .withParameters(Map.of("zoneId", Integer.parseInt(nota.get("CD_ZONA_ATENDIMENTO"))))
                            .withConfig(QueryConfig.builder().withDatabase("workerassignment").build())
                            .execute();

                    var records = result.records();
                    records.forEach(record -> {
                        relatedZones.add(record.get("id").asInt());
                    });

                    int coefZona = 1;
                    if (!gasista.get("ZonaHB").equals(nota.get("CD_ZONA_ATENDIMENTO"))) {
                        if(relatedZones.contains(Integer.parseInt(gasista.get("ZonaHB")))) {
                            coefZona = 2;
                        } else {
                            coefZona = 3;
                        }
                    }

                    long latGasista = (long) (Double.parseDouble(gasista.get("LATITUDE")) * 1_000_000);
                    long lonGasista = (long) (Double.parseDouble(gasista.get("LONGITUDE")) * 1_000_000);
                    long latNota = (long) (Double.parseDouble(nota.get("LATITUDE")) * 1_000_000);
                    long lonNota = (long) (Double.parseDouble(nota.get("LONGITUDE")) * 1_000_000);

                    RouteResponse routeResponse = null;

                    try {
                        String distancia = OSRMCalculator.getRouteJSON(lonGasista, latGasista, lonNota, latNota);
                        ObjectMapper objectMapper = new ObjectMapper();
                        routeResponse = objectMapper.readValue(distancia, RouteResponse.class);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    int currGrav = coefGravidade.get(nota.get("Gravidade"));

                    int custo = (int) ((routeResponse.getDistance() * coefZona) / currGrav);

                    matrixCusto[countNotes][countWorkers] = custo;
                    countWorkers++;
                }
                countNotes++;
            }

            HungarianBipartiteMatching hbm = new HungarianBipartiteMatching(matrixCusto);
            int[] result = hbm.execute();
            
            CSVRecord[] notas = csvNotas.getRecords().toArray(new CSVRecord[0]);
            CSVRecord[] workers = csvHB.getRecords().toArray(new CSVRecord[0]);
            String csvFile = "apps/comgas-modelo/data/allocations.csv";

            // Suponha que você tenha os dados de alocação

            try (FileWriter writer = new FileWriter(csvFile)) {
                // Escrevendo cabeçalho
                writer.append("Nota,Gasista,LatNota,LongNota,LatGas,LongGas\n");

                for (int i = 0; i < maxNotes; i++) {
                    writer.append(i + ",") // Número da Nota
                        .append(result[i] + ",") // Nome do Gasista
                        .append(notas[i].get("LATITUDE") + ",") // Latitude
                        .append(notas[i].get("LONGITUDE") + ",") // Longitude
                        .append(workers[result[i]].get("LATITUDE") + ",") // Longitude
                        .append(workers[result[i]].get("LONGITUDE") + "\n"); // Longitude
                }

                System.out.println("CSV gerado com sucesso!");
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
