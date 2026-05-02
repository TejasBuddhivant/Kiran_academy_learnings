package com.EmployeeDAO;

import com.Employee.Employee;

public interface EmployeeDAO {
    public boolean Login(Employee emp);
    public boolean LogOut(Employee emp);
    public void EmployeeAttendance(int empID);
}
