<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sign Up</title>
    <link rel="stylesheet" href="./css/signup.css">
    <style type="text/css">
		#message {
			color: red;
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
                String message = (String) request.getAttribute("signup_error_message");

				if (message != null) {
                    out.println(message);
                }

            %>
            <%=message%>
		</span>
	</div>
    <h1>Sign Up</h1>
    <form name="signupForm" action="SignupServlet" method="post" id="signupForm">
        <div>
            <label for="firstname">First Name:</label>
            <input type="text" id="firstname" name="firstname" required>
        </div>
        <div>
            <label for="lastname">Last Name:</label>
            <input type="text" id="lastname" name="lastname" required>
        </div>
        <div>
            <label for="email">Email:</label>
            <input type="email" id="email" name="email" required>
        </div>
        <div>
            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required>
        </div>
        <div>
            <label for="post">Post:</label>
            <input type="text" id="post" name="post">
        </div>
        <div>
            <label for="usertype">Type of User:</label>
            <select id="usertype" name="usertype">
                <option value="admin">Admin</option>
                <option value="user">User</option>
                <option value="guest">Guest</option>
            </select>
        </div>
        <button type="submit">Sign Up</button>
    </form>
</body>
</html>