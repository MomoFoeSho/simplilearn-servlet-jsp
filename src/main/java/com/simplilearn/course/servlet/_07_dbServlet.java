package com.simplilearn.course.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.simplilearn.course.model.User;

/**
 * Servlet implementation class _07_dbServlet
 */
@WebServlet("/dbServlet")
public class _07_dbServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public _07_dbServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		List<User> users = new ArrayList<>();
		
		boolean show = "true".equals(request.getParameter("show"));
		
		if (show) {
			users = loadUsers();
		}
				
		request.setAttribute("show", show);
		request.setAttribute("users", users);

		request.getRequestDispatcher("user_db_Data_actions.jsp").forward(request, response);
	
	}	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

	List<User> loadUsers() {


		String url = "jdbc:mysql://localhost:3306/db_connect";
		String dbUsername = "root";
		String dbPassword = "D0u81357r@!n";


		List<User> users = new ArrayList<>();

		String sql = "SELECT * FROM USERS";


		System.out.println("SQL Query: " + sql);

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			try (Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
					Statement stmt = con.createStatement();
					ResultSet rs = stmt.executeQuery(sql)) {

				while (rs.next()) {

					User user = new User();

					user.setIdUser(rs.getInt("ID_USER"));
					user.setFirstName(rs.getString("FIRST_NAME"));
					user.setLastName(rs.getString("LAST_NAME"));
					user.setUsername(rs.getString("USERNAME"));
					user.setPassword(rs.getString("PASSWORD"));
					user.setDateOfBirth(rs.getDate("BIRTH"));
					user.setStatus(rs.getString("STATUS"));

					users.add(user);

				}

			}	
			catch (SQLException e) {

				e.printStackTrace();

			}
		}	

		catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("JDBC Driver not found!");
			e.printStackTrace();

		}

		return users;
	}

}	


