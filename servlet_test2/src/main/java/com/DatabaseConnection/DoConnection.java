package com.DatabaseConnection;

import java.sql.*;

public class DoConnection {
    private String Driver_class="com.mysql.cj.jdbc.Driver";
    private String Dbname="Login";
    private String UserName="root";
    private String Password="Reva";
    private String DriverUrl="jdbc:mysql://localhost:3306/";
    public Connection conn=null;
    public PreparedStatement prepState=null;
    public ResultSet res=null;
    public Statement state=null;

    public void DoDatabaseConnection(){
        try {
            Class.forName(Driver_class);
                conn= DriverManager.getConnection(DriverUrl+Dbname,UserName,Password);
//            System.out.println("connection Established");
        } catch (ClassNotFoundException e) {
            System.out.println(e);
        } catch (SQLException e) {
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
            if (state != null) {
                state.close();
                state = null;
//               System.out.println("Connection  is closed");
            }
            System.out.println("Connection is closed");
        }
        catch (SQLException e){
            System.out.println(e);
        }
    }

    public boolean checkLogin(String username, String password){
        boolean val=false;
        try{
       DoDatabaseConnection();
        state=conn.createStatement();
        res= state.executeQuery("select username,password from AdminTable");
            if(res.next()){
                if (username.equals(res.getString(1)) && password.equals(res.getString(2))){
                    val= true;
                }
                else
                    val= false;
            }
        }catch (SQLException e){
            System.out.println(e);
        }
return val;
    }

}
