package com.Servlet;

import com.EmployeeDAO.EmployeeDAO;
import com.EmployeeDAOImpl.EmployeeDAOImpl;
import com.EmployeeModel.Employee;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    public EmployeeServlet() {
        super();
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//        Employee Emp= new Employee();
//        EmployeeDAO empDAO=new EmployeeDAOImpl();
//        Emp.setEmpUserName(request.getParameter("username"));
//        Emp.setEmpPassword(request.getParameter("password"));
        EmployeeDAO emp=new EmployeeDAOImpl();
        Employee e=new Employee();
        e.setEmpUserName(request.getParameter("username"));
        e.setEmpPassword(request.getParameter("password"));
        boolean l=emp.CheckLogin(e);
        if (l){
            RequestDispatcher dis=request.getRequestDispatcher("/links/EmployeePage.html");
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
