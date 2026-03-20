package PracticeSelenium;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AllTest {

    WebDriver driver;
    
    @BeforeClass
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
    }
    
    @Test(priority=1)
    void loginTest() {
        AddToCart lp = new AddToCart(driver);
        lp.set_username("standard_user");
        lp.set_password("secret_sauce");
        lp.btn_click();
        
        Assert.assertEquals(driver.getTitle(), "Swag Labs");
    }

    @Test(priority=2, dependsOnMethods = {"loginTest"})
    void purchaseCheapItemsTest() {
        PurchaseItemPage pPage = new PurchaseItemPage(driver);
        
        pPage.addItemsUnderPrice(100.00); // Filter items
        pPage.clickCart();
        pPage.clickCheckout();
        
        // Using your personal details as requested
        pPage.enterInformation("Priyanshu", "Singh", "254327");
        
        pPage.clickContinue();
        pPage.clickFinish();
        pPage.clickBackHome();
    }
    
    @AfterClass
    void tearDown() throws InterruptedException {
        if (driver != null) {
            Thread.sleep(3000); 
            driver.quit();
        }
    }
}