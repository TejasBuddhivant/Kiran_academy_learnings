package com.EmployeeDAOImpl;

import com.DatabaseConfig.DBConfig;
import com.Employee.Employee;
import com.EmployeeDAO.EmployeeDAO;
import org.hibernate.Session;
import org.hibernate.Transaction;


public class EmployeeDAOImpl implements EmployeeDAO {


    @Override
    public boolean Login(Employee emp) {
        Session session=DBConfig.getSession();
        Transaction transaction= session.beginTransaction();
        String LoginHqlQuery="update from Employee e"+
                             "set e.Islogin=:Islogin"+
                             "where e.EmpUserName=:EmpUserName and e.EmpPassword=:EmpPassword";
        int rows=session.createQuery(LoginHqlQuery)
                .setParameter("Islogin",true)
                .setParameter("EmpUserName",emp.getEmpUserName())
                .setParameter("EmpPassword",emp.getEmpPassword())
                .executeUpdate();
        if (rows>0 && rows<2){
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public boolean LogOut(Employee emp) {
        Session session=DBConfig.getSession();
        Transaction transaction= session.beginTransaction();
        String LoginHqlQuery="update from Employee e"+
                "set e.Islogin=:Islogin"+
                "where e.EmpUserName=:EmpUserName and e.EmpPassword=:EmpPassword";
        int rows=session.createQuery(LoginHqlQuery)
                .setParameter("Islogin",false)
                .setParameter("EmpUserName",emp.getEmpUserName())
                .setParameter("EmpPassword",emp.getEmpPassword())
                .executeUpdate();
        if (rows>0 && rows<2){
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public void EmployeeAttendance(int empID) {

        Session session = DBConfig.getSession();
        Transaction transaction = session.beginTransaction();

        String hql =
                "UPDATE EmployeeAttendance ea " +
                        "SET ea.EmpDays = ea.EmpDays + 1 " +
                        "WHERE ea.EmployeeAttendance = :id";


        int rows = session.createQuery(hql)
                .setParameter("id", empID)
                .executeUpdate();

        transaction.commit();
        session.close();

        System.out.println("Updated rows: " + rows);
    }
}
