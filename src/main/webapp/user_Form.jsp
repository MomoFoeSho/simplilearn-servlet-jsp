<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Form Servlet JSP</title>
</head>
<body>

		<h1>Form Servlet JSP</h1>
		<form action='formServlet' method='post'>
		<label for='name'>Name:</label>
		<input type='text' id='name' name='name' required><br><br>
		<label for='email'>Email:</label>
		<input type='email' id='email' name='email' required><br><br>
		<label for='messgae'>Message:</label><br>
		<textarea id='message' name='message' rows='4' cols='50' required></textarea><br><br>
		<input type='submit' value='Submit'>
		</form>

</body>
</html>
