<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="Model.StudentsFeild" %>
<html>
<head>
    <title>Student List</title>
</head>
<body>
<h2>Registered Students</h2>
<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Age</th>
        <th>Place</th>
        <th>Username</th>
        <th>Password</th>
        <th>Actions</th>
    </tr>
    <%
        List<StudentsFeild> students = (List<StudentsFeild>) request.getAttribute("students");
        if (students != null) {
            for (StudentsFeild s : students) {
    %>
    <tr>
        <td><%= s.getStdId() %></td>
        <td><%= s.getStdName() %></td>
        <td><%= s.getStdEmail() %></td>
        <td><%= s.getStdAge() %></td>
        <td><%= s.getStdPlace() %></td>
        <td><%= s.getLogin().getLoginUsername()%></td>
         <td><%= s.getLogin().getLoginPassword()%></td>
         <td> <form action="deletestudent" method="get">
            <input type="hidden" name="id" value="<%= s.getStdId() %>"/>
            <input type="submit" value="Delete"/>
        </form>
    </td>
        
    </tr>
    <%
            }
        }
    %>
</table>

</body>
</html>
