package Databasetest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class logintestDB {

	public static void main(String[] args) throws Exception{
		
				WebDriver driver = new ChromeDriver();
				String url = "jdbc:mysql://localhost:3306/college";
				
				String username = "root";
				String password = "password";
				
				Connection con = DriverManager.getConnection(url, username, password);
				System.out.println("connected to database...");
				
				Statement stmt = con.createStatement();
				
				ResultSet rs = stmt.executeQuery("SELECT * FROM users");

				int count = 1;

				while (rs.next()) {

				    String user = rs.getString("username");
				    String pass = rs.getString("password");

				    System.out.println("Testing login #" + count);
				    System.out.println("Username: " + user);
				    System.out.println("Password: " + pass);

				    driver.get("http://127.0.0.1:5500/login2.html");

				    driver.findElement(By.id("username")).clear();
				    driver.findElement(By.id("password")).clear();

				    driver.findElement(By.id("username")).sendKeys(user);
				    driver.findElement(By.id("password")).sendKeys(pass);

				    driver.findElement(By.id("login")).click();

				    Thread.sleep(2000);   // 👀 SEE the login
				    count++;
				}


				
				// 7️⃣ Close connection
				con.close();

	}

}
