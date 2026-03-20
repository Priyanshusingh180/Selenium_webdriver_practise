package day21;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        
        // 1. ID (Most preferred)
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        
        // 2. Name
        driver.findElement(By.name("password")).sendKeys("secret_sauce");
        
        // 3. Class Name
        driver.findElement(By.className("submit-button")).click();
        
        // 4. Tag Name
        List<WebElement> links = driver.findElements(By.tagName("a"));
        int count = links.size();
        System.out.println("Number of anchor tags are "+count);
        
        // 5. Link Text (Exact match)
        driver.findElement(By.linkText("Sauce Labs Backpack")).click();
        

//        
//        driver.quit();
    }
}
