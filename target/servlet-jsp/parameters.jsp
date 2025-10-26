<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Param</title>
</head>
<body>

		<h1>Parameters Servlet</h1>
		<br>
		
		<%
			String firstName = request.getParameter("firstName"); 
            String lastName = request.getParameter("lastName");
            if (firstName == null) {
                firstName = "Guest";
            }
            if (lastName == null) {
                lastName = "";
            }		
		
		%>
		
		<p>First Name: <%= firstName %></p>
		<p>Last Name: <%= lastName %></p>
		<p>Full Name: <%= firstName + " " + lastName %></p>
		<p>Current Time: <%= new java.util.Date() %></p>

</body>
</html>