package com.DaoImplimentaionLearnings;

import java.util.List;

public interface EmployeeDAO{
    public void InsertDataInDatabase(Employee e);
    public List<Employee> getNameAndSalary(int D_id);
    public void ShowRecords();

}
