package day21;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class First_testcase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// 1) Launch browser
		// ChromeDriver driver = new ChromeDriver();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		// 2) open URL
		driver.get("https://demowebshop.tricentis.com");
		
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getPageSource());
		
		//driver.navigate().back();
		driver.navigate().forward();
		
		
	}

}
