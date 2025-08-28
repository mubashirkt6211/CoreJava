<%@ page import="java.sql.*" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Assign Order For Delivery Boy</title>
</head>
<body>

<h2>Assign Order For Delivery Boy's</h2>

<form action="save" method="post">
    <%
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs1 = null;
        ResultSet rs2 = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/telious", "root", "root");

            stmt = conn.createStatement();
    %>

    <!-- Order Dropdown -->
    <label for="orderId">Select Order:</label>
    <select name="orderId">
        <%
            rs1 = stmt.executeQuery("SELECT * FROM orders");
            while (rs1.next()) {
        %>
            <option value="<%= rs1.getInt("id") %>"><%= rs1.getString("name") %></option>
        <%
            }
        %>
    </select>

    <br><br>

    <!-- Delivery Boy Dropdown -->
    <label for="deliveryBoyId">Select Delivery Boy:</label>
    <select name="deliveryBoyId">
        <%
            rs2 = stmt.executeQuery("SELECT * FROM deliveryboy");
            while (rs2.next()) {
        %>
            <option value="<%= rs2.getInt("id") %>"><%= rs2.getString("name") %></option>
        <%
            }
        %>
    </select>

    <br><br>
    <input type="submit" value="Assign Order">

    <%
        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        } finally {
            try { if (rs1 != null) rs1.close(); } catch (Exception e) {}
            try { if (rs2 != null) rs2.close(); } catch (Exception e) {}
            try { if (stmt != null) stmt.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    %>
</form>

</body>
</html>
