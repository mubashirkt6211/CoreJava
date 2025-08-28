<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %><html><body>
<h2>Order Report</h2>
<table border="1">
    <tr><th>ID</th><th>Product</th><th>Delivery Boy</th><th>Quantity</th></tr>
    <c:forEach var="o" items="${orders}">
        <tr>
            <td>${o.id}</td>
            <td>${o.product.name}</td>
            <td>${o.deliveryBoy.name}</td>
            <td>${o.quantity}</td>
        </tr>
    </c:forEach>
</table>
</body></html>