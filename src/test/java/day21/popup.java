package day21;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class popup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub , alert, confirm, prompt, authentication popup
		WebDriver driver = new ChromeDriver();
		String username = "admin";
		String password = "admin";
		String URL = "https://"+username+":"+password+"@"+"the-internet.herokuapp.com/basic_auth";
		
		driver.get(URL);
		System.out.print("page title : " + driver.getTitle());
		
		//driver.quit();

	}

}
