package com.EmployeeDAO;

import com.Employee.Employee;

public interface AdminDAO {
    public int AddEmployee(Employee emp);
    public int DeleteEmployee(Employee emp);
    public int UpdateEmployee(Employee emp);
    public void ShowAllEmployee();
    public void ShowSumOfSalary();
    public void ShowMaxSalary();
    public void ShowLowestSalaryEmp();
}
