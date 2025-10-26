<%@ page import="com.simplilearn.course.model.User" %>
<%@ page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>   
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
		
	<h1>Database Connection</h1>
	<br>	
	
	<jsp:useBean id="show" scope="request" type="java.lang.Boolean"/>
	<jsp:useBean id="users" scope="request" type="java.util.List<User>"/>
	
	<c:if test="${show}">
			
		<table border='1'>
				<tr>
				<th>ID</th>
				<th>Name</th>
				<th>Username</th>
				<th>Date of Birth</th>
				<th>Status</th>
			</tr>
			
			<c:forEach var="user" items="${users}">
 

				<tr>
				<td>${ user.idUser }</td>
				<td>${ user.firstName } ${ user.lastName() }</td>
				<td>${ user.username }</td>
				<td>${ user.dateOfBirth }</td>
				<td>${ user.status }</td>
				</tr>	
            </c:forEach>
		
		
		</table>
		<br>
		<a href='dbServlet'>Hide Users</a>
		
		</c:if>
		<c:if test="${not show}">
			<p>Users are hidden.</p>
			<a href='dbServlet?show=true'>Show Users</a>
        </c:if>

	

</body>
</html>