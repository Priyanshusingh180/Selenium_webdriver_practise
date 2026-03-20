package day22;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestRegisteration {  

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        
        driver.get("file:///Users/priyanshukumarsingh/Desktop/html/Registerationform.html");
        driver.manage().window().maximize();
        
        // Create Registration object
        Registration rg = new Registration(driver);
        
        // Fill the registration form
        rg.testFname("Priyanshu kumar");
        rg.enterLastName("Singh");
        rg.enterEmail("priyanshusingh@example.com");
        rg.enterPassword("Password123");
        rg.selectMaleGender();
        rg.selectSportsHobby();  
        rg.selectReadingHobby();
        rg.selectMusicHobby();
        rg.selectState("Madhya Pradesh");
        
        rg.clickSubmit();
        
        // Validate if submit button was clicked
        System.out.println("Registration form submitted!");

        
        
        driver.quit();
    }
}