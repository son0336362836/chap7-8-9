<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Murach's Java Servlets and JSP - Survey</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/email.css">
</head>
<body>

<div class="survey-container">

    <div class="survey-header">
        <img src="${pageContext.request.contextPath}/images/murach.jpg" alt="Murach Logo">
        <h1>Survey</h1>
        <p>If you have a moment, we'd appreciate it if you would fill out this survey.</p>
    </div>

    <form action="${pageContext.request.contextPath}/emailList" method="post">

        <input type="hidden" name="action" value="add">

        <fieldset>
            <legend>User Information</legend>

            <div class="form-row">
                <label for="firstName">First Name</label>
                <input type="text" id="firstName" name="firstName"
                       value="<c:out value='${sessionScope.user.firstName}'/>" required>
            </div>

            <div class="form-row">
                <label for="lastName">Last Name</label>
                <input type="text" id="lastName" name="lastName"
                       value="<c:out value='${sessionScope.user.lastName}'/>" required>
            </div>

            <div class="form-row">
                <label for="email">Email</label>
                <input type="email" id="email" name="email"
                       value="<c:out value='${sessionScope.user.email}'/>" required>
            </div>

            <div class="form-row">
                <label for="dateOfBirth">Date of Birth</label>
                <input type="date" id="dateOfBirth" name="dateOfBirth"
                       value="<c:out value='${sessionScope.user.dateOfBirth}'/>" required>
            </div>
        </fieldset>

        <fieldset>
            <legend>User Survey</legend>

            <div class="survey-question">
                <p class="question-title">How did you hear about us?</p>

                <div class="radio-group">
                    <label>
                        <input type="radio" name="source" value="Search engine"
                               <c:if test="${empty sessionScope.survey.source or sessionScope.survey.source == 'Search engine'}">checked</c:if>>
                        Search engine
                    </label>

                    <label>
                        <input type="radio" name="source" value="Word of mouth"
                               <c:if test="${sessionScope.survey.source == 'Word of mouth'}">checked</c:if>>
                        Word of mouth
                    </label>

                    <label>
                        <input type="radio" name="source" value="Social Media"
                               <c:if test="${sessionScope.survey.source == 'Social Media'}">checked</c:if>>
                        Social Media
                    </label>

                    <label>
                        <input type="radio" name="source" value="Other"
                               <c:if test="${sessionScope.survey.source == 'Other'}">checked</c:if>>
                        Other
                    </label>
                </div>
            </div>

            <div class="survey-question">
                <p class="question-title">
                    Would you like to receive announcements about new CDs and special offers?
                </p>

                <div class="checkbox-group">
                    <label>
                        <input type="checkbox" name="announcements" value="Yes"
                               <c:if test="${sessionScope.survey.announcements == 'Yes'}">checked</c:if>>
                        YES, I'd like that.
                    </label>

                    <label>
                        <input type="checkbox" name="offers" value="Yes"
                               <c:if test="${sessionScope.survey.offers == 'Yes'}">checked</c:if>>
                        YES, please send me special offers.
                    </label>
                </div>
            </div>

            <div class="form-row contact-row">
                <label for="contactMethod">Please contact me by</label>

                <select id="contactMethod" name="contactMethod">
                    <option value="Email or postal mail"
                            <c:if test="${sessionScope.survey.contactMethod == 'Email or postal mail'}">selected</c:if>>
                        Email or postal mail
                    </option>

                    <option value="Email only"
                            <c:if test="${sessionScope.survey.contactMethod == 'Email only'}">selected</c:if>>
                        Email only
                    </option>

                    <option value="Postal mail only"
                            <c:if test="${sessionScope.survey.contactMethod == 'Postal mail only'}">selected</c:if>>
                        Postal mail only
                    </option>
                </select>
            </div>
        </fieldset>

        <div class="form-actions">
            <button type="submit">Submit Survey</button>
        </div>

    </form>

    <p class="return-text">
        <a href="<c:url value='/'/>">Back to Home</a>
    </p>

</div>

</body>
</html>
