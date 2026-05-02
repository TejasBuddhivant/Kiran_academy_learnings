package com.servlet;

import com.dao.LoginDAO;
import com.daoimpl.LoginDAOImpl;
import com.pojo.Login;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    public LoginServlet(){
        super();
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException{
        String username=request.getParameter("username");
        String password=request.getParameter("password");
        Login log=new Login();
        LoginDAO logImpl=new LoginDAOImpl();

        log.setUsername(username);
        log.setPassword(password);
        boolean IsLogin=logImpl.checkLogin(log);
        if(IsLogin){
            RequestDispatcher dis=request.getRequestDispatcher("dashboardpage.jsp");
            request.setAttribute("signup_success_message","log");
            dis.forward(request,response);
        }
        else {
            RequestDispatcher dis=request.getRequestDispatcher("index.html");
//            request.setAttribute("success",log);
            dis.forward(request,response);
        }
    }
}
