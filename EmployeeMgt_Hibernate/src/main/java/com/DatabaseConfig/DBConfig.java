package com.DatabaseConfig;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class DBConfig {
    private static SessionFactory factory=null;
    static {
factory=new Configuration()
        .addAnnotatedClass(com.Employee.Employee.class)
        .addAnnotatedClass(com.Employee.Department.class)
        .addAnnotatedClass(com.Employee.EmployeeAttendance.class)
        .configure()
        .buildSessionFactory();
    }
public static Session getSession(){
        return factory.openSession();
}

public static void CloseConn(){
        if (factory!=null){
            factory.close();
            factory=null;
        }
    System.out.println("Session is closed");
}
}
