package com.DAOimpl;

import com.DAO.LoginDAO;
import com.DatabaseConnection.DoConnection;

import java.sql.SQLException;

public class LoginDaoImpl implements LoginDAO {
    DoConnection Dbobj= new DoConnection();
    @Override
    public boolean CheckLogin(String username, String password) {
        boolean val=false;
        String Query="select username,password from admintable where username=? and password=?";
        try{
           Dbobj.DoDatabaseConnection();
           Dbobj.prepState=Dbobj.conn.prepareStatement(Query);
            Dbobj.prepState.setString(1,username);
            Dbobj.prepState.setString(2,password);
            Dbobj.res=Dbobj.prepState.executeQuery();
            if(Dbobj.res.next()){
                if (username.equals(Dbobj.res.getString(1)) && password.equals(Dbobj.res.getString(2))){
                    val= true;
                }
                else
                    val= false;
            }

        }catch (SQLException e){
            System.out.println(e);
        }finally {
        Dbobj.CloseConnection();
        }
        return val;
    }
//
//    public static void main(String[] args) {
//        LoginDAO l=new LoginDaoImpl();
//        System.out.println(l.CheckLogin("admin","admin"));
//
//    }
}
