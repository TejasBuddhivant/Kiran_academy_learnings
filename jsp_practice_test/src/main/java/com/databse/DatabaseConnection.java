package com.databse;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConnection {
	private static String driver_class="com.mysql.cj.jdbc.Driver";
	private static String database_url="jdbc:mySQL://localhost:3306/";
	private static String databse_name="jsp_employee";
	private static String username="root";
	private static String password="Reva";
	private static Connection connection=null;
	
	public DatabaseConnection() {
		super();
	}
	
	public Connection openConnection() {
		try {
			Class.forName(driver_class);
			connection = java.sql.DriverManager.getConnection(database_url + databse_name, username, password);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return connection;
	}
}
