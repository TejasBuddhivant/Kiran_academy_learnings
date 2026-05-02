package com.test;

import com.DBConnection.DatabaseConnection;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.dialect.Database;

import java.io.File;
import java.io.FileInputStream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        test t1=new test();
        t1.setId(3);
        t1.setTech("Ai");
        t1.setName("Tejas Gbbbbb");

       Session session= DatabaseConnection.getSession();
        Transaction transaction =session.beginTransaction();

//        this is for deleting the record from mysql
//         session.remove(t1);

//         this is for adding the record
//        session.persist(t1);

//        this is for updating the record
//        session.merge(t1);

//        this if for reading the record
//        test t2= session.getReference(com.test.test.class,2);
//        System.out.println(t2);
//       this is nessessary for hibernate it is just like close connection
        try {
            String imagePath = "T:\\the kiran Academy\\Hibernate_demo_test\\src\\main\\java\\com\\test\\tejas.png";
            File file = new File(imagePath);
            byte[] imageData = new byte[(int) file.length()];
            FileInputStream fis = new FileInputStream(file);
            fis.read(imageData);
            fis.close();

            test imageEntity = new test();
            imageEntity.setImageData(imageData);

            session.persist(imageEntity);
            transaction.commit();
            session.close();
            DatabaseConnection.CloseConn();
        }
        catch (Exception e){
            System.out.println(e);
        }

    }
}