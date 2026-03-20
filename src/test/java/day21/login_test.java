package day21;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class login_test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
		WebElement t1 = driver.findElement(By.id("user-name"));
		WebElement t2 = driver.findElement(By.id("password"));
		WebElement b1 = driver.findElement(By.id("login-button"));
		
		t1.sendKeys("standard_user");
		t2.sendKeys("secret_sauce");
		b1.click();
		
		WebElement p1 = driver.findElement(By.linkText("Sauce Lab Backpack"));
		p1.click();

	}

}
