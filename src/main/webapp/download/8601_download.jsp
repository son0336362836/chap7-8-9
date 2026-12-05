<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Downloads</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css" type="text/css"/>
</head>
<body>
    <h1>Downloads</h1>

    <h2><c:out value='${product.description}'/></h2>

    <table>
        <tr>
            <th>Song title</th>
            <th>Audio Format</th>
        </tr>
        <tr>
            <td>You Are a Star</td>
            <td><a href="${pageContext.request.contextPath}/sound/<c:out value='${product.code}'/>/star.mp3">MP3</a></td>
        </tr>
        <tr>
            <td>Don't Make No Difference</td>
            <td><a href="${pageContext.request.contextPath}/sound/<c:out value='${product.code}'/>/no_difference.mp3">MP3</a></td>
        </tr>
    </table>

    <p><a href="<c:url value='/download?action=viewAlbums'/>">View list of albums</a></p>
    <p><a href="<c:url value='/download?action=viewCookies'/>">View all cookies</a></p>
</body>
</html>
