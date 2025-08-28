<%@page import="java.sql.*" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee Registration</title>
</head>
<body>

<h1>Employee Registration</h1>
<form action="save" method="post">
    <label for="department">Select Department:</label>
    <select name="department" id="department">
        <%

                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/telious", "root", "root");
                PreparedStatement st = conn.prepareStatement("SELECT * FROM department");
                ResultSet rs = st.executeQuery();

                while (rs.next()) {
        %>
                    <option value="<%= rs.getInt("dept_id") %>"><%= rs.getString("dept_name")%></option>
        <%
                }

                rs.close();
                st.close();
        %>
    </select>
    <br><br>
    
    <label> Select Name:</label>
    
  <select name="deliveryboy">
<%
    PreparedStatement st1 = conn.prepareStatement("SELECT * FROM deliveryboy");
    ResultSet rs1 = st1.executeQuery();

    while (rs1.next()) {
       
%>
    <option value="<%=rs1.getInt("id") %>"><%= rs1.getString("name") %></option>
<%
    }
    rs1.close();
    st1.close();
%>
</select>

    <input type="submit" value="Submit">
</form>

</body>
</html>
