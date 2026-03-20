package day21;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate_pages {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://technocratsgroup.edu.in");
		
		driver.findElement(By.xpath("//div[@class='top_bar_contact_item']//a[normalize-space()='Blog']")).click();
		
		driver.navigate().to("https://technocratsgroup.edu.in/blog/");
		driver.findElement(By.xpath("//a[normalize-space()='The Town Hall Meetings']")).click();
		
		driver.navigate().to("https://technocratsgroup.edu.in/blog/");
		driver.navigate().to("https://technocratsgroup.edu.in/");

	}

}
