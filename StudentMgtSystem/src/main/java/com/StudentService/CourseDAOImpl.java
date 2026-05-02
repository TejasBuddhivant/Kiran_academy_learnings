package com.StudentService;

import com.DatabaseConn.DBConfig;
import com.StudentDAO.CourseDAO;
import com.StudentEntity.Course;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class CourseDAOImpl implements CourseDAO {
    @Override
    public void AddCourse(Course course) {
        Session session= DBConfig.getSession();
        Transaction transaction=session.beginTransaction();
        session.save(course);
        System.out.println("Course Added Successfully");
        transaction.commit();
        session.close();
    }
}
