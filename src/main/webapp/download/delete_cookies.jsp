<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cookies Deleted</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css" type="text/css"/>
</head>
<body>
    <h1>Cookies</h1>

    <p>All persistent cookies have been removed from this browser.</p>

    <p><a href="<c:url value='/download?action=viewAlbums'/>">View list of albums</a></p>
    <p><a href="<c:url value='/download?action=viewCookies'/>">View all cookies</a></p>
</body>
</html>
