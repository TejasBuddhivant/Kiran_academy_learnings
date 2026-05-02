package com.StudentService;

import com.DatabaseConn.DBConfig;
import com.StudentDAO.StudentDAO;
import com.StudentEntity.Student;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class StudentDAOImpl implements StudentDAO {

    @Override
    public void AddStudent(Student student) {
        Session session= DBConfig.getSession();
        Transaction transaction=session.beginTransaction();
        session.save(student);
        System.out.println("Student Added Successfully");
        transaction.commit();
        session.close();
    }
}
