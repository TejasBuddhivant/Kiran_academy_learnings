package com.StudentService;

import com.DatabaseConn.DBConfig;
import com.StudentDAO.DepartmentDAO;
import com.StudentEntity.Department;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class DepartmentDAOImpl implements DepartmentDAO {

    @Override
    public void AddDepartment(Department department) {
        Session session= DBConfig.getSession();
        Transaction transaction=session.beginTransaction();
        session.save(department);
        System.out.println("Department Added Successfully");
        transaction.commit();
        session.close();
    }
}
