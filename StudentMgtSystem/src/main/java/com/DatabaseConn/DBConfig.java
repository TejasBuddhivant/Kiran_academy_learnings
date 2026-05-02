package com.DatabaseConn;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class DBConfig {

    private static  SessionFactory factory=null;
    static {
factory=new Configuration()
        .addAnnotatedClass(com.StudentEntity.Student.class)
        .addAnnotatedClass(com.StudentEntity.Department.class)
        .addAnnotatedClass(com.StudentEntity.Course.class)
        .addAnnotatedClass(com.StudentEntity.StudentLogin.class)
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
    System.out.println("Session Factory is Closed");
}
else {
    System.out.println("Session is not closed");
}
    }
}
