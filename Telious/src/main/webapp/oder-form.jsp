<h2>Place New Order</h2>

<form action="saveOrder" method="post">
    <!-- Delivery Boy Dropdown -->
    <label for="deliveryboy">Select Delivery Boy:</label>
    <select name="deliveryBoyId" id="deliveryboy">
        <c:forEach var="boy" items="${deliveryboys}">
            <option value="${boy.id}">${boy.name}</option>
        </c:forEach>
    </select>
    <br><br>

    <!-- Product Dropdown -->
    <label for="product">Select Product:</label>
    <select name="productId" id="product">
        <c:forEach var="product" items="${products}">
            <option value="${product.id}">${product.name}</option>
        </c:forEach>
    </select>
    <br><br>

    <input type="submit" value="Submit Order">
</form>
