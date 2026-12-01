<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Результат проверки</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="result-card">
        <h2>Результаты вычисления</h2>
        <table>
            <tr><th>Параметр X</th><td>${lastResult.x}</td></tr>
            <tr><th>Параметр Y</th><td>${lastResult.y}</td></tr>
            <tr><th>Параметр R</th><td>${lastResult.r}</td></tr>
            <tr>
                <th>Результат попадания</th>
                <td class="${lastResult.hit ? 'hit' : 'miss'}">
                    ${lastResult.hit ? 'Точка попала в область' : 'Точка не попала в область'}
                </td>
            </tr>
            <tr><th>Время запроса</th><td data-utc="${lastResult.currentTime}">${lastResult.currentTime}</td></tr>
            <tr><th>Время работы</th><td>${lastResult.executionTime} нс</td></tr>
        </table>
        <a class="btn-link" href="${pageContext.request.contextPath}/controller?action=clear">Вернуться назад</a></div>
    <script>
        document.querySelectorAll("[data-utc]").forEach(el => {
            el.textContent = new Date(el.dataset.utc).toLocaleString("ru-RU");
        });
    </script>
</body>
</html>