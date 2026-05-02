package com.Servlet;

import com.EmployeeDAO.AdminDAO;
import com.EmployeeDAOImpl.AdminDAOImpl;
import com.EmployeeModel.Admin;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/AdminLogin")
public class AdminLogin extends HttpServlet {
    public AdminLogin(){
      super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        AdminDAO admin=new AdminDAOImpl();
        Admin e= new Admin();
        e.setAdUserName(request.getParameter("username"));
        e.setAdPassword(request.getParameter("password"));
        boolean l=admin.CheckAdminLogin(e);
        if (l){
            RequestDispatcher dis=request.getRequestDispatcher("/links/adminpage.html");
            dis.forward(request,response);
            System.out.println("login successful");

        }
        else{
            response.setContentType("text/html");
            PrintWriter out= response.getWriter();
            out.println("<html><body>");
            out.println("<h2 color='red'>Error Invalid Credentials</h2>");
            out.println("</body></html>");
            out.close();
        }
    }
}
