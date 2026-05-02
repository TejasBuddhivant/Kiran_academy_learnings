package com.Servlet;

import com.EmployeeDAO.AdminDAO;
import com.EmployeeDAOImpl.AdminDAOImpl;
import com.EmployeeModel.Employee;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/SearchEmployee")
public class SearchEmployee extends HttpServlet {
   public SearchEmployee(){
     super();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        AdminDAO admin = new AdminDAOImpl();

        String EmpName = request.getParameter("EmpName");

        Employee emp = admin.ShowParticularEmployee(EmpName);

        // send employee to JSP
        request.setAttribute("employee", emp);

        RequestDispatcher dis =
                request.getRequestDispatcher("/links/SearchEmployee.jsp");

        dis.forward(request, response);
    }
}
