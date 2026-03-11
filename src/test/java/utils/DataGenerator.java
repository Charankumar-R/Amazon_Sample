package utils;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileOutputStream;

public class DataGenerator {
    public static void main(String[] args) throws Exception {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Categories");

        // Header
        Row row0 = sheet.createRow(0);
        row0.createCell(0).setCellValue("Category");
        row0.createCell(1).setCellValue("SubCategory");
        row0.createCell(2).setCellValue("ProductName");
        row0.createCell(3).setCellValue("Price");

        // Data 1
        Row row1 = sheet.createRow(1);
        row1.createCell(0).setCellValue("Camera");
        row1.createCell(1).setCellValue("Lenses");
        row1.createCell(2).setCellValue("Canon Lens");
        row1.createCell(3).setCellValue("5999");

        // Data 2
        Row row2 = sheet.createRow(2);
        row2.createCell(0).setCellValue("Camera");
        row2.createCell(1).setCellValue("Flashes");
        row2.createCell(2).setCellValue("Sony Flash");
        row2.createCell(3).setCellValue("2999");

        // Data 3
        Row row3 = sheet.createRow(3);
        row3.createCell(0).setCellValue("Mobile and Accessories");
        row3.createCell(1).setCellValue("Smart Watch");
        row3.createCell(2).setCellValue("Apple Watch");
        row3.createCell(3).setCellValue("35999");
        
        // Data 4
        Row row4 = sheet.createRow(4);
        row4.createCell(0).setCellValue("Mobile and Accessories");
        row4.createCell(1).setCellValue("Mobile Broadband Device");
        row4.createCell(2).setCellValue("JioFi"); // Example data
        row4.createCell(3).setCellValue("1999");

        File file = new File("src/test/resources/testdata.xlsx");
        file.getParentFile().mkdirs();
        try (FileOutputStream fos = new FileOutputStream(file)) {
            workbook.write(fos);
        }
        workbook.close();
        System.out.println("Excel file generated successfully at " + file.getAbsolutePath());
    }
}
