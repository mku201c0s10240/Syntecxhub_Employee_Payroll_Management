package employee_payroll_management;

import java.sql.*;

public class Employee_Connection {

	public static final String url="jdbc:mysql://localhost:3306/syntecxhub1";
	public static final String user="root";
	public static final String password="Nagaraj@2003";
	
	public static Connection empConnection() {
		try {
			return DriverManager.getConnection(url, user, password);
			
		}catch(Exception e) {
			System.out.println("Database connection is failed");
			return null;
		}
		
		
	}
}
