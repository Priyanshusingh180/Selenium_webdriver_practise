package PracticeSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
    public WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        // This initializes all @FindBy elements in child classes
        PageFactory.initElements(driver, this);
    }
}