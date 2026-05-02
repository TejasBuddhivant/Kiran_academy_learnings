<%@ page import="java.util.*" %>
<%@ page import="com.EmployeeModel.Employee" %>
<%@ page import="com.EmployeeDAOImpl.AdminDAOImpl" %>

<!DOCTYPE html>
<html>
<head>
    <title>Employee List</title>

    <style>

        body{
            font-family: Arial;
            background:#0f172a;
            color:white;
            text-align:center;
        }

        h2{
            margin-top:40px;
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

        tr:hover{
            background:#334155;
        }

        .btn{
            margin-top:30px;
            padding:10px 20px;
            border:none;
            background:#06b6d4;
            color:black;
            font-weight:bold;
            border-radius:6px;
            cursor:pointer;
        }

    </style>
</head>

<body>

<h2>Employee Records</h2>

<table>

<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Designation</th>
    <th>Salary</th>
    <th>Username</th>
     <th>Password   </th>
</tr>

<%
    AdminDAOImpl admin = new AdminDAOImpl();
    ArrayList<Employee> list = admin.ShowAllEmployees();

    for(Employee e : list){
%>

<tr>
    <td><%= e.getEmpNo() %></td>
    <td><%= e.getEmpName() %></td>
    <td><%= e.getEmpDesignation() %></td>
    <td><%= e.getEmpSalary() %></td>
    <td><%= e.getEmpUserName() %></td>
    <td><%= e.getEmpPassword() %></td>
</tr>

<%
    }
%>

</table>

<br>

<a href="./adminpage.html">
<button class="btn">Back to Admin Panel</button>
</a>

</body>
</html>