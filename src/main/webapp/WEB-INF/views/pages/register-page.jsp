<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Solace | Register Page</title>
</head>
<body>

<h2>Register</h2>

<form action="register-submit" method="post">

    <!-- First Name -->
    <label>Name</label><br>
    <input type="text" name="name" placeholder="Enter Name" >
    <br><br>

    <!-- Email -->
    <label>Email</label><br>
    <input type="email" name="email" placeholder="Enter Email" >
    <br><br>

    <!-- Mobile Number -->
    <label>Mobile Number</label><br>
    <input type="text" name="mobileNumber" placeholder="Enter Mobile Number" >
    <br><br>

    <input type="submit" value="Register">

</form>

</body>
</html>
