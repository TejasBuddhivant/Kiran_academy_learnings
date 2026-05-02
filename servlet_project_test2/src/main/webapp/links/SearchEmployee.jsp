<%@ page import="com.EmployeeModel.Employee" %>

<!DOCTYPE html>
<html>
<head>
<title>Search Employee</title>

<style>
body{
    font-family: Arial;
    background:#0f172a;
    color:white;
    text-align:center;
}

.box{
    background:#1e293b;
    width:350px;
    margin:60px auto;
    padding:25px;
    border-radius:10px;
}

input,button{
    width:90%;
    padding:10px;
    margin:10px;
}

button{
    background:#06b6d4;
    border:none;
    font-weight:bold;
}

table{
    margin:auto;
    margin-top:30px;
    border-collapse:collapse;
    width:80%;
    background:#1e293b;
}

th,td{
    padding:12px;
    border:1px solid #334155;
}

th{
    background:#06b6d4;
    color:black;
}
</style>
</head>

<body>

<div class="box">
<h2>Search Employee</h2>

<form action="/servlet_project_test2/servlet_project_test2/SearchEmployee" method="post">
    <input type="text" name="EmpName"
           placeholder="Enter Employee Name" required>
    <button type="submit">Search</button>
</form>
</div>

<%
Employee emp = (Employee)request.getAttribute("employee");

if(emp != null){
%>

<h2>Employee Record</h2>

<table>
<tr>
<th>ID</th>
<th>Name</th>
<th>Designation</th>
<th>Salary</th>
<th>Username</th>
     <th>Password</th>

</tr>

<tr>
<td><%= emp.getEmpNo() %></td>
<td><%= emp.getEmpName() %></td>
<td><%= emp.getEmpDesignation() %></td>
<td><%= emp.getEmpSalary() %></td>
<td><%= emp.getEmpUserName() %></td>
    <td><%= emp.getEmpPassword() %></td>
</tr>

</table>

<%
} else if(request.getParameter("EmpName") != null){
%>

<h3>No Employee Found</h3>

<%
}
%>

</body>
</html>