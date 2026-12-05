<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Download Registration</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css" type="text/css"/>
</head>
<body>
    <h1>Download registration</h1>

    <p>To register for our downloads, enter your name and email address below.
        Then, click on the Submit button.</p>

    <form action="${pageContext.request.contextPath}/download" method="post">
        <input type="hidden" name="action" value="registerUser">

        <label class="pad_top" for="email">Email:</label>
        <input type="email" id="email" name="email" value="<c:out value='${user.email}'/>" required><br>

        <label class="pad_top" for="firstName">First Name:</label>
        <input type="text" id="firstName" name="firstName" value="<c:out value='${user.firstName}'/>" required><br>

        <label class="pad_top" for="lastName">Last Name:</label>
        <input type="text" id="lastName" name="lastName" value="<c:out value='${user.lastName}'/>" required><br>

        <label>&nbsp;</label>
        <input type="submit" value="Register" class="margin_left">
    </form>

    <p><a href="<c:url value='/download?action=viewAlbums'/>">View list of albums</a></p>
</body>
</html>
