package flipcartTest;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumTest {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
		
		WebElement searchBox = driver.findElement(By.xpath("//input[@name='q']"));
		searchBox.sendKeys("iphone 15 pro max");
		searchBox.submit();
		
		String mainPage = driver.getWindowHandle();
		System.out.println("Main page = " + mainPage);
		
		driver.findElement(By.className("RG5Slk")).click();
		
		Set<String> allPages = driver.getWindowHandles();
		for(String page : allPages) {
			if(!page.equals(mainPage)) {
				driver.switchTo().window(page);
				break;
			}
		}
		System.out.println(driver.getCurrentUrl());
		
		List<WebElement>products = driver.findElements(By.xpath("//div[@class='grid-formation grid-column-1']"));
		System.out.println(products.size());
		
		for(WebElement product : products) {
			System.out.println(product.getText());
		}

	}

}
