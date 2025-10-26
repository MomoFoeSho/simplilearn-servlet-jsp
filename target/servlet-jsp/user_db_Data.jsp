<%@ page import="com.simplilearn.course.model.User" %>
<%@ page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
		
	<h1>Database Connection</h1>
	<br>
		
<%		
		boolean show = (Boolean)request.getAttribute("show");

		if (show) {
			List<User> users = (List<User>)request.getAttribute("users"); %>
			
			<table border='1'>
			<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Username</th>
			<th>Date of Birth</th>
			<th>Status</th>
			</tr>

<%			
			for (User user : users) {
				
				%>
				
				<tr>
				<td><%= user.getIdUser() %></td>
				<td><%= user.getFirstName() + " " + user.getLastName() %></td>
				<td><%= user.getUsername() %></td>
				<td><%= user.getDateOfBirth() %></td>
				<td><%= user.getStatus() %></td>
				</tr>	
<%					} %>
		
		
		</table>
		<br>
		<a href='dbServlet'>Hide Users</a>
		
		
<%	}	else {  %>
			<p>Users are hidden.</p>
			<a href='dbServlet?show=true'>Show Users</a>

<%		}  %>
	

</body>
</html>