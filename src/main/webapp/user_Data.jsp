<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>JSP Form Successful</title>
</head>
<body>

<%             
    String name = request.getParameter("name");
	String email = request.getParameter("email");
	String message = request.getParameter("message");
%>
                                           
	<h1>Form Submitted Successfully</h1>           
	<p>Name: <%= name %></p>                      
	<p>Email: <%= email %></p>  
	<p>Message: <%= message %></p>                   
	<p>Current Time: <%= new java.util.Date() %></p>
	<br>                       
	<a href='formServlet'>Go Back to Form</a>    
                                        

</body>
</html>