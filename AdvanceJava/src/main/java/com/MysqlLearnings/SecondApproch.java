package com.MysqlLearnings;

import java.sql.*;

public class SecondApproch {
    private static String driverClass="com.mysql.cj.jdbc.Driver";
    private static String databaseURL="jdbc:mySQL://localhost:3306/Tejas_db";
    private static String user="root";
    private static String pass="Reva";
    private static Connection conn=null;
    private static Statement statement=null;
    private static ResultSet res=null;
    private static PreparedStatement prep=null;


    public SecondApproch(){
       // DoConnection();
    }
    public static void DoConnection(){
        try {
            Class.forName(driverClass);//this is use to connect the java code to mysql apllication only
            System.out.println("Step 1:Connection build Successfully :)");


           conn= DriverManager.getConnection(databaseURL, user, pass); //this is called the url for connecting the data base of my sql ith contains three string first is url second is username and third is password
            System.out.println("Step 2:Database Connected");
        }  catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static void getAllemployeelist(){
        String query="select * from employee"; //this is query for requiredment
        try {
        DoConnection();

     statement= conn.createStatement();
            res=statement.executeQuery(query);
            // for printing the data
            while(res.next()){
                System.out.println("Id      :"+res.getInt(1));
                System.out.println("Name    :"+res.getString(2));
                System.out.println("Profile :"+res.getString(3));
                System.out.println("Email :"+res.getString(4));
                System.out.println("Salary :"+res.getDouble(5));
                System.out.println("age :"+res.getInt(6));
                System.out.println("EXP :"+res.getInt(7));
                System.out.println("----------------------------------");
                System.out.println();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {
            closeConnection();
        }
    }
    public static void closeConnection(){
        try {
            if (prep!=null){
                prep.close();
                prep=null;
                System.out.println("Prepaired statement is closed");
            }
            if(statement!=null){
                statement.close();
                statement=null;
                System.out.println("statement is clossed");
            }
            if(conn!=null){
                conn.close();
                conn=null;
                System.out.println("connection is clossed");

            }
            if(res!=null){
                res.close();
                res=null;
                System.out.println("result set is clossed");

            }
        }
        catch (SQLException e){
            System.out.println(e);
        }
    }

    public static void getParticularEmp(int emp_id){
        String query="select * from employee where id=?";
        try {
            DoConnection();
            prep = conn.prepareStatement(query);
            prep.setInt(1,emp_id);
            res=prep.executeQuery();

            // for printing the data
            while(res.next()){
                System.out.println("Id      :"+res.getInt(1));
                System.out.println("Name    :"+res.getString(2));
                System.out.println("Profile :"+res.getString(3));
                System.out.println("Email :"+res.getString(4));
                System.out.println("Salary :"+res.getDouble(5));
                System.out.println("age :"+res.getInt(6));
                System.out.println("EXP :"+res.getInt(7));
                System.out.println("----------------------------------");
                System.out.println();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            closeConnection();
        }
    }

    public static void getEmpHighSal(double sal){
        String query="select * from employee where salary>=?";
        try {
            DoConnection();
            prep = conn.prepareStatement(query);
            prep.setDouble(1,sal);
            res=prep.executeQuery();

            // for printing the data
            while(res.next()){
                System.out.println("Id      :"+res.getInt(1));
                System.out.println("Name    :"+res.getString(2));
                System.out.println("Profile :"+res.getString(3));
                System.out.println("Email :"+res.getString(4));
                System.out.println("Salary :"+res.getDouble(5));
                System.out.println("age :"+res.getInt(6));
                System.out.println("EXP :"+res.getInt(7));
                System.out.println("----------------------------------");
                System.out.println();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            closeConnection();
        }
    }

public static void InsertIntoTable(){
        String query="insert into employee values(?, ? ,?, ?, ? , ?,? )";
    try {
        DoConnection();
        prep = conn.prepareStatement(query);
        prep.setInt(1,6);
        prep.setString(2,"Tejas");
        prep.setString(3,"dev");


        prep.setString(4,"tejas@gmail.com");
        prep.setDouble(5,50000);
        prep.setInt(6,22);
        prep.setInt(7,3);

        int rowEffect= prep.executeUpdate();
        System.out.println("Rows effected :"+rowEffect);
        System.out.println("Employee data inserted");
} catch (SQLException e) {
        throw new RuntimeException(e);
    }finally {
        closeConnection();
    }
}



public static void UpdateSalary(double amt){
        String query="update employee set salary=salary+? where profile='dev' ";
    try {
        DoConnection();
        prep = conn.prepareStatement(query);
        prep.setDouble(1,amt);
        int rowEffect= prep.executeUpdate();
        System.out.println("Rows effected :"+rowEffect);
        System.out.println("Employee salary updated");
        getAllemployeelist();
} catch (SQLException e) {
        throw new RuntimeException(e);
    }finally {
        closeConnection();
    }
}
    public static void main(String[] args) {
        SecondApproch e=new SecondApproch();
//        e.getAllemployeelist();
//        getParticularEmp(1);
       // getEmpHighSal(50000);
//        InsertIntoTable();

        UpdateSalary(10000);
    }
}

