package DataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelRow {

    public static void main(String[] args) throws Exception {

        // Step 1: Excel file path
        File file = new File("/Users/priyanshukumarsingh/Downloads/Lecture1-Basics/Login_Test_Data.xlsx");

        // Step 2: Open Excel file
        FileInputStream fis = new FileInputStream(file);

        // Step 3: Load workbook
        Workbook workbook = new XSSFWorkbook(fis);

        // Step 4: Get first sheet
        Sheet sheet = workbook.getSheetAt(0);

        // Step 5: Get row 1 (admin row)
        Row row = sheet.getRow(1);

        // Step 6: Read cells from row
        String username = row.getCell(1).getStringCellValue();
        String password = row.getCell(2).getStringCellValue();

        // Step 7: Print values
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        // Step 8: Close workbook
        workbook.close();
    }
}
