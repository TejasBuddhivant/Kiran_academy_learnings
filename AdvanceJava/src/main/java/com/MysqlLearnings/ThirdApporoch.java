package com.MysqlLearnings;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ThirdApporoch {
    private String Driver_ClassUrl=null;
    private String Database_URL=null;
    private String Database_Name=null;
    private String UserName=null;
    private String Password=null;
    private String FileName="Connection.properties";
    private Connection conn=null;

    public ThirdApporoch() {
        readConnectionFileData();
    }

    public void DoConnection(){
        try {
            Class.forName(Driver_ClassUrl);
            conn= DriverManager.getConnection(Database_URL+Database_Name,UserName,Password);
            System.out.println("Connection Build Successful");
        }
        catch (SQLException e){
            System.out.println(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    private void readConnectionFileData(){
        Properties prop= new Properties();
        try{
            FileInputStream file=new FileInputStream(FileName);
            prop.load(file);
            Driver_ClassUrl=prop.getProperty("DriverClass");
            System.out.println("DriverClass URL :"+Driver_ClassUrl);
            System.out.println();
            Database_URL=prop.getProperty("DatabaseURL");
            System.out.println("Database URL :"+Database_URL);
            System.out.println();
            Database_Name=prop.getProperty("DatabaseName");
            System.out.println("Database Name :"+Database_Name);
            System.out.println();
            UserName=prop.getProperty("DatabaseUserName");
            System.out.println("User Name :"+UserName);
            System.out.println();
            Password=prop.getProperty("DatabaseUserPassword");
            System.out.println("Password :"+Password);
        }
        catch (FileNotFoundException  e){
            System.out.println(e);
        }
        catch (IOException e){
            System.out.println(e);
        }
    }
}
