<%-- 
    Document   : register
    Created on : Sep 12, 2025, 11:00:38 AM
    Author     : Nhat Huy
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Download registration</title>
        <link rel="stylesheet" href="styles/main.css"/>
    </head>
    <body>
        <h1>Download registration</h1>
        <p>To register for our downloads, enter your name and email <br> address below.
            Then, click on the Submit button.</p>
        <form action="download" method="post">
            <input type="hidden" name="action" value="registerUser">
            <label>Email:</label>
            <input type="email" name="email" value="${user.email}"><br>
            <label>First name:</label>
            <input type="text" name="First name" value="${user.firstname}"><br>
            <label>Last name:</label>
            <input type="text" name="Last name" value="${user.lastname}"><br>
            <label>&nbsp;</label>
            <input type="submit" value="Register" class="margin_left   ">
        </form>
    </body>
</html>
