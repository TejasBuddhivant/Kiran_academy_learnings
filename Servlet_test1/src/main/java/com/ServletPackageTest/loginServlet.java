package com.ServletPackageTest;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import com.DAO.LoginDAO;
import com.DAOimpl.LoginDaoImpl;

/**
 * Servlet implementation class loginServlet
 */
@WebServlet("/loginServlet")
public class loginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public loginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see Servlet#init(ServletConfig)
	 */
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		System.out.println("login init method ");
	}

	/**
	 * @see Servlet#destroy()
	 */
	public void destroy() {
		System.out.println("Servlet is destroid");
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 PrintWriter out = response.getWriter();

	        String username= request.getParameter("username");
	        String password= request.getParameter("password");
	        LoginDAO isLogin=new LoginDaoImpl();

	        boolean isVal= isLogin.CheckLogin(username,password);
	        if (isVal) {
	        	
	        	RequestDispatcher dis=request.getRequestDispatcher("/links/welcome.html");
	        	dis.forward(request, response);
	        	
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
