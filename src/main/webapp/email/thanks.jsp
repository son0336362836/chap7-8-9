<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Thank You - Murach Survey</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/email.css">
</head>
<body>

<div class="survey-container result-container">

    <div class="result-header">
        <h1>Thank You!</h1>
        <p>Thanks for joining our email list.</p>
        <p>Here is the information that you entered:</p>
    </div>

    <fieldset>
        <legend>User Information</legend>

        <div class="result-row">
            <label>First Name</label>
            <span><c:out value='${sessionScope.user.firstName}'/></span>
        </div>

        <div class="result-row">
            <label>Last Name</label>
            <span><c:out value='${sessionScope.user.lastName}'/></span>
        </div>

        <div class="result-row">
            <label>Email</label>
            <span><c:out value='${sessionScope.user.email}'/></span>
        </div>

        <div class="result-row">
            <label>Date of Birth</label>
            <span><c:out value='${sessionScope.user.dateOfBirth}'/></span>
        </div>
    </fieldset>

    <fieldset>
        <legend>User Survey</legend>

        <div class="result-row">
            <label>Heard about us</label>
            <span><c:out value='${sessionScope.survey.source}'/></span>
        </div>

        <div class="result-row">
            <label>Announcements</label>
            <span><c:out value='${sessionScope.survey.announcements}'/></span>
        </div>

        <div class="result-row">
            <label>Special Offers</label>
            <span><c:out value='${sessionScope.survey.offers}'/></span>
        </div>

        <div class="result-row">
            <label>Contact Method</label>
            <span><c:out value='${sessionScope.survey.contactMethod}'/></span>
        </div>
    </fieldset>

    <fieldset>
        <legend>Additional Information</legend>

        <div class="result-row">
            <label>Current Date</label>
            <span><c:out value='${requestScope.currentDate}'/></span>
        </div>

        <div class="result-row">
            <label>First User Email</label>
            <span><c:out value='${sessionScope.users[0].email}'/></span>
        </div>

        <div class="result-row">
            <label>Second User Email</label>
            <span><c:out value='${sessionScope.users[1].email}'/></span>
        </div>

        <div class="result-row">
            <label>Customer Service</label>
            <span><c:out value='${initParam.custServEmail}'/></span>
        </div>
    </fieldset>

    <p class="return-text">
        To enter another email address, click the button below.
    </p>

    <form action="${pageContext.request.contextPath}/emailList" method="post">
        <input type="hidden" name="action" value="join">
        <div class="form-actions">
            <button type="submit">Return</button>
        </div>
    </form>

    <p class="return-text">
        <a href="<c:url value='/'/>">Back to Home</a>
    </p>

</div>

</body>
</html>
