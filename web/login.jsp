<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>

<link rel="stylesheet" href="login.css">
</head>
<body>
<div id="contaner">
<div id="form">

<h1>Welcome back , <span class="spann">Login</span></span></h1>
<p class="pp">Hey, Enter your details to get sign in your Account</p><br><br>

<form action="LoginPage" method="post">
<p class="pp">Username</p>
<input class="in"  type="text" placeholder="Enter Name" name="name1"><br><br>

<p class="pp">Password</p>
<input class="in"  type="text" placeholder="Enter Password" name="pass1"><br><br>

<input id="sign" type="submit" value="login"/><br>

<div class="p1">you did't have an account go to sign up page    <a style="color:#4E9FE5" href="registeration.jsp">Sign up </a></div>
</form>
</div>
</div>
</body>
</html>