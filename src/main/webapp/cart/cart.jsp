<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Your Cart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css" type="text/css"/>
</head>
<body>
    <h1>Your cart</h1>

    <c:choose>
        <c:when test="${empty cart or cart.count == 0}">
            <p>Your cart is empty.</p>
        </c:when>
        <c:otherwise>
            <table>
                <tr>
                    <th>Quantity</th>
                    <th>Description</th>
                    <th class="right">Price</th>
                    <th class="right">Amount</th>
                    <th>&nbsp;</th>
                </tr>
                <c:forEach var="item" items="${cart.items}">
                    <tr>
                        <td>
                            <form action="${pageContext.request.contextPath}/cart" method="post">
                                <input type="hidden" name="productCode" value="<c:out value='${item.product.code}'/>">
                                <input type="text" name="quantity" value="<c:out value='${item.quantity}'/>" class="quantity" size="2">
                                <input type="submit" value="Update">
                            </form>
                        </td>
                        <td><c:out value='${item.product.description}'/></td>
                        <td class="right"><c:out value='${item.product.priceCurrencyFormat}'/></td>
                        <td class="right"><c:out value='${item.totalCurrencyFormat}'/></td>
                        <td>
                            <a href="<c:url value='/cart?productCode=${item.product.code}&amp;quantity=0'/>">Remove Item</a>
                        </td>
                    </tr>
                </c:forEach>
            </table>
            <p><b>To change the quantity</b>, enter the new quantity and click on the Update button.</p>
        </c:otherwise>
    </c:choose>

    <form action="${pageContext.request.contextPath}/cart" method="post">
        <input type="hidden" name="action" value="shop">
        <input type="submit" value="Continue Shopping">
    </form>
    <form action="${pageContext.request.contextPath}/cart" method="post">
        <input type="hidden" name="action" value="checkout">
        <input type="submit" value="Checkout">
    </form>
</body>
</html>
