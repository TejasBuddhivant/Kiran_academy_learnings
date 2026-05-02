package com.servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.dao.EmployeeDAO;
import com.daoimpl.EmployeeDAOImpl;
import com.pojo.Employee;
import com.utility.RandomNumberGenerator;

/**
 * Servlet implementation class SignupServlet
 */
@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /*
     * @see HttpServlet#HttpServlet()
     */
    public SignupServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/*
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */


	/*
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		doGet(request, response);
		System.out.println("SignupServlet is called doPost() method");
		String firstName=request.getParameter("firstname");
		String lastName=request.getParameter("lastname");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		String post=request.getParameter("post");
		String type=request.getParameter("usertype");
		
		System.out.println("First Name: "+firstName);
		System.out.println("Last Name: "+lastName);
		System.out.println("Email: "+email);
		System.out.println("Password: "+password);
		System.out.println("Post: "+post);
		System.out.println("Type: "+type);

		Employee employee=new Employee();
		int id=RandomNumberGenerator.randomNumberGenerator();
		employee.setEmp_id(id);
		employee.setFirst_name(firstName);
		employee.setLast_name(lastName);
		employee.setEmail(email);
		employee.setPost(post);
		employee.setType(type);
		employee.getLogin().setLogin_id(id);
		employee.getLogin().setUsername(email);
		employee.getLogin().setPassword(password);
		employee.getLogin().setEmp_id(id);
		
		EmployeeDAO employeeDAO=new EmployeeDAOImpl();
		boolean employee_adedd=employeeDAO.addEmployee(employee);
		if(employee_adedd==true) {
            System.out.println("Employee added successfully.");
            RequestDispatcher requestDispatcher=request.getRequestDispatcher("login.jsp");
            request.setAttribute("signup_success_message", "Signup successful. Please login with your credentials.");
            requestDispatcher.forward(request, response);
		} else {
			System.out.println("Failed to add employee.");
			RequestDispatcher requestDispatcher = request.getRequestDispatcher("signup.jsp");
			request.setAttribute("signup_error_message", "Signup failed. Please try again.");
			requestDispatcher.forward(request, response);
		}
	}

}
