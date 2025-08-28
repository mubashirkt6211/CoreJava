<%@page import="entity.EmployeeEntity"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<table border="1">
    <tr>
        <th>Id</th>
        <th>Name</th>
        <th>Role</th>
        <th>Age</th>
        <th>Action</th>
    </tr>
<%
    List<EmployeeEntity> emp = (List<EmployeeEntity>) request.getAttribute("emplist");
    if (emp != null) {
        for (EmployeeEntity e : emp) {
%>
    <tr>
        <td><%= e.getEmp_id() %></td>
        <td><%= e.getEmp_name() %></td>
        <td><%= e.getEmp_role() %></td>
        <td><%= e.getEmp_age() %></td> 
         <td> <form action="delete" method="get">
            <input type="hidden" name="id" value="<%= e.getEmp_id() %>"/>
            <input type="submit" value="Delete"/>
        </form>
       <a href="update?id=<%= e.getEmp_id() %>&name=<%= e.getEmp_name() %>&role=<%= e.getEmp_role() %>&age=<%= e.getEmp_age()%>">Update</a>
    </td>
    </tr>
<%
        }
    }
    
%>

</table>

</body>
</html>