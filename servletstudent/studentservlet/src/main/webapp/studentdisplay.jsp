<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Details</title>
</head>
<body>

    <h2 >Register Success</h2>

    <h3>Student Details:</h3>
    <%
        String id = (String) session.getAttribute("id");
        String name = (String) session.getAttribute("name");
        String phone = (String) session.getAttribute("phone");
    %>
    <p><strong>ID:</strong> <%= id %></p>
    <p><strong>Name:</strong> <%= name %></p>
    <p><strong>Phone:</strong> <%= phone %></p>

    <br>
</body>
</html>
