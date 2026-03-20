package DataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Read_Excel2 {

    public static void main(String[] args) throws Exception {

        File file = new File("/Users/priyanshukumarsingh/Downloads/Lecture1-Basics/Login_Test_Data.xlsx");
        FileInputStream fis = new FileInputStream(file);

        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheetAt(0);

        Row row = sheet.getRow(1);

        DataFormatter formatter = new DataFormatter();

        String testCaseId = formatter.formatCellValue(row.getCell(0));
        String username   = formatter.formatCellValue(row.getCell(1));
        String password   = formatter.formatCellValue(row.getCell(2));
        String expected   = formatter.formatCellValue(row.getCell(3));

        System.out.println(testCaseId);
        System.out.println(username);
        System.out.println(password);
        System.out.println(expected);

        workbook.close();
        fis.close();
    }
}
