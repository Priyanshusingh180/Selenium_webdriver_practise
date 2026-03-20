package PracticeSelenium;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PurchaseItemPage extends BasePage {

    public PurchaseItemPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(className = "inventory_item_price")
    List<WebElement> allPrices;

    @FindBy(css = "button.btn_inventory")
    List<WebElement> allAddButtons;
    
    @FindBy(className = "shopping_cart_link")
    WebElement cart;
    
    @FindBy(id = "checkout")
    WebElement checkoutBtn;

    @FindBy(id = "first-name")
    WebElement firstName;
    
    @FindBy(id = "last-name")
    WebElement lastName;
    
    @FindBy(id = "postal-code")
    WebElement postalCode;
    
    @FindBy(id = "continue")
    WebElement continueBtn;
    
    @FindBy(id = "finish")
    WebElement finishBtn;
    
    @FindBy(id = "back-to-products")
    WebElement backHomeBtn;

    // Logic to filter items by price
    public void addItemsUnderPrice(double maxPrice) {
        for (int i = 0; i < allPrices.size(); i++) {
            String priceText = allPrices.get(i).getText().replace("$", "");
            double priceValue = Double.parseDouble(priceText);

            if (priceValue < maxPrice) {
                allAddButtons.get(i).click();
                System.out.println("Added item worth: $" + priceValue);
            }
        }
    }
    
    public void clickCart() { cart.click(); }
    public void clickCheckout() { checkoutBtn.click(); }
    
    public void enterInformation(String user, String lName, String code) {
        firstName.sendKeys(user);
        lastName.sendKeys(lName);
        postalCode.sendKeys(code);
    }
    
    public void clickContinue() { continueBtn.click(); }
    public void clickFinish() { finishBtn.click(); }
    public void clickBackHome() { backHomeBtn.click(); }
}