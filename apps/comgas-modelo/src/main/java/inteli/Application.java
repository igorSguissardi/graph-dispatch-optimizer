package inteli;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.csv.*;

import static java.lang.System.out;

public class Application {

    public static void main(String[] args) {
        int maxRegister = 100;
        try (Reader reader = new FileReader("apps/comgas-modelo/data/t_notas_um_ano.csv");
            CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader())) {

            int count = 0;
            for (CSVRecord record : csvParser) {
                if(count >= maxRegister) break;
                System.out.println("LATITUDE: " + record.get("LATITUDE") + " - LONGITUDE: " + record.get("LONGITUDE"));
                count++;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static List<Worker> instantiateWorkers() {
        try (FileInputStream fis = new FileInputStream("apps/comgas-modelo/DadosComgas.xlsx")) {
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheetAt(0);

            Iterator<Row> rowIterator = sheet.iterator();
            if (!rowIterator.hasNext()) {
                System.out.println("Planilha vazia!");
                throw new IllegalArgumentException("Planilha vazia!");
            }

            // Lendo cabeçalho
            Row headerRow = rowIterator.next();
            Map<String, Integer> colunaIndice = new HashMap<>();
            for (Cell cell : headerRow) {
                colunaIndice.put(cell.getStringCellValue(), cell.getColumnIndex());
            }

            // Lista para armazenar as notas fiscais
            List<Worker> workers = new ArrayList<>();

            // Lendo os dados das linhas restantes
            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                if(row.getCell(colunaIndice.get("Nome")) == null) { continue; }
                String nome = getCellValueAsString(row.getCell(colunaIndice.get("Nome")));
                String region = getCellValueAsString(row.getCell(colunaIndice.get("Núcleo")));
                int zone = (int) getCellValueAsDouble(row.getCell(colunaIndice.get("Zona HB")));
                String street = getCellValueAsString(row.getCell(colunaIndice.get("Home Base")));
                String timeRange = getCellValueAsString(row.getCell(colunaIndice.get("Horário de trabalho")));

                ArrayList<Long> unixTimes = convertUnix(timeRange);

                // Converter para timestamp Unix (segundos desde 1970)
                long initUnix = unixTimes.get(0);
                long endUnix = unixTimes.get(1);

                Worker worker = new Worker(
                    nome, 
                    region, 
                    initUnix, 
                    endUnix, 
                    new Homebase(
                        zone, 
                        new Address(
                            100, 
                            100, 
                            street, 
                            region, 
                            new Zone(
                                region, 
                                zone
                            )
                        )
                    )
                );
                workers.add(worker);
            }

            workbook.close();
            return workers;
        } catch (IOException ex) {
            System.out.println("Falha ao abrir o arquivo: " + ex.getMessage());
        }
        return null;
    }

    private static String getCellValueAsString(Cell cell) {
        if (cell == null) return "";
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue();
            case NUMERIC -> String.valueOf(cell.getNumericCellValue());
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            case FORMULA -> cell.getCellFormula();
            default -> "";
        };
    }

    private static double getCellValueAsDouble(Cell cell) {
        if (cell == null) return 0.0;
        return switch (cell.getCellType()) {
            case NUMERIC -> cell.getNumericCellValue();
            case STRING -> {
                try {
                    yield Double.parseDouble(cell.getStringCellValue());
                } catch (NumberFormatException e) {
                    yield 0.0;
                }
            }
            default -> 0.0;
        };
    }

    private static ArrayList<Long> convertUnix(String timeRange) {
        timeRange = timeRange.replace("h", "");
        String[] parts = timeRange.split(" às ");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        LocalTime initTime = LocalTime.parse(parts[0], formatter);
        LocalTime endTime = LocalTime.parse(parts[1], formatter);

        LocalDate today = LocalDate.now();
        LocalDateTime initDateTime = LocalDateTime.of(today, initTime);
        LocalDateTime endDateTime = LocalDateTime.of(today, endTime);
        ArrayList<Long> times = new ArrayList<Long>();

        times.add(initDateTime.toEpochSecond(ZoneOffset.UTC));
        times.add(endDateTime.toEpochSecond(ZoneOffset.UTC));
        return times;
    }
}
