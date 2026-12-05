<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Checkout</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css" type="text/css"/>
</head>
<body>
    <h1>Checkout</h1>

    <c:choose>
        <c:when test="${empty cart or cart.count == 0}">
            <p>Your cart is empty.</p>
        </c:when>
        <c:otherwise>
            <p>Thank you for your order! Here is your invoice:</p>
            <table>
                <tr>
                    <th>Quantity</th>
                    <th>Description</th>
                    <th class="right">Price</th>
                    <th class="right">Amount</th>
                </tr>
                <c:forEach var="item" items="${cart.items}">
                    <tr>
                        <td><c:out value='${item.quantity}'/></td>
                        <td><c:out value='${item.product.description}'/></td>
                        <td class="right"><c:out value='${item.product.priceCurrencyFormat}'/></td>
                        <td class="right"><c:out value='${item.totalCurrencyFormat}'/></td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>

    <br>
    <form action="${pageContext.request.contextPath}/cart" method="post">
        <input type="hidden" name="action" value="shop">
        <input type="submit" value="Continue Shopping">
    </form>
</body>
</html>
