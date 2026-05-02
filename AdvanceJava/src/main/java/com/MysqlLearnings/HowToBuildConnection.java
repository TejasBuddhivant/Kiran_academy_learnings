package com.MysqlLearnings;

import java.sql.*;

public class HowToBuildConnection extends Thread{
    public void run(){
        for (int i=0;i<2;i++){
            try {
        Thread.sleep(1000);
                System.out.println("- -");
                System.out.println("\\__/ ");
            }
            catch (Exception e){
                System.out.println(e);
            }

        }
    }
    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");//this is use to connect the java code to mysql apllication only
            System.out.println("Step 1:Connection build Successfully :)");


           Connection connect= DriverManager.getConnection("jdbc:mysql://localhost:3306/Tejas_db","root","Reva"); //this is called the url for connecting the data base of my sql ith contains three string first is url second is username and third is password
            System.out.println("Step 2:Database Connected");


            String query="select * from employee"; //this is query for requiredment
            Statement statement= connect.createStatement();
            System.out.println("Step 3:preparing the required statement");

            ResultSet res= statement.executeQuery(query);
            System.out.println("Step 4:Submit the query to run on sql ");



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
            System.out.println("Step 5 : Printing the data is completed");
            statement.close();
            connect.close();
            System.out.println("Step 6 :Closing the database connection after execution it mindetary");
        }
        catch (ClassNotFoundException e){

            System.out.println(e);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
