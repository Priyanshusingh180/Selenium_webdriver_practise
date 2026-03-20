package Databasetest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;      //  Changed
import java.sql.ResultSet;      //  Changed (ResultSet, not Result)
import java.sql.SQLException;   //  Added for error handling

public class Databaseconnection {

	public static void main(String[] args) throws Exception{
		
		// 1️⃣ Database URL
		String url = "jdbc:mysql://localhost:3306/college";
		
		// 2️⃣ Username & Password
		String username = "root";
		String password = "password";
		
		// 3️⃣ Open connection (Dial the phone)
		Connection con = DriverManager.getConnection(url, username, password);
		System.out.println("connected to database...");
		
		// 4️⃣ Create statement
		Statement stmt = con.createStatement();
		
		// 5️⃣ Execute query
		ResultSet rs = stmt.executeQuery("SELECT * FROM users");
		
		// 6️⃣ Read data
		while(rs.next()) {
			System.out.println(rs.getString("username") + " "+ rs.getString("password"));
		}
		
		// 7️⃣ Close connection
		con.close();

	}

}
