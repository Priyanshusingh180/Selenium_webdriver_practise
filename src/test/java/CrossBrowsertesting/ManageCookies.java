package CrossBrowsertesting;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class ManageCookies {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        
        // Using the correct Cookie class
        Cookie nameCookies = new Cookie("namycookies", "hello");
        driver.manage().addCookie(nameCookies);
        driver.navigate().refresh();
        
        System.out.println(nameCookies.getDomain());
        System.out.println(nameCookies.getName());
        System.out.println(nameCookies.getValue());
        System.out.println(nameCookies.getPath());
		
		Set<Cookie> allCookies = driver.manage().getCookies();
		for(Cookie cookie : allCookies)
		{
			System.out.println(cookie.getName() + " = "+ cookie.getValue());
		}

	}

}
