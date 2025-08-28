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
<title>Player Details</title>
<style>
  table {
    border-collapse: collapse;
    width: 80%;
    margin: 20px auto;
  }
  th, td {
    border: 1px solid #333;
    padding: 10px;
    text-align: center;
  }
  th {
    background-color: #eee;
  }
</style>
</head>
<body>

<h1 align="center">Details</h1>

<table>
<tr>
  <th>Name</th>
  <th>Age</th>
  <th>Player</th>
  <th>Country</th>
</tr>


<%
Class.forName("com.mysql.cj.jdbc.Driver");
Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/telious", "root", "root");
PreparedStatement st = conn.prepareStatement(
    "SELECT c.conn_id, c.name, c.age, e.emp_name, cou.cou_name " +
    "FROM playerconnection c " +
    "JOIN employee e ON c.emp_id = e.emp_id " +
    "JOIN country cou ON c.cou_id = cou.cou_id"
);
ResultSet rs = st.executeQuery();
while(rs.next()){
%>
<tr>
  <td><%= rs.getString("name") %></td>
  <td><%= rs.getInt("age") %></td>
  <td><%= rs.getString("emp_name") %></td>
  <td><%= rs.getString("cou_name") %></td>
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
