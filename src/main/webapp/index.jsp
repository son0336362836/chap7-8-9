<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Music Store</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css" type="text/css"/>
</head>
<body>
    <h1>Music Store</h1>

    <p><a href="<c:url value='/download'/>">Download Music</a></p>
    <p><a href="<c:url value='/loadProducts'/>">CD List &amp; Cart</a></p>
    <p><a href="<c:url value='/emailList'/>">Email List &amp; Survey</a></p>
</body>
</html>
