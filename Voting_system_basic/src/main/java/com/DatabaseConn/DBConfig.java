package com.DatabaseConn;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class DBConfig {
    private static  SessionFactory factory=null;
    static {
        factory=new Configuration()
                .addAnnotatedClass(com.Entity.Person.class)
                .addAnnotatedClass(com.Entity.VotingCard.class)
                .addAnnotatedClass(com.Entity.Address.class)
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
