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

@WebServlet("/DeleteEmployee")
public class DeleteEmployee extends HttpServlet {
    public DeleteEmployee(){
        super();
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {

        AdminDAO admin= new AdminDAOImpl();
        int EmpId= Integer.parseInt(request.getParameter("EmpNo"));

        int isInserted= admin.DeleteEmploye(EmpId);
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Include Admin Page
        RequestDispatcher rd = request.getRequestDispatcher("/links/adminpage.html");
        rd.include(request,response);

        if(isInserted>0 && isInserted<2){

            out.println("<div style='position:fixed;"
                    + "top:20px;"
                    + "right:20px;"
                    + "background:#28a745;"
                    + "color:white;"
                    + "padding:15px 25px;"
                    + "border-radius:8px;"
                    + "box-shadow:0 0 10px rgba(0,0,0,0.4);"
                    + "font-family:Arial;'>");

            out.println("✔ Employee Deleted Successfully!");

            out.println("</div>");

            System.out.println("Record Deleted successfully");

        }else{

            out.println("<div style='position:fixed;"
                    + "top:20px;"
                    + "right:20px;"
                    + "background:#dc3545;"
                    + "color:white;"
                    + "padding:15px 25px;"
                    + "border-radius:8px;"
                    + "box-shadow:0 0 10px rgba(0,0,0,0.4);"
                    + "font-family:Arial;'>");

            out.println("❌ Failed to Deleted Employee!");

            out.println("</div>");

            System.out.println("Record Not Deleted !!!");
        }

        out.close();
    }
}

