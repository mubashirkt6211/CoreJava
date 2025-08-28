<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/sql" prefix="sql" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>


<sql:setDataSource var="db" driver="com.mysql.cj.jdbc.Driver"
url="jdbc:mysql://localhost:3306/employee_details"
user="root"
password="root"
/>

<form action="" method="post">
<label>LaptopNo</label>
<input type="text" placeholder="Enter the Laptop Number :" name="no"><br><br>
<label>LaptopName</label>
<input type="text" placeholder="Enter the Laptop Name :" name="name"><br><br>
<label>LaptopModel</label>
<input type="text" placeholder="Enter the Laptop Model :" name="model"><br><br>
<input type="submit" value="Submit">
</form>

<c:if test="${param.no!=null && param.name!=null && param.model!=null }">
<sql:update dataSource="${db }">
insert into laptop values(?,?,?)
<sql:param value="${param.no }"></sql:param>
<sql:param value="${param.name }"></sql:param>
<sql:param value="${param.model }"></sql:param>
</sql:update>
<p>Inserted Success</p>
</c:if>

</body>
</html>