<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Token Servlet JSP</title>
</head>
<body>

	<h1>Token Servlet JSP</h1>                               
	<p>This servlet demonstrates the use of tokens.</p>      
	<form action='tokenServlet' method='post'>               
		<label for='token'>Enter Token:</label>                  
		<input type='text' id='token' name='token' required><br><br>
		<input type='submit' value='Submit'>    
    </form>	                

</body>
</html>