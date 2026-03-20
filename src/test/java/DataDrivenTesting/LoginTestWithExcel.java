package DataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTestWithExcel {

    public static void main(String[] args) throws Exception {

        // Step 1: Setup ChromeDriver
        WebDriver driver = new ChromeDriver();

        // Step 2: Open login page
        driver.get("http://127.0.0.1:5500/login2.html");

        // Step 3: Open Excel
        FileInputStream fis = new FileInputStream("/Users/priyanshukumarsingh/Downloads/Lecture1-Basics/test_data.xlsx");
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheetAt(0);

        int lastRow = sheet.getLastRowNum();

        // Step 4: Loop through Excel rows
        for (int i = 2; i <= lastRow; i++) {

            Row row = sheet.getRow(i);

            String username = row.getCell(0).toString();
            String password = row.getCell(1).toString();

            // Step 5: Enter username
            driver.findElement(By.id("username")).clear();
            driver.findElement(By.id("username")).sendKeys(username);

            // Step 6: Enter password
            driver.findElement(By.id("password")).clear();
            driver.findElement(By.id("password")).sendKeys(password);

            // Step 7: Click login
            driver.findElement(By.tagName("button")).click();

            Thread.sleep(2000);
        }

        // Step 8: Close everything
        workbook.close();
        driver.quit();
    }
}
