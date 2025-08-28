<%@page import="Model.StudentEntity"%>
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
        <th>Email</th>
        <th>Age</th>
        <th>Action</th>
    </tr>
<%
      List<StudentEntity> student=(List<StudentEntity>) request.getAttribute("studentlist");
    if (student != null) {
        for (StudentEntity s : student) {
%>
    <tr>
        <td><%= s.getStd_id() %></td>
        <td><%= s.getStd_name() %></td>
        <td><%=s.getStd_email() %></td>
        <td><%= s.getStd_age() %></td> 
         <td> <form action="delete" method="get">
            <input type="hidden" name="id" value="<%= s.getStd_id() %>"/>
            <input type="submit" value="Delete"/>
        </form>
      <a href="update?id=<%= s.getStd_id() %>&name=<%= s.getStd_name() %>&email=<%= s.getStd_email() %>&age=<%= s.getStd_age() %>">Update</a>
    </td>
    </tr>
<%
        }
    }
    
%>

</table>

</body>
</html>