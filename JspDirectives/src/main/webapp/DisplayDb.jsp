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

<sql:query dataSource="${db }" var="result">
select * from laptop
</sql:query>

<table>
<tr>
<th>Lapno</th>
<th>Lapname</th>
<th>Lapmodel</th>
</tr>

<c:forEach var="lap" items="${result.rows }">
<tr>
<td>${lap.lapno }</td>
<td>${lap.lapname }</td>
<td>${lap.lapmodel }</td>
</tr>
</c:forEach>
</table>

</body>
</html>