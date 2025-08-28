<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.Connection"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Info</title>
</head>
<body>
<h1>Students Information</h1>
<table border="1" cellpadding="10">
<tr>
    <th>Name</th>
    <th>Age</th>
    <th>State</th>
    <th>District</th>
</tr>

<%
Class.forName("com.mysql.cj.jdbc.Driver");
Connection conn = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/food_delivery", "root", "root");

PreparedStatement st = conn.prepareStatement(
    "SELECT c.name, c.age, s.name, d.name " +
    "FROM connection c " +
    "JOIN state s ON c.S_id = s.id " +
    "JOIN district d ON c.D_id = d.id");

ResultSet rs = st.executeQuery();

while(rs.next()) {
%>
<tr>
    <td><%= rs.getString("name") %></td>
    <td><%= rs.getInt("age") %></td>
    <td><%= rs.getString("name") %></td>
    <td><%= rs.getString("name") %></td>
</tr>
<%
}
rs.close();
st.close();
conn.close();
%>

</table>
</body>
</html>
