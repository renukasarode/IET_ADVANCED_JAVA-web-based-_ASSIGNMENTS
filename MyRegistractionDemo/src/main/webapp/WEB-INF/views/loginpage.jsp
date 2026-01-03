<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<form action="/MySpringMVCDemo/login/validateuser" method="post">

UserName:<input type="text" id="u1" name="user"><br>
Password:<input type="text" id="p1" name="pass"><br>
<button type="submit" id="btn" name="btn">Login</button>

</form>
   <a href="registerme">Register me? </a> / <a href="#">Forgot password?</a>

</body>
</html>