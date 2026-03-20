package AmazonTest;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonLinkTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        
        try {
            driver.get("https://www.amazon.com");
            driver.manage().window().maximize();
            
            // Find all link elements
            List<WebElement> allLinks = driver.findElements(By.tagName("a"));
            System.out.println("Total links found: " + allLinks.size()); // CHANGED: length → size()
            
            int clickableLinks = 0;
            int nonClickableLinks = 0;
            
            for (WebElement link : allLinks) {
                try {
                    if (link.isDisplayed() && link.isEnabled()) {
                        // Try to click the link
                        link.click();
                        Thread.sleep(500); // Small delay
                        
                        // Navigate back if clicked successfully
                        driver.navigate().back();
                        Thread.sleep(500);
                        
                        clickableLinks++;
                        System.out.println("✓ Link clickable: " + 
                            (link.getText().isEmpty() ? link.getAttribute("href") : link.getText()));
                    } else {
                        nonClickableLinks++;
                    }
                } catch (Exception e) {
                    nonClickableLinks++;
                    System.out.println("✗ Link not clickable: " + 
                        (link.getText().isEmpty() ? link.getAttribute("href") : link.getText()));
                }
            }
            
            System.out.println("\nSummary:");
            System.out.println("Clickable links: " + clickableLinks);
            System.out.println("Non-clickable links: " + nonClickableLinks);
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}