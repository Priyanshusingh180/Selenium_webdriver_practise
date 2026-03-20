package day21;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class technocrats_login {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://onlinefeestechnocrats.in/");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Online Tuition Fee Payment & No Dues Request")).click();
		
		WebElement t1 = driver.findElement(By.id("Login1_UserName"));
		WebElement t2 = driver.findElement(By.id("Login1_Password"));
		WebElement t3 = driver.findElement(By.id("Login1_LoginButton"));
		t1.sendKeys("0191CS221153");
		t2.sendKeys("18062004");
		t3.click();
		
		
		
		//String WindowHandler = driver.getWindowHandle();
		//System.out.println(WindowHandler);
		
		//List<WebElement> alllinks = driver.findElement(By.xpath("//a"));
		//System.out.print("All links are = "+alllinks);
		

	}

}
