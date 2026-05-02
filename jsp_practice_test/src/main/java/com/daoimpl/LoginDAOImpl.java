package com.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.dao.LoginDAO;
import com.databse.DatabaseConnection;
import com.pojo.Login;

public class LoginDAOImpl implements LoginDAO {
	
	private static Connection connection=null;
	private static Statement statement=null;
	private static ResultSet resultSet=null;
	private static PreparedStatement preparedStatement=null;
	private static DatabaseConnection databaseConnection=null;
	
	public LoginDAOImpl() {
		databaseConnection = new DatabaseConnection();
	}
	
	@Override
	public boolean addLogin(Login login) {
		// TODO Auto-generated method stub
		String insertLoginQuery = "INSERT INTO login VALUES (?,?,?,?)";
		int rowsAffected = 0;
		boolean isAdded=false;
		try {
			connection = databaseConnection.openConnection();
			preparedStatement = connection.prepareStatement(insertLoginQuery);
			preparedStatement.setInt(1, login.getLogin_id());
			preparedStatement.setString(2, login.getUsername());
			preparedStatement.setString(3, login.getPassword());
			preparedStatement.setInt(4, login.getEmp_id());
			rowsAffected=preparedStatement.executeUpdate();
			if (rowsAffected > 0) {
				System.out.println("Login added successfully.");
				isAdded=true;
			} else {
				System.out.println("Failed to add login.");
				isAdded=false;
			}
		}catch(SQLException e) {
            System.out.println(e);
		} finally {
			closeConnection();
		}
		return isAdded;
	}
	
	public static void closeConnection() {
		try {
			if(preparedStatement!=null) {
				preparedStatement.close();
				preparedStatement=null;
			}
			if(resultSet!=null) {
				resultSet.close();
				resultSet=null;
			}
			if(statement!=null) {
				statement.close();
				statement=null;
			}
			if(connection!=null) {
				connection.close();
				connection=null;
			}
			System.out.println("Connection Close");
		}catch(SQLException e) {
			System.out.println(e);
		}
	}

	@Override
	public boolean checkLogin(Login log) {
		// TODO Auto-generated method stub
		String checkLoginQuery = "SELECT username,password FROM login WHERE username = ? AND password = ?";
		boolean isLoginSuccessful = false;
		try {
			connection = databaseConnection.openConnection();
			preparedStatement = connection.prepareStatement(checkLoginQuery);
			preparedStatement.setString(1, log.getUsername());
			preparedStatement.setString(2, log.getPassword());
			resultSet = preparedStatement.executeQuery();
			if (resultSet.next()) {
				// Login successful
				isLoginSuccessful=true;
			} else {
				// Login failed
				isLoginSuccessful=false;
			}
		} catch (SQLException e) {
			System.out.println(e);
		} finally {
			closeConnection();
		}
		return isLoginSuccessful;
	}
}
