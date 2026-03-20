package CrossBrowsertesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class CrossBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = null;
		driver = new FirefoxDriver();
		
		driver.get("https://www.selenium.dev/selenium/web/web-form.html");
		
		driver = new ChromeDriver();
		
		driver.get("https://www.selenium.dev/selenium/web/web-form.html");
		
		driver = new InternetExplorerDriver();
		
		driver.get("https://www.selenium.dev/selenium/web/web-form.html");
		
		

	}

}
