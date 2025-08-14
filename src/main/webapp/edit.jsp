<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="com.example.model.Student" %>
<%
    Student s = (Student) request.getAttribute("student");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Edit Student</title>
</head>
<body>
    <h2>Edit Student</h2>
    <form action="update" method="post">
        <input type="hidden" name="id" value="<%=s.getId()%>">
        Name: <input type="text" name="name" value="<%=s.getName()%>" /> <br><br>
        Email: <input type="text" name="email" value="<%=s.getEmail()%>" /> <br><br>
        Course: <input type="text" name="course" value="<%=s.getCourse()%>" /> <br><br>
        Phone: <input type="text" name="phone" value="<%=s.getPhone()%>" /> <br><br>
        <input type="submit" value="Update">
    </form>
    <a href="list">Back to List</a>
</body>
</html>
