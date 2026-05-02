package com.EmployeeDAOImpl;

import com.DatabaseConnection.DBConnection;
import com.EmployeeDAO.AdminDAO;
import com.EmployeeModel.Admin;
import com.EmployeeModel.Employee;

import java.sql.*;
import java.util.ArrayList;

public class AdminDAOImpl implements AdminDAO {
    DBConnection DBobj= new DBConnection();
    Connection conn=null;
    PreparedStatement prepState=null;
    Statement state=null;
    ResultSet res=null;
    ArrayList<Employee> list= new ArrayList<>();

    @Override
    public boolean CheckAdminLogin(Admin admin) {
        String Query="select AdUserName,AdPassword from admin where AdUserName=? and AdPassword=?";
        boolean IsLogin=false;
        try {
            conn=DBobj.DoConnection();
            prepState=conn.prepareStatement(Query);
            prepState.setString(1,admin.getAdUserName().toString());
            prepState.setString(2,admin.getAdPassword().toString());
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

    @Override
    public boolean AddNewEmployee(Employee emp) {
String Query="INSERT INTO employee (EmpName, EmpDesignation, EmpSalary, EmpUserName, EmpPassword) VALUES (?, ?, ?, ?, ?)";
boolean result=false;
try{
    conn=DBobj.DoConnection();
    prepState=conn.prepareStatement(Query);
    prepState.setString(1,emp.getEmpName().toString());
    prepState.setString(2,emp.getEmpDesignation().toString());
    prepState.setDouble(3,emp.getEmpSalary());
    prepState.setString(4,emp.getEmpUserName().toString());
    prepState.setString(5,emp.getEmpPassword().toString());
    int rows=prepState.executeUpdate();
    if (rows>0 && rows<2){
        result=true;
    }
    else
        result=false;
}catch (SQLException e){
    System.out.println(e);
}finally {
    DBobj.CloseConnection();
}
        return result;
    }

    @Override
    public int DeleteEmploye(int empID) {
    String Query="delete from employee where EmpNo=?";
    int rowEffected=0;
    try {
conn=DBobj.DoConnection();
prepState=conn.prepareStatement(Query);
prepState.setInt(1,empID);
rowEffected=prepState.executeUpdate();
        System.out.println("recorded deleted successfully rows Effected"+rowEffected);
    }
    catch (SQLException e){
        System.out.println(e);
    }finally {
        DBobj.CloseConnection();
    }
        return rowEffected;
    }

    @Override
    public ArrayList<Employee> ShowAllEmployees() {
        String Query="select * from employee";
        try {
            conn=DBobj.DoConnection();
            state=conn.createStatement();
            res=state.executeQuery(Query);
            while (res.next()){
                Employee emp=new Employee();
                emp.setEmpNo(res.getInt(1));
                emp.setEmpName(res.getString(2));
                emp.setEmpDesignation(res.getString(3));
                emp.setEmpSalary(res.getDouble(4));
                emp.setEmpUserName(res.getString(5));
                emp.setEmpPassword(res.getString(6));
                list.add(emp);
            }
        }catch (SQLException e){
            System.out.println(e);
        }finally {
            DBobj.CloseConnection();
        }
        return list;
    }

    @Override
    public Employee ShowParticularEmployee(String EmpName) {
        String Query="select * from employee where EmpName=?";
Employee emp=new Employee();
        try {
            conn=DBobj.DoConnection();
            prepState=conn.prepareStatement(Query);
            prepState.setString(1,EmpName);
            res=prepState.executeQuery();
            while (res.next()){
                emp.setEmpNo(res.getInt(1));
                emp.setEmpName(res.getString(2));
                emp.setEmpDesignation(res.getString(3));
                emp.setEmpSalary(res.getDouble(4));
                emp.setEmpUserName(res.getString(5));
                emp.setEmpPassword(res.getString(6));
            }
        }catch (SQLException e){
            System.out.println(e);
        }finally {
            DBobj.CloseConnection();
        }
        return emp;
    }

//    public static void main(String[] args) {
//        AdminDAO admin= new AdminDAOImpl();
//        Employee emp=admin.ShowParticularEmployee("tejas");
//        System.out.println(emp.getEmpNo());
//        System.out.println(emp.getEmpName());
//        System.out.println(emp.getEmpDesignation());
//        System.out.println(emp.getEmpSalary());
//        System.out.println(emp.getEmpUserName());
//        System.out.println(emp.getEmpPassword());
//    }
}
