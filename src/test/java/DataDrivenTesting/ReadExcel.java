package DataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {

	public static void main(String[] args) throws Exception {
		
		// 1) excel file location
		File file = new File("/Users/priyanshukumarsingh/Downloads/Lecture1-Basics/Login_Test_Data.xlsx");

		// 2) open file
		FileInputStream fis = new FileInputStream(file);
		
		// 3) open excel workbook
		Workbook workbook = new XSSFWorkbook(fis);
		
		// 4) get first sheet
		Sheet sheet = workbook.getSheetAt(0);
		
		// 5) get row (row index start from 0)
		Row row = sheet.getRow(1);
		
		// Step 6: Get cell (Cell index starts from 0)
        Cell cell = row.getCell(2);
        
     // Step 7: Print cell value
        System.out.println(cell.getStringCellValue());
	}

}
