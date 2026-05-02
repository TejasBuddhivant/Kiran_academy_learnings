package com.StudentService;

import com.DatabaseConn.DBConfig;
import com.StudentDAO.StudentLoginDAO;
import com.StudentEntity.StudentLogin;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class StudentLoginDAOImpl implements StudentLoginDAO {

    @Override
    public void AddStudent(StudentLogin studentLogin) {
        Session session= DBConfig.getSession();
        Transaction transaction=session.beginTransaction();
        session.save(studentLogin);
        System.out.println("Student Login Credential Created Successfully");
        transaction.commit();
        session.close();
    }
}
