package DataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadAllRows {

    public static void main(String[] args) throws Exception {

        // Step 1: Excel file path
        File file = new File("/Users/priyanshukumarsingh/Downloads/Lecture1-Basics/Login_Role_Test_Data.xlsx");

        // Step 2: Open Excel file
        FileInputStream fis = new FileInputStream(file);

        // Step 3: Load workbook
        Workbook workbook = new XSSFWorkbook(fis);

        // Step 4: Get first sheet
        Sheet sheet = workbook.getSheetAt(0);

        // Step 5: Find last row number
        int lastRow = sheet.getLastRowNum();

        // Step 6: Loop through all data rows
        for (int i = 1; i <= lastRow; i++) {

            Row row = sheet.getRow(i);

            String username = row.getCell(0).getStringCellValue();
            String password = row.getCell(1).getStringCellValue();
            String role     = row.getCell(2).getStringCellValue();

            System.out.println("Row " + i + " Data:");
            System.out.println(username + " | " + password + " | " + role);
            System.out.println("---------------------");
        }

        // Step 7: Close workbook
        workbook.close();
    }
}
