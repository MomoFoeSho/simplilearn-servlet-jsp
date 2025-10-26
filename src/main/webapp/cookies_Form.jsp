<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Cookies Servlet JSP</title>
</head>
<body>

	<h1>Cookies Servlet JSP</h1>
	<br>
                    
<%	
	String username = (String)request.getAttribute("username");


	if (username == null) {  
%>
	
	<p>No username Cookie found</p>                              
	<form action='cookiesServlet' method='post'>                  
		<label for='username'>Username:</label>                      
		<input type='text' id='username' name='username' required><br><br>
		<input type='submit' value='Set Cookie'>                       
	</form>                                                                  

<%		} else {  %>	

	<h2>Welcome back, <%= username %>!</h2>   
	<a href='cookiesServlet?logout=true'>Logout</a>

<% } %>


</body>
</html>