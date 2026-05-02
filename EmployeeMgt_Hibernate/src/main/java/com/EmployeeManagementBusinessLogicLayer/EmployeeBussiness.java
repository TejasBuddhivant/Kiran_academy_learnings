package com.EmployeeManagementBusinessLogicLayer;

import com.Employee.Employee;
import com.Employee.EmployeeAttendance;
import com.EmployeeDAO.EmployeeDAO;
import com.EmployeeDAOImpl.EmployeeDAOImpl;

import java.util.Scanner;

public class EmployeeBussiness {
   private final Scanner sc= new Scanner(System.in);
   private final Employee emp=new Employee();
   private final EmployeeDAO EmpServ= new EmployeeDAOImpl();
   private static boolean IsLogin=false;
   private static int EmpId;
    EmployeeAttendance empAt= new EmployeeAttendance();


    private void LogTheEmployee(){
       sc.nextLine();
       System.out.println("Enter the Username");
      emp.setEmpUserName(sc.nextLine());
       System.out.println("Enter the Password");
      emp.setEmpPassword(sc.nextLine());

      boolean isloged= EmpServ.Login(emp);
      if (isloged) {
          System.out.println("Login Successfully :) " + isloged);
          IsLogin=true;
          EmpId=emp.getEmpID();
      }
      else {
          System.out.println("Error Invalid Credential \n Enter Again");
          IsLogin=false;
          ExploreTheMenu();
      }
    }

private void AddTheAttendance(){
    if (IsLogin) {
    if (EmpId <0) {
        EmpServ.EmployeeAttendance(EmpId);
    }
    else {
        System.out.println("Wrong Employee ID \n Attendance Marked failed");
    }
}else {
        System.out.println("Log in first");
        LogTheEmployee();
    }
}
private void LogOut(){
boolean IsLogOut=EmpServ.LogOut(emp);
if (IsLogOut){
    System.out.println("Log out Successfully");
}else {
    System.out.println("Log out Failed");
}
}
    public void ExploreTheMenu(){
        System.out.println("Enter 1: for Login.");
        System.out.println("Enter 2: for Adding the Attendance.");
        System.out.println("Enter 3: for Log out.");
        System.out.println("Enter 4: Exiting The Menu");
        int key=sc.nextInt();
        switch (key){
            case 1:
                LogTheEmployee();
                break;
            case 2:
                AddTheAttendance();
                break;
            case 3:
                LogOut();
                break;
            case 4:
                System.out.println("Exited Successfully");
                break;
            default:
                System.out.println("Wrong Input Enter Again");
                ExploreTheMenu();
        }
    }
}
