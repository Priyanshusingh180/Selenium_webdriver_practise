package Day40_practise;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

// Excel file --> workbooks --> sheets --> rows --> cells

public class Readingdatafromexcel {

	public static void main(String args[]) throws IOException {
		
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"/test-data/testdata.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		
		int totalrows = sheet.getLastRowNum();
		
		int totalcells = sheet.getRow(1).getLastCellNum();
		
		System.out.println("Total row = "+totalrows);
		System.out.println("Total columns = "+totalcells);
		
		for(int r=0; r<=totalrows; r++) 
		{
			XSSFRow currentrow = sheet.getRow(r);
			
			for(int c=0; c<totalcells; c++) {
				
				//currentrow.getCell(c).toString();
				
				XSSFCell cell = currentrow.getCell(c);
				
				System.out.print(cell.toString()+"\t");
			}
			System.out.println();
		}
		
		workbook.close();
		file.close();
		
	}
}
