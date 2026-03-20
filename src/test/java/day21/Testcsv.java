package day21;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testcsv {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://127.0.0.1:5500/login.html");
		String csvFile = "/Users/priyanshukumarsingh/Downloads/Lecture1-Basics/loginData.csv";
		BufferedReader br = new BufferedReader(new FileReader(csvFile));
		String line;
		//br.readLine();
		boolean isFirstLine = true;
		while((line = br.readLine()) != null) {
			if(isFirstLine) {
				isFirstLine = false;
				continue;
			}
		
		String[] data = line.split(",");
		String username = data[0];
		String password = data[1];
		
		driver.findElement(By.id("username")).clear();
		driver.findElement(By.id("password")).clear();
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.id("submit")).click();
		String un = "aaaa";
		if(un.equals(username)) {
			System.out.println("Login Succesful for: "+ username);
		}
		else {
			System.out.println("Login failed for : "+ username);
		}
		
		}
		
		br.close();
		driver.quit();		

	}
	

}
