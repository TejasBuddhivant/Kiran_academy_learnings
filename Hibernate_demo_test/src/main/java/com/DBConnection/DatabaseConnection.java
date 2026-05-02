package com.DBConnection;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class DatabaseConnection {
   private static SessionFactory factory;
    Session session=null;
    static {
        try {
            factory = new Configuration()
                    .addAnnotatedClass(com.test.test.class)
                    .configure()
                    .buildSessionFactory();
        }catch (Exception e){
            System.out.println(e);
        }
    }

    public static Session getSession(){
        return factory.openSession();
    }
    public static void CloseConn(){
        if (factory!=null) {
            factory.close();
            factory = null;
        }
        System.out.println("Session is closed");
    }
}
