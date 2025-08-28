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
<title>Insert title here</title>
</head>
<body>

<h1>Football Registration</h1>

<form action="save" method="post">

<label>Enter Your Name</label>
<input type="text" name="name"><br><br>
<label>Enter Your Age</label>
<input type="text" name="age"><br><br>


<label>Select the Player</label>
<select name="playerid">


<%

Class.forName("com.mysql.cj.jdbc.Driver");
Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/telious","root","root");
PreparedStatement st=conn.prepareStatement("select * from employee");
ResultSet rs=st.executeQuery();
while(rs.next()){

	%>
	
	<option value="<%= rs.getInt("emp_id")%>"><%=rs.getString("emp_name") %></option>
	
	<%
}

%>

</select><br><br>

<label>Select the Player Country</label>

<select name="coutryid">
<% 
PreparedStatement st1=conn.prepareStatement("select * from country");
ResultSet rs1=st1.executeQuery();
while(rs1.next()){
	%>
	
	<option value="<%=rs1.getInt("cou_id")%>"><%=rs1.getString("cou_name") %></option>
	<%
}

 %>
</select><br><br>

<input type="submit" value="submit">


</form>

</body>
</html>