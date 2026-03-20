package day22;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Registration {
    
    WebDriver driver;
    
    @FindBy(id = "firstname")
    WebElement fn;
    
    @FindBy(id = "lastname")
    WebElement ln;
    
    @FindBy(id = "email")
    WebElement em;
    
    @FindBy(id = "password")
    WebElement pw;
    
    @FindBy(id = "gender_male")
    WebElement maleRadio;
    
    @FindBy(id = "gender_female")
    WebElement femaleRadio;
    
    @FindBy(id = "gender_other")
    WebElement otherRadio;
    
    @FindBy(id = "hobby_sports")
    WebElement sportsCheckbox;
    
    @FindBy(id = "hobby_reading")
    WebElement readingCheckbox;
    
    @FindBy(id = "hobby_music")
    WebElement musicCheckbox;
    
    @FindBy(id = "state")  // Fixed: changed from "State" to "state"
    WebElement stateElement;
    
    @FindBy(id = "submitBtn")
    WebElement btn;
    
    public Registration(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    public void testFname(String f) {
        fn.sendKeys(f);
    }
    
    public void enterLastName(String lastName) {
        ln.sendKeys(lastName);
    }
    
    public void enterEmail(String email) {
        em.sendKeys(email);
    }
    
    public void enterPassword(String password) {
        pw.sendKeys(password);
    }
    
    public void selectMaleGender() {
        maleRadio.click();
    }
    
    public void selectFemaleGender() {
        femaleRadio.click();
    }
    
    public void selectOtherGender() {
        otherRadio.click();
    }
    
    // ADDED THIS METHOD (was missing)
    public void selectSportsHobby() {
        if (!sportsCheckbox.isSelected()) {
            sportsCheckbox.click();
        }
    }
    
    public void selectReadingHobby() {
        if (!readingCheckbox.isSelected()) {
            readingCheckbox.click();
        }
    }
    
    public void selectMusicHobby() {
        if (!musicCheckbox.isSelected()) {
            musicCheckbox.click();
        }
    }
    
    public void selectState(String state) {
        Select stateDropdown = new Select(stateElement);
        stateDropdown.selectByVisibleText(state);
    }
    
    public void clickSubmit() {
        btn.click();
    }
    
    
}