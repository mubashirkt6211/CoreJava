<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<form action="submitForm" method="post">
    <label for="state">Select State:</label>
    <select name="stateId" id="state">
        <c:forEach var="s" items="${states}">
            <option value="${s.}">${s.name}</option>
        </c:forEach>
    </select>
</form>

<!-- Debug -->
<p>Output: ${states}</p>
