package com.DaoImplimentaionLearnings;

import com.Employee.Employeedeatails;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.*;
import java.util.*;

public class EmployeeOperations implements EmployeeDAO{
    private String Driver_ClassUrl=null;
    private String Database_URL=null;
    private String Database_Name=null;
    private String UserName=null;
    private String Password=null;
    private String FileName="Connection.properties";
    private Connection conn=null;
    private PreparedStatement prepState=null;
    private ResultSet res= null;
    private Statement statement=null;
    private Scanner sc= new Scanner(System.in);

    public EmployeeOperations() {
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
        catch (FileNotFoundException e){
            System.out.println(e);
        }
        catch (IOException e){
            System.out.println(e);
        }
    }

    private void CloseConnection(){
        try {
            if (conn != null) {
                conn.close();
                conn = null;
                System.out.println("Connection is closed");
            }
            if(res != null){
                res.close();
                res=null;
                System.out.println("ResultSet is closed");
            }
            if(prepState!=null){
                prepState.close();
                prepState=null;
                System.out.println("Prepared Statement is closed");
            }
            if (statement !=null){
                statement.close();
                statement =null;
                System.out.println("Statement  is closed");

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public void InsertDataInDatabase(Employee e) {
        String Query="insert into employee(Eid, EName, Edesignation, Esalary) values(?,?,?,?)";
        int rowEffect=0;
        try{
            DoConnection();
            prepState=conn.prepareStatement(Query);

            prepState.setInt(1,e.getEno());
            prepState.setString(2,e.getEName());
            prepState.setString(3,e.getEdesignation());
            prepState.setDouble(4,e.getEsalary());

            rowEffect=prepState.executeUpdate();

            System.out.println("Rows Effected "+rowEffect);
            System.out.println("Data Inserted successful");
            ShowRecords();
            CloseConnection();
        } catch (SQLException d) {
            throw new RuntimeException(d);
        }
    }

    @Override
    public List<Employee> getNameAndSalary(int D_id) {
        String Query="select Eno, EName,Edesignation,Esalary from employee where d_id=?";
        List<Employee> list=new ArrayList<>();
        try{
            DoConnection();
            prepState=conn.prepareStatement(Query);
            prepState.setInt(1,D_id);
            res=prepState.executeQuery();
            while(res.next()){
                Employee e1= new Employee();
                e1.setEno(res.getInt(1));
                e1.setEName(res.getString(2));
                e1.setEdesignation(res.getString(3));
                e1.setEsalary(res.getDouble(4));
                list.add(e1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public void ShowRecords(){
        try {
            System.out.println("-------------------------------------------------------------------");
            System.out.println("----------------------SHOW RECORDS OF Employee----------------------");
            System.out.println("Enter 1 for Showing Particular Employee Record\n And 2 for All records");
            int no = sc.nextInt();
            if (no == 2) {
                try {
                    DoConnection();
                    statement = conn.createStatement();
                    res = statement.executeQuery("select * from employee");
                    System.out.println("+-----+-------+--------------+---------+");
                    System.out.println("| Eid | EName | Edesignation | Esalary |");
                    System.out.println("+-----+-------+--------------+---------+");
                    while (res.next()) {
                        System.out.print("|\t\t" + res.getInt(1));
                        System.out.print("\t|" + res.getString(2));
                        System.out.print("\t\t\t |" + res.getString(3));
                        System.out.println("\t  |" + res.getDouble(4));
                    }
                    System.out.println("+-----+-------+--------------+---------+");
                    CloseConnection();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            } else if (no == 1) {
                try {
                    System.out.println("Enter Employee Id no");
                    int Id = sc.nextInt();
                    DoConnection();
                    prepState = conn.prepareStatement("select * from employee where Eid=?");
                    prepState.setInt(1, Id);
                    res = prepState.executeQuery();
                    System.out.println("+-----+-------+--------------+---------+");
                    System.out.println("| Eid | EName | Edesignation | Esalary |");
                    System.out.println("+-----+-------+--------------+---------+");
                    while (res.next()) {
                        System.out.print("|\t\t" + res.getInt(1));
                        System.out.print("\t|" + res.getString(2));
                        System.out.print("\t\t\t |" + res.getString(3));
                        System.out.println("\t  |" + res.getDouble(4));
                    }
                    System.out.println("+-----+-------+--------------+---------+");
                    CloseConnection();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            } else {
                System.out.println("Error wrong number");
                System.out.println("Enter Again");
                ShowRecords();
            }
        } catch (InputMismatchException e) {
            System.out.println(e);
            System.out.println("Enter Again");
            sc.nextLine();
            ShowRecords();
        }
    }
}
