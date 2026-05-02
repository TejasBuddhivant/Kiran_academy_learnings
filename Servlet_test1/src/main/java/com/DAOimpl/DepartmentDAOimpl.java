package com.DAOimpl;

import java.sql.SQLException;

import com.DAO.DepartmentDAO;
import com.DatabaseConnection.DoConnection;
import com.pojos.Department;

public class DepartmentDAOimpl implements DepartmentDAO {
DoConnection Dbobj= new DoConnection();

	@Override
	public void addDepartment(Department dept) {
		// TODO Auto-generated method stub
		String Query="insert into department(dept_name,dept_designation)values(?,?)";
		try {
			Dbobj.DoDatabaseConnection();
			Dbobj.prepState=Dbobj.conn.prepareStatement(Query);
			Dbobj.prepState.setString(1, dept.getDept_name());
			Dbobj.prepState.setString(2, dept.getDept_desgnation());
			int noofrows=Dbobj.prepState.executeUpdate();
			System.out.println("No of Rows Effected :"+noofrows);
		}catch (SQLException e) {
			// TODO: handle exception
			System.out.println(e);
		}
	}

}
