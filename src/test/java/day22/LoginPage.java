package day22;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	By uname = By.id("username");
	By pass = By.id("password");
	By login = By.id("loginbtn");
	LoginPage(WebDriver driver)
	{
		this.driver = driver;
	}
	public void username()
	{
		driver.findElement(uname).sendKeys("admin");
	}
	public void password()
	{
		driver.findElement(pass).sendKeys("admin");
	}
	public void Lgnbtn()
	{
		driver.findElement(login).click();
	}

}
