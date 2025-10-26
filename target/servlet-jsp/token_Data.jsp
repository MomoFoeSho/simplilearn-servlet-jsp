<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Token Confirmed</title>
</head>
<body>


<%	String token = request.getParameter("token");	
	if (token != null && !token.trim().isEmpty()) { %>
	
	
		<h1>Token Received JSP</h1>
		<p>Your token: <%= token %> </p>
		<br>
		<a href='tokenServlet'>Go Back</a>
		
		
<%	} 
	
	else { %>
		

		<h1>Error JSP</h1>
		<p>No token provided. Please go back and enter a token.</p>
		<br>
		<a href='tokenServlet'>Go Back</a>
		
		
<%	} %>	
		
</body>
</html>