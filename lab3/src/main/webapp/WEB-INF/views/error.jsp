<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
    <head>
        <meta charset="UTF-8">
        <title>Ошибка</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>
    <body>

        <div class="result-card">
            <h2>Ошибка</h2>
            <p id="errorText"><c:out value="${error}"/></p>
            <a href="${pageContext.request.contextPath}/controller?action=clear">Вернуться назад</a>
        </div>
    </body>
</html>