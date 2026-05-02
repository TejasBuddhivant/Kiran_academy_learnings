package com.EmployeeManagementBusinessLogicLayer;

import com.Employee.Employee;
import com.Employee.EmployeeAttendance;
import com.EmployeeDAO.AdminDAO;
import com.EmployeeDAOImpl.AdminDAOImpl;


import java.util.Scanner;

public class AdminBussiness {
    private Scanner sc= new Scanner(System.in);
    private Employee emp=new Employee();
    private AdminDAO AdminD= new AdminDAOImpl();
    private static boolean IsLogin=false;
    private static int EmpId;
    EmployeeAttendance empAt= new EmployeeAttendance();

    private void AddNewEmp(){
//        empAt.setEmpDays(2);

        System.out.println("Enter Employee ID");
        emp.setEmpID(sc.nextInt());
        empAt.setEmployeeAttendance(emp.getEmpID());
        empAt.setMonthNumber(1);
        System.out.println("Enter Employee Name");
        sc.nextLine();
        emp.setEmpName(sc.nextLine());
        System.out.println("Enter Employee Age");
        emp.setEmpAge(sc.nextInt());
        System.out.println("Enter Employee Designation");
        sc.nextLine();
        emp.setEmpDesignation(sc.nextLine());
        System.out.println("Enter Employee Salary");
        emp.setEmpSalary(sc.nextDouble());
        System.out.println("Enter Employee Username");
        sc.nextLine();
        emp.setEmpUserName(sc.nextLine());
        System.out.println("Enter Employee Password");
        sc.nextLine();
        emp.setEmpPassword(sc.nextLine());
        emp.setEmpAttendance(empAt);
        empAt.setEmployee(emp);
        AdminD.AddEmployee(emp);
    }

    private void DeleteEmp(){
        System.out.println("Enter Employee ID");
        emp.setEmpID(sc.nextInt());
        AdminD.DeleteEmployee(emp);
    }
    private void UpdateEmployee(){
        System.out.println("Enter Employee ID");
        emp.setEmpID(sc.nextInt());
        empAt.setEmployeeAttendance(emp.getEmpID());
        empAt.setMonthNumber(1);
        System.out.println("Enter Employee Name");
        sc.nextLine();
        emp.setEmpName(sc.nextLine());
        System.out.println("Enter Employee Age");
        emp.setEmpAge(sc.nextInt());
        System.out.println("Enter Employee Designation");
        emp.setEmpDesignation(sc.nextLine());
        System.out.println("Enter Employee Salary");
        emp.setEmpSalary(sc.nextDouble());
        System.out.println("Enter Employee Username");
        emp.setEmpUserName(sc.nextLine());
        System.out.println("Enter Employee Password");
        emp.setEmpPassword(sc.nextLine());
        emp.setEmpAttendance(empAt);
        empAt.setEmployee(emp);
        AdminD.UpdateEmployee(emp);
    }
public void ExploreMenu(){
    System.out.println("Enter 1: for adding a new Employee");
    System.out.println("Enter 2: for Deleting a Employee");
    System.out.println("Enter 3: for Updating a Employee");
    System.out.println("Enter 4: for Show all Employee");
    System.out.println("Enter 5: for Exiting the Session");
    int key=sc.nextInt();
    switch (key)
    {
        case 1:
            AddNewEmp();
            break;
        case 2:
            DeleteEmp();
            break;
        case 3:
            UpdateEmployee();
            break;
        case 4:
            AdminD.ShowAllEmployee();
            break;
        case 5:
            System.out.println("Exited Successfully");
            break;
        default:
            System.out.println("Error, Wrong Input");
            break;
    }
}
}
