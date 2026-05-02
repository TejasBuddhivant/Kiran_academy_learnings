<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!-- create login html page -->
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login</title>
    <link rel="stylesheet" href="./css/login.css">
    <style type="text/css">
		#message {
			color: green;
			font-size: 18px;
			font-weight: bold;
			margin-bottom: 20px;
		}
	</style>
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
    <h1>Login</h1>
    <form action="LoginServlet" method="post">
        <div>
            <label for="username">Username:</label>
            <input type="text" id="username" name="username" required>
        </div>
        <div>
            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required>
        </div>
        <button type="submit">Login</button>
        <p><a href="forgetpassword.jsp">Forgot Password?</a></p>
        <p>Don't have an account? <a href="signup.jsp">Sign Up</a></p>
    </form>
</body>
</html> 