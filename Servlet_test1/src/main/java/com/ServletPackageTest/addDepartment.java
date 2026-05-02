package com.ServletPackageTest;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import com.DAO.DepartmentDAO;
import com.DAOimpl.DepartmentDAOimpl;
import com.pojos.Department;

/**
 * Servlet implementation class addDepartment
 */
@WebServlet("/addDepartment")
public class addDepartment extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public addDepartment() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		DepartmentDAO D1=new DepartmentDAOimpl();
		Department Dept=new Department();
		Dept.setDept_name(request.getParameter("deptName"));
		Dept.setDept_desgnation(request.getParameter("designationDpt"));
		
		D1.addDepartment(Dept);
		
		PrintWriter out= response.getWriter();
		response.setContentType("text/html");
		out.println("<html>");
      out.println("<head>");
      out.println("<title>Servlet HelloServlet</title>");
      out.println("</head>");
      out.println("<body>");
      out.println("<h1>Hello Servlet World</h1>");
      out.println("<h2> department name :"+Dept.getDept_name() + "</h2>");
      out.println("<h2> department Designation :" + Dept.getDept_desgnation() + "</h2>");
      out.println("<h2> Welcome to the servlet </br> test is done</h2>");
      out.println("</body>");
      out.println("</html>");
      out.close();
	}

}
