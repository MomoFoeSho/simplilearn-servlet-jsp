package com.simplilearn.course.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class _05_cookiesServlet
 */
@WebServlet("/cookiesServlet")
public class _05_cookiesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public _05_cookiesServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
				
		Cookie[] cookies = request.getCookies();
		
		String username = Arrays.stream(cookies)
				.filter(cookie -> "username".equals(cookie.getName()))
				.map(Cookie::getValue)
				.findFirst()
				.orElse(null);
		
		
		boolean logout = "true".equals(request.getParameter("logout"));
		
		if (logout) {
			if (username != null) {
				Cookie cookie = new Cookie("username", "");
				cookie.setMaxAge(0); // Delete the cookie
				response.addCookie(cookie);
				username = null;
					}
				}	
		
		request.setAttribute("username", username);
		request.getRequestDispatcher("cookies_Form.jsp").include(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		//request.getParameter("username");
		
		String username = request.getParameter("username");
		Cookie cookie = new Cookie("username", username);
		
		cookie.setMaxAge(24 * 60 * 60); // 1 day
		response.addCookie(cookie);
		
		response.sendRedirect(request.getContextPath() +"/cookiesServlet");
	}
	
	

}
