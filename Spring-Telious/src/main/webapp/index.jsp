<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html><body>
<h2>Assign Project</h2>
<form action="saveAssignment" method="post">
    Department:
    <select name="deptId">
        <c:forEach var="d" items="${order}">
            <option value="${d.id}">${d.name}</option>
        </c:forEach>
    </select><br><br>

    Project:
    <select name="projId">
        <c:forEach var="p" items="${deliveyboy}">
            <option value="${p.id}">${p.name}</option>
        </c:forEach>
    </select><br><br>

    

    <input type="submit" value="Assign">
</form>
</body></html>