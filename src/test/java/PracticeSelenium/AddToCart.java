package PracticeSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddToCart {

	WebDriver driver;
	
	//1)constructor -> initiate the driver
	public AddToCart(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//2)find elements
	@FindBy (xpath = "//input[@id='user-name']")
	WebElement txt_username;
	
	@FindBy(xpath = "//input[@id='password']")
	WebElement txt_password;
	
	@FindBy (xpath="//input[@id='login-button']")
	WebElement btn_login;
	
	//3)Actions
	public void set_username(String user) {
		txt_username.sendKeys(user);
	}
	
	public void set_password(String pwd) {
		txt_password.sendKeys(pwd);
	}
	
	public void btn_click() {
		btn_login.click();
	}
	
}
