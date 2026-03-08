<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>

<link rel="stylesheet" href="Newsign.css">
</head>
<body>
<div id="contaner">
<div id="form">

<h1>Welcome back,<span class="spann">Sign up</span></span></h1>
<p class="pp">Hey, Enter your details to get sign in your Account</p><br><br>

<form action="regform" method="post">
<p class="pp">Username</p>
<input class="in"  type="text" placeholder="Enter Name" name="name"><br><br>

<p class="pp">Useremail</p>
<input class="in"  type="text" placeholder="Enter Email" name="email"><br><br>

<p class="pp">Password</p>
<input class="in"  type="text" placeholder="Enter Password" name="pass"><br><br>

<input id="sign" type="submit" value="Register"/><br>

<div class="p">you have an account go to login page    <a style="color:#4E9FE5" href="login.jsp">      login </a></div>
</form>
</div>
</div>
</body>
</html>