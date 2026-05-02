package com.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.dao.EmployeeDAO;
import com.databse.DatabaseConnection;
import com.pojo.Employee;
import com.pojo.Login;

public class EmployeeDAOImpl implements EmployeeDAO {
	
	private static Connection connection=null;
	private static Statement statement=null;
	private static ResultSet resultSet=null;
	private static PreparedStatement preparedStatement=null;
	private static DatabaseConnection databaseConnection=null;
	
	public EmployeeDAOImpl() {
		databaseConnection = new DatabaseConnection();
	}
	
	@Override
	public boolean addEmployee(Employee employee) {
		String insertEmployeeQuery = "INSERT INTO employee VALUES (?, ?, ?, ?, ?, ?, ?)";
		int rowsAffected = 0;
		boolean isAdded=false;
		try {
			connection = databaseConnection.openConnection();
			preparedStatement = connection.prepareStatement(insertEmployeeQuery);
			preparedStatement.setInt(1, employee.getEmp_id());
			preparedStatement.setString(2, employee.getFirst_name());
			preparedStatement.setString(3, employee.getLast_name());
			preparedStatement.setString(4, employee.getEmail());
			preparedStatement.setString(5, employee.getPost());
			preparedStatement.setString(6, employee.getType());
			preparedStatement.setString(7, employee.getDepartment());
			rowsAffected=preparedStatement.executeUpdate();
			if(rowsAffected>0) {
                System.out.println("Employee added successfully.");
                Login login=new Login();
    			login.setLogin_id(employee.getEmp_id());
    			login.setUsername(employee.getLogin().getUsername());
    			login.setPassword(employee.getLogin().getPassword());
    			login.setEmp_id(employee.getEmp_id());
    			LoginDAOImpl loginDAOImpl=new LoginDAOImpl();
    			boolean login_addedd=loginDAOImpl.addLogin(login);
    			if(login_addedd==true) {
    				isAdded=true;
    			}else {
    				isAdded=false;
    			}
             } else {
            	System.out.println("Failed to add employee.");
            	isAdded=false;
             }
		} catch (SQLException e) {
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
}
