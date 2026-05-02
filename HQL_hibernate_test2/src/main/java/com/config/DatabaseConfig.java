package com.config;

import com.mysql.cj.Session;
import com.mysql.cj.xdevapi.SessionFactory;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import javax.security.auth.login.Configuration;

@AllArgsConstructor
@NoArgsConstructor
public class DatabaseConfig {
    private static SessionFactory factory=null;
    static {
        factory=new Configuration().addAnnotatedClass(com.EmployeeEntity.Employee.class)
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
