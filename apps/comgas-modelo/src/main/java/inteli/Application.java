package inteli;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.*;
import static java.lang.System.out;

public class Application {

    public static void main(String[] args) {
        try (FileInputStream fis = new FileInputStream("DadosComgas.xlsx")) {
            Workbook workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheetAt(0);
            int linha = 0;
            Row row = sheet.getRow(linha);
            for (int coluna = 0; coluna < 13; coluna++) {
                String valor = row.getCell(coluna).getStringCellValue();
                out.println(valor);
            }
            workbook.close();
        } catch (IOException ex) {
            out.println("Falha ao abrir o arquivo!");
        }
        
    }
}
