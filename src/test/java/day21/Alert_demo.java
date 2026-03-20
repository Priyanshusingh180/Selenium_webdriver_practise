package day21;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.automationtesting.in/Alerts.html");
		WebElement t1 = driver.findElement(By.xpath("//button[@class='btn btn-danger']"));
		t1.click();
		

		Alert alert = driver.switchTo().alert();
		
		String alertText = alert.getText();
		System.out.print("Alert text : "+alertText);
		
		alert.accept();
		
		//driver.switchTo().alert().dismiss();
		
		//String s = driver.switchTo().alert().getText();
	}

}
