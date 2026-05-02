package com.EmployeeDAOImpl;

import com.DatabaseConfig.DBConfig;
import com.Employee.Department;
import com.EmployeeDAO.DepartmentDAO;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class DepartmentDAOImpl implements DepartmentDAO {

    @Override
    public void addDepartment(Department department) {
        Session session= DBConfig.getSession();
        Transaction transaction=session.beginTransaction();
        session.persist(department);
        transaction.commit();
        session.close();
        System.out.println("Department is Added");
    }
}
