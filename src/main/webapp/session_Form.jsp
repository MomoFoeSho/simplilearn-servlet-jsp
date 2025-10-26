<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Session Servlet JSP</title>
</head>
<body>

<%
	String username = (String) request.getSession().getAttribute("username");
		
	Boolean error = (Boolean) request.getAttribute("error");
	
	if (username == null) {
%>
	<h1>Session Servlet JSP</h1>
	<br>
	     
<%	if (error != null && error) { %>
	
		<p style='color:red;'>Login Failed! Invalid credentials.</p>
<% 		} %>	
	                                                                          
		<form action='sessionServlet' method='post'>                 
			<label for='username'>Username:</label>                           
			<input type='text' id='username' name='username' required><br><br> 
			<label for='password'>Password:</label>                       
			<input type='password' id='password' name='password' required><br><br>
			<input type='submit' value='Login'>                               
		</form>  

<%	} // End of if (username == null)	
	else { %>
	
	                                                                              
		<h1>Session Servlet</h1>                    
		<br>                                      
		<h2>Welcome back, <%= username %>!</h2>     
		<br>         
		<p>Your session is active.</p>           
		<p>Current Time: <%= new java.util.Date() %></p>
		<br>
		<a href='sessionServlet?logout=true'>Logout</a>
                                                       
<% 		}		%>

</body>
</html>