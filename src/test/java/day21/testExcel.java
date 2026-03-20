package day21;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.poi.openxml4j.opc.OPCPackage;


public class testExcel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		OPCPackage pkg = OPCPackage("E://");
		XSSFWorkbook workbook = new XSSFWorkbook(pkg);
		Sheet sheet = workbook.getSheetAt(0);
		for(int i=1; i<=sheet.getLastRowNum(); i++) {
			Row row = sheet
		}

	}

}
