<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.sql.*" %>
<html>
<head><title>Assignment Report</title></head>
<body>
<h2>Department-Project Assignments</h2>
<table border="1">
    <tr>
        <th>Assignment ID</th>
        <th>Department</th>
        <th>Project</th>
        <th>Description</th>
        <th>Assign Date</th>
        
    </tr>
    <%
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/telious", "root", "root");
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(
        	    "SELECT a.assign_id, d.dept_name, p.proj_name, description, assign_date " +
        	    "FROM assignment a " +
        	    "JOIN department d ON a.dept_id = d.dept_id " +
        	    "JOIN project p ON a.proj_id = p.proj_id"
        	);
        while(rs.next()) {
    %>
    <tr>
        <td><%= rs.getInt("assign_id") %></td>
        <td><%= rs.getString("dept_name") %></td>
        <td><%= rs.getString("proj_name") %></td>
        <td><%= rs.getString("description") %></td>
        <td><%= rs.getString("assign_date") %></td>
    </tr>
    <%
        }
        con.close();
    %>
</table>
</body>
</html>
