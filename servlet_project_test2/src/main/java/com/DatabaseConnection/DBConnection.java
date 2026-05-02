package com.DatabaseConnection;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;

public class DBConnection {
    private String DBClasslink=null;
    private String DBurl=null;
    private String DBName=null;
    private String DBusername=null;
    private String DBpassword=null;
    Connection conn=null;
    PreparedStatement prepState=null;
    Statement State=null;
    ResultSet res=null;
    public Connection DoConnection(){
        try{
        setDatabaseProperties();
            Class.forName(DBClasslink);
            conn= DriverManager.getConnection(DBurl+DBName,DBusername,DBpassword);
            System.out.println("Connection established");
        } catch (ClassNotFoundException e) {
            System.out.println("Class Not Found ERRORR !!!"+e);
        } catch (SQLException e) {
            System.out.println(e);
        }
        return conn;
    }

    public void setDatabaseProperties(){
        try {
            Properties prop = new Properties();
            FileInputStream file = new FileInputStream("T:\\the kiran Academy\\servlet_project_test2\\src\\main\\java\\com\\Database.properties");
            prop.load(file);
            DBClasslink = prop.getProperty("DBClasslink");
            DBurl = prop.getProperty("DBurl");
            DBName = prop.getProperty("DBName");
            DBusername = prop.getProperty("DBusername");
            DBpassword = prop.getProperty("DBpassword");
        }catch (FileNotFoundException e){
            System.out.println(e);
        }catch (IOException e){
            System.out.println(e);
        }
    }

    public void CloseConnection(){
        try {
            if (conn != null) {
                conn.close();
                conn = null;
//               System.out.println("Connection is closed");
            }
            if (res != null) {
                res.close();
                res = null;
//               System.out.println("Connection is closed");
            }
            if (prepState != null) {
                prepState.close();
                prepState = null;
//               System.out.println("Connection is closed");
            }
            if (State != null) {
                State.close();
                State = null;
//               System.out.println("Connection  is closed");
            }
            System.out.println("Connection is closed");
        }
        catch (SQLException e){
            System.out.println(e);
        }
    }
}
