<%@ page language="java" contentType="text/html; charset=ISO-8859-1"

    pageEncoding="ISO-8859-1"%>
 
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Student Register</title>
</head>
<body>
    <h2>Register Student</h2>
    <form action="register" method="post">
    
    Name: <input type="text" name="name" > <br></br>
    Email : <input type="text" name="email" >  <br></br>
    Course: <input type="text" name="course" >  <br></br>
    Phone: <input type="text" name="phone" >  <br></br>
    <input type="submit" value="Register">

    
    </form>
    <a href="list">View All students</a>
    
    
    
</body>
</html>