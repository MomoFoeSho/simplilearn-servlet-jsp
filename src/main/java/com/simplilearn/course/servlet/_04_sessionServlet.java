package com.simplilearn.course.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class _04_sessionServlet
 */
@WebServlet("/sessionServlet")
public class _04_sessionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public _04_sessionServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
				
		boolean logout = "true".equals(request.getParameter("logout"));
		
		if (logout) {
			request.getSession(false).invalidate(); // Invalidate the session
		}

		request.getRequestDispatcher("session_Form.jsp").include(request, response);
		
	}
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		if (username != null && !username.isEmpty() && password != null && !password.isEmpty() && password.equals("123")) {
			request.getSession().setAttribute("username", username);
			//out.println("<h2>Login Successful!</h2>");
			//out.println("<h2>Welcome, " + username + "!</h2>");
			request.removeAttribute("error");
			
		}
		else {
			//out.println("<h2>Login Failed! Invalid credentials.</h2>");
			//out.println("<a href='sessionServlet'>Try Again</a>");
			request.setAttribute("error", true);
		}
		
	
		System.out.println("Session Servlet executed successfully");
		
		doGet(request, response);
	}

}
