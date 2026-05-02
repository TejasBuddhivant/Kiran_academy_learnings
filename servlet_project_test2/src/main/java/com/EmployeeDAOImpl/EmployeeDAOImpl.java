package com.EmployeeDAOImpl;

import com.DatabaseConnection.DBConnection;
import com.EmployeeDAO.EmployeeDAO;
import com.EmployeeModel.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeDAOImpl implements EmployeeDAO {
DBConnection DBobj= new DBConnection();
Connection conn=null;
PreparedStatement prepState=null;
ResultSet res= null;
    @Override
    public boolean CheckLogin(Employee emp) {
        String Query="select EmpUserName,EmpPassword from Employee where EmpUserName=? and EmpPassword=?";
        boolean IsLogin=false;
        try {
            conn=DBobj.DoConnection();
            prepState=conn.prepareStatement(Query);
            prepState.setString(1,emp.getEmpUserName().toString());
            prepState.setString(2,emp.getEmpPassword().toString());
           res=prepState.executeQuery();
            System.out.println("login is in process");
           if (res.next()){
               IsLogin=true;
               System.out.println("login successfully");
           }
           else
               IsLogin=false;
        }catch (SQLException e){
            System.out.println(e);
        }finally {
            DBobj.CloseConnection();
        }
        return IsLogin;
    }

//    public static void main(String[] args) {
//        EmployeeDAO emp=new EmployeeDAOImpl();
//        Employee e=new Employee();
//        e.setEmpUserName("tejas");
//        e.setEmpPassword("tejas");
//        boolean l=emp.CheckLogin(e);
//        if (l){
//            System.out.println("login");
//        }
//        else {
//            System.out.println("failed");
//        }
//    }
}
