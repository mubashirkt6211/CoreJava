<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<jsp:useBean id="emp" class="Model.Employee"></jsp:useBean>
<jsp:setProperty property="empid" name="emp" value="101"/>
<jsp:setProperty property="empname" name="emp" value="mubashir"/>
<jsp:setProperty property="empage" name="emp" value="20"/>

<h1>Employee Data: </h1>
<p><jsp:getProperty property="empid" name="emp"/></p>
<p><jsp:getProperty property="empname" name="emp"/></p>
<p><jsp:getProperty property="empage" name="emp"/></p>
</body>
</html>