<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard</title>
    <link rel="stylesheet" href="./css/dashboard.css">
</head>
<body class="container">
	<div id="div_1">
    		<span id="message">
    			<%
                    String message = (String) request.getAttribute("signup_success_message");


    				if (message != null) {
                        out.println(message);
                    }

                %>
                <%=message%>
    		</span>
    	</div>
    <h1>Welcome to the Dashboard</h1>
    <div class="buttons">
        <button onclick="location.href='addemployee.jsp'">Add Employee</button>
        <button onclick="location.href='viewemployee.jsp'">View Employee</button>
    </div>
    <div class="buttons">
        <button onclick="location.href='SearchEmployee.jsp'">SearchEmployee</button>
        <button onclick="location.href='viewdepartment.jsp'">View Department</button>
        <button onclick="location.href='logout.jsp'">Logout</button>   
    </div>
</body> 
</html>