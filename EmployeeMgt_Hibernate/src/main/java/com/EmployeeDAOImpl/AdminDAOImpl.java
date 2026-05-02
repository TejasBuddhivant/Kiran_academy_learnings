package com.EmployeeDAOImpl;

import com.DatabaseConfig.DBConfig;
import com.Employee.Employee;
import com.EmployeeDAO.AdminDAO;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.*;


import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.Root;
import java.util.List;

public class AdminDAOImpl implements AdminDAO {
    @Override
    public int AddEmployee(Employee emp) {
        Session session= DBConfig.getSession();
        Transaction transaction=session.beginTransaction();
        session.persist(emp);
        Employee newemp = session.getReference(Employee.class,emp);
        transaction.commit();
        session.close();
        if (newemp!=null){
            return 1;
        }
        else {
            return 0;
        }
    }

    @Override
    public int DeleteEmployee(Employee emp) {
        Session session= DBConfig.getSession();
        Transaction transaction=session.beginTransaction();
        session.remove(emp);
        Employee newemp = session.getReference(Employee.class,emp);
        transaction.commit();
        session.close();
        if (newemp!=null){
            return 1;
        }
        else {
            return 0;
        }
    }

    @Override
    public int UpdateEmployee(Employee emp) {
        Session session= DBConfig.getSession();
        Transaction transaction=session.beginTransaction();
        session.merge(emp);
        Employee newemp = session.getReference(Employee.class,emp);
        transaction.commit();
        session.close();
        if (newemp!=null){
            return 1;
        }
        else {
            return 0;
        }

    }


    @Override
    public void ShowAllEmployee(){
        Session session=DBConfig.getSession();
//        Transaction transaction=session.beginTransaction();
        List<Employee> emplist=session.createQuery("from Employee").list();

        emplist.stream().forEach(employee -> System.out.println(employee));
//        transaction.commit();
        session.close();
    }

    @Override
    public void ShowSumOfSalary() {
        double Sum=0;
        Session session=DBConfig.getSession();
        Criteria criteria=session.createCriteria(Employee.class);
        Projection projection=Projections.sum("EmpSalary");
        criteria.setProjection(projection);
//        Criterion criterion = Restrictions.gt("EmpSalary",);
        Sum=(double)criteria.uniqueResult();
        session.close();
        System.out.println("Sum of Employee Salary is :"+Sum);
    }

    @Override
    public void ShowMaxSalary() {
        double maxSalary = 0;
        List<Employee> employeeList;

        Session session = DBConfig.getSession();

// STEP 1 — Get max salary
        Criteria criteria = session.createCriteria(Employee.class);
        criteria.setProjection(Projections.max("EmpSalary"));

        maxSalary = (double) criteria.uniqueResult();

        System.out.println("Max Salary = " + maxSalary);

// STEP 2 — Get employee having max salary
        Criteria criteria2 = session.createCriteria(Employee.class);
        criteria2.add(Restrictions.eq("EmpSalary", maxSalary));

        employeeList = criteria2.list();

// PRINT
        employeeList.forEach(System.out::println);
session.close();
    }

    @Override
    public void ShowLowestSalaryEmp() {
        Session session = DBConfig.getSession();

        // STEP 1: find minimum salary
        Criteria criteria = session.createCriteria(Employee.class);
        criteria.setProjection(Projections.min("EmpSalary"));
        Double minSalary = (Double) criteria.uniqueResult();

        // STEP 2: get employee having that salary
        Criteria criteria2 = session.createCriteria(Employee.class);
        criteria2.add(Restrictions.eq("EmpSalary", minSalary));
        criteria2.setMaxResults(1);   // ⭐ IMPORTANT FIX

        Employee emp = (Employee) criteria2.uniqueResult();

        System.out.println(emp);      // print only lowest salary employee(s)

        session.close();

    }


    //this is depericated interface from hibernate
//    public void ShowAllEmployeeCraiteria(){
//        Session session=DBConfig.getSession();
//        Criteria criteriaSelect= session.createCriteria(com.Employee.Employee.class);
//        List<Employee> emplist= null;
//        emplist=criteriaSelect.list();
//        emplist.stream().forEach(System.out::println);
//        session.close();
//    }

    public void getEmployeeByDesignation(String designation) {
        Session session = DBConfig.getSession();
        Criteria criteria=session.createCriteria(Employee.class);
        List<Employee>employeeList=null;
        Criterion criterion= Restrictions.like("EmpDesignation",designation);
        criteria.add(criterion);
        employeeList=criteria.list();
        employeeList.stream().forEach(System.out::println);
    }

    public void getEmpNames(){
        List<String> list=null;
        Session session=DBConfig.getSession();
        Criteria criteria=session.createCriteria(Employee.class);
        Projection projection = Projections.property("EmpName");
        criteria.setProjection(projection);
        list=criteria.list();
        list.stream().forEach(System.out::println);
        session.close();

    }
}
