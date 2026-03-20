package CrossBrowsertesting;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Cookie;

public class LoginWithCookies {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        
        // Step 1: Login and save cookies
        driver.get("https://demo-site.com/login");
        
        // Perform login
        driver.findElement(By.id("username")).sendKeys("testuser");
        driver.findElement(By.id("password")).sendKeys("password123");
        driver.findElement(By.id("login-btn")).click();
        
        // Save cookies after login
        Set<Cookie> loginCookies = driver.manage().getCookies();
        System.out.println("Saved " + loginCookies.size() + " cookies after login");
        
        // Step 2: Close browser
        driver.quit();
        
        // Step 3: Reopen browser and restore session
        WebDriver driver2 = new ChromeDriver();
        driver2.get("https://demo-site.com"); // Go to any page
        
        // Add all saved cookies
        for(Cookie cookie : loginCookies) {
            driver2.manage().addCookie(cookie);
        }
        
        // Refresh to apply cookies
        driver2.navigate().refresh();
        
        // Now you should be logged in!
        
        driver2.quit();
    }
}
