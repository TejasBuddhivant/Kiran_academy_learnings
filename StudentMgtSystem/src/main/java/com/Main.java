package com;

import com.DatabaseConn.DBConfig;
import com.StudentDAO.CourseDAO;
import com.StudentDAO.DepartmentDAO;
import com.StudentDAO.StudentDAO;
import com.StudentDAO.StudentLoginDAO;
import com.StudentEntity.Course;
import com.StudentEntity.Department;
import com.StudentEntity.Student;
import com.StudentEntity.StudentLogin;
import com.StudentService.CourseDAOImpl;
import com.StudentService.DepartmentDAOImpl;
import com.StudentService.StudentDAOImpl;
import com.StudentService.StudentLoginDAOImpl;

import java.util.HashSet;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        Student student=new Student();
//        student.setStudentName("tejas");
//
//        Student student1= new Student();
//        student1.setStudentName("Test 1");
//
////        student.setStudentID(1);
//
//        Department department=new Department();
//        department.setDeptID(2);
//        department.setDeptName("Software Engineer");

        // here we are creating list
//        Set<Student> studentList=new HashSet<>();
//        studentList.add(student);
        //here we are mapping student to department
//        department.setStudentList(studentList);

//        student1.setDepartment(department);
//        student.setDepartment(department);
//
//
//        //now we create a obj of DAO department
////        DepartmentDAO Dpt= new DepartmentDAOImpl();
////        Dpt.AddDepartment(department);
//
//        StudentDAO StdDao= new StudentDAOImpl();
//        StdDao.AddStudent(student1);
//        StdDao.AddStudent(student);


        //this code for course

        Course course= new Course();
        course.setCourseName("Math");

        Student student =new Student();
        student.setStudentName("Tejas");

        Department department=new Department();
        department.setDeptID(2);
//        department.setDeptName("Software Engineer");
        StudentLogin studentLogin=new StudentLogin();
        studentLogin.setLoginID(student.getStudentID());
        studentLogin.setLoginPassword("123");

        Set<Course> courseSet=new HashSet<>();
        courseSet.add(course);
        Set<Student> studentSet=new HashSet<>();
        studentSet.add(student);

        //adding everyone into everyone
        student.setDepartment(department);
        course.setStudentSet(studentSet);
        student.setCourseSet(courseSet);
        studentLogin.setStudent(student);
        student.setStudentat(studentLogin);
//            CourseDAO courseDAO= new CourseDAOImpl();
//            courseDAO.AddCourse(course);

            StudentLoginDAO DAO=new StudentLoginDAOImpl();
            DAO.AddStudent(studentLogin);
        DBConfig.CloseConn();
    }
}