<%@ page import="java.sql.*" %>
<html>
<head><title>Assign Project</title></head>
<body>
<h2>Assign Project to Department</h2>
<form action="saveAssignment" method="post">
    Department:
    <select name="deptId">
        <%
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/telious", "root", "root");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM department");
            while(rs.next()) {
        %>
            <option value="<%=rs.getInt("dept_id")%>"><%=rs.getString("dept_name")%></option>
        <%
            }
        %>
    </select><br><br>

    Project:
    <select name="projId">
        <%
            ResultSet rs2 = stmt.executeQuery("SELECT * FROM project");
            while(rs2.next()) {
        %>
            <option value="<%=rs2.getInt("proj_id")%>"><%=rs2.getString("proj_name")%></option>
        <%
            }
            con.close();
        %>
    </select><br><br>
    <input type="text" name="desc" placeholder="Enter the description"><br><br>
    <input type="date" name="date" placeholder="Enter the Assign date"><br><br>
    
    
    <input type="submit" value="Assign">
</form>
</body>
</html>
