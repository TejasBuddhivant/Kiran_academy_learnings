package com;

import com.DatabaseConfig.DBConfig;

import com.Employee.Department;
import com.Employee.Employee;
import com.Employee.EmployeeAttendance;
import com.EmployeeDAO.AdminDAO;

import com.EmployeeDAO.DepartmentDAO;
import com.EmployeeDAOImpl.AdminDAOImpl;
import com.EmployeeDAOImpl.DepartmentDAOImpl;
import com.EmployeeManagementBusinessLogicLayer.AdminBussiness;
import com.EmployeeManagementBusinessLogicLayer.EmployeeBussiness;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    Scanner sc=new Scanner(System.in);

    public void AdminBuss(){
        System.out.println("Enter Admin UserName");
        String Aduser=sc.next();
        System.out.println("Enter Admin Password");
        String AdPass=sc.next();
        if (Aduser.equals("Admin") && AdPass.equals("Admin")){
            AdminBussiness Admin=new AdminBussiness();
            Admin.ExploreMenu();
        }
        else {
            System.out.println("Wrong Credentials");
        }
    }

    public static void main(String[] args) {
//        EmployeeDAO e= new EmployeeDAOImpl();
//        EmployeeAttendance empAt= new EmployeeAttendance();
//        empAt.setEmpDays(2);
//        empAt.setEmployeeAttendance(3);
//        empAt.setMonthNumber(1);
//
//        Employee e=new Employee();
//        e.setEmpID(3);
//        e.setEmpName("somanath");
//        e.setEmpAge(21);
//        e.setEmpDesignation("tester");
//        e.setEmpSalary(3999);
//        e.setEmpUserName("tejas");
//        e.setEmpPassword("tejas");
//        e.setIslogin(false);
//
//
//
////        empAt.setEmployee(emp);
////        e.AddEmployee(emp);
//
////        e.EmployeeAttendance(emp.getEmpID());
////        e.ShowAllEmployee();
//
//
//// LINK BOTH SIDES
//        e.setEmpAttendance(empAt);
//        empAt.setEmployee(e);
//        AdminDAO a= new AdminDAOImpl();
////        a.AddEmployee(e);
//        a.ShowAllEmployee();
//


//                Main mobj=new Main();
//        System.out.println("Enter 1: for Admin ");
//        System.out.println("Enter 2: for Employee");
//        int key= mobj.sc.nextInt();
//        switch (key){
//            case 1:
//                mobj.AdminBuss();
//                break;
//            case 2:
//                EmployeeBussiness ebuzz= new EmployeeBussiness();
//                ebuzz.ExploreTheMenu();
//                break;
//            default:
//                System.out.println("error");
//        }





//        Department DPT = new Department();
//        DPT.setDepartment_Id(2);
//        DPT.setDepartment_Name("Sells Department");
//
//// ---------- Attendance ----------
//        EmployeeAttendance empAt = new EmployeeAttendance();
//        empAt.setEmployeeAttendance(6);
//        empAt.setEmpDays(5);
//        empAt.setMonthNumber(2);
//        EmployeeAttendance empAt1=new EmployeeAttendance();
//        empAt1.setEmployeeAttendance(7);
//        empAt1.setEmpDays(5);
//        empAt1.setMonthNumber(2);

// ---------- Employee ----------
//        Employee emp = new Employee();
//        emp.setEmpID(6);
//        emp.setEmpName("Sandesh");
//        emp.setEmpAge(25);
//        emp.setEmpDesignation("sells");
//        emp.setEmpSalary(30000);
//        emp.setEmpUserName("sandesh");
//        emp.setEmpPassword("sandesh");
//        emp.setIslogin(false);
//
//        Employee emp1 = new Employee();
//        emp1.setEmpID(7);
//        emp1.setEmpName("yogesh");
//        emp1.setEmpAge(25);
//        emp1.setEmpDesignation("tester");
//        emp1.setEmpSalary(30000);
//        emp1.setEmpUserName("yogesh");
//        emp1.setEmpPassword("yogesh");
//        emp1.setIslogin(false);
//
//// RELATIONSHIPS (MOST IMPORTANT PART)
//
//// Employee ↔ Department
//        emp.setDepartment(DPT);
//        emp1.setDepartment(DPT);
//// Employee ↔ Attendance
//        emp.setEmpAttendance(empAt);
//        emp1.setEmpAttendance(empAt1);
//        empAt.setEmployee(emp);
//        empAt1.setEmployee(emp1);
//
//// Add employee into department
//        DPT.getSet().add(emp);
//        DPT.getSet().add(emp1);
//// ---------- SAVE ----------
//        DepartmentDAO dap =new DepartmentDAOImpl();
//        dap.addDepartment(DPT);


        AdminDAOImpl ad=new AdminDAOImpl();
//        ad.getEmployeeByDesignation("tester");
//        ad.getEmpNames();
        ad.ShowMaxSalary();
//        ad.ShowLowestSalaryEmp();

        DBConfig.CloseConn();
    }
}