<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Login Page</title>
</head>
<body>

	<form action="login" method="post">
	        <h3> Enter Login Details</h3>
	        
	        <table>
	        <tr>
	            <td>User Name: </td>
	            <td><input type="text" name="usName" /></td>     
	        </tr>
	        <tr>
	            <td>Password: </td>
	            <td><input type="text" name="usPass" /></td><br></br>
	        </tr>   	        
	        </table>
	        <input type="submit" value="login" />
	        
	</form>

</body>
</html>