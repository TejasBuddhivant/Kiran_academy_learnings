package com.servlet_test_v1;

import com.DatabaseConnection.DoConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/testServlet")
public class testServlet extends HttpServlet {
    public testServlet() {
        super();
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
            PrintWriter out = response.getWriter();

        String username= request.getParameter("username");
        String password= request.getParameter("password");
DoConnection Dbconn= new DoConnection();
        boolean isVal= Dbconn.checkLogin(username,password);
        if (isVal) {
            response.setContentType("text/html");

            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet HelloServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Hello Servlet World</h1>");
            out.println("<h2> UserName :" + username + "</h2>");
//            out.println("<h2> Password :" + password + "</h2>");
            out.println("<h2> Welcome to the servlet test is done");
            out.println("</body>");
            out.println("</html>");

            out.close();
        }
        else {
            out.println("<html>");
            out.println("<body>");
            out.println("<h1>Login failed </h1>");
            out.println("</body>");
            out.println("</html>");
            response.getWriter().append("Failed");
        }

    }
}