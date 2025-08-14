<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
     <%@ page import="java.util.* ,com.example.model.Student" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Student Details</title>
</head>
<body>
<h2>Registered Student</h2>

	<a href="register.jsp"> Register New Student</a>

	<table border=" cellpadding="5" cellspacing="0">

		<tr>

			<th>ID</th>
			<th>Name</th>
			<th>Email</th>
			<th>Course</th>
			<th>Phone</th>
             <th>Actions</th>
             
		</tr>

		<%

			List<Student> list=(List<Student>)request.getAttribute("listStudents");

			for(Student s:list){

		%>

		<tr>
			<td><%=s.getId() %></td>
			<td><%=s.getName() %></td>
			<td><%=s.getEmail() %></td>
			<td><%=s.getCourse() %></td>
			<td><%=s.getPhone() %></td>

		</tr>
		
		
		<tr>
			    <td><%=s.getId() %></td>
			    <td><%=s.getName() %></td>
			    <td><%=s.getEmail() %></td>
			    <td><%=s.getCourse() %></td>
			    <td><%=s.getPhone() %></td>
			    <td>
				        <a href="edit?id=<%=s.getId()%>">Edit</a> |
				        <a href="delete?id=<%=s.getId()%>" onclick="return confirm('Are you sure?')">Delete</a>
			    </td>
		</tr>
		
		<%}%>
	</table>   
</body>
</html>
