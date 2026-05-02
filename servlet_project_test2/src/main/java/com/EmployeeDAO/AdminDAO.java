package com.EmployeeDAO;

import com.EmployeeModel.Admin;
import com.EmployeeModel.Employee;

import java.util.ArrayList;

public interface AdminDAO {
    boolean CheckAdminLogin(Admin admin);
    boolean AddNewEmployee(Employee emp);
    int DeleteEmploye(int EmpID);
    ArrayList<Employee> ShowAllEmployees();
    Employee ShowParticularEmployee(String EmpName);
}
