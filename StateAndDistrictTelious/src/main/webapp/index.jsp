<%@page import="java.sql.PreparedStatement"%>
<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.Connection"%>
<%@page import="java.sql.DriverManager"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Registration</title>
</head>
<body>

<h1>Student Registration</h1>

<form action="saveStudent" method="post">

<label>Enter the Student Name:</label>
<input type="text" name="name"><br><br>

<label>Enter the Student Age:</label>
<input type="text" name="age"><br><br>

<label>Select Your States:</label>
<select name="stateid">
<%
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/food_delivery", "root", "root");
    PreparedStatement st = conn.prepareStatement("SELECT * FROM state");
    ResultSet rs = st.executeQuery();

    while (rs.next()) {
%>
    <option value="<%= rs.getInt("id") %>"><%= rs.getString("name") %></option>
<%
    }
%>
</select>
<br><br>

<label>Select Your Districts:</label>
<select name="districtid">

<%
PreparedStatement st1=conn.prepareStatement("select * from district");
ResultSet rs1=st1.executeQuery();

while(rs1.next()){
%>

<option value="<%=rs1.getInt("id")%>"><%=rs1.getString("name") %></option>

<% 	
}
%>

</select><br><br>
<input type="submit" value="save">
</form>

</body>
</html>
