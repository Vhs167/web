<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Лабораторная работа 3</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <header>
        <h1>Проверка попадания точки в область</h1>
        <p>ФИО: Ягодинский Михаил Александрович</p>
        <p>Группа: P3209</p>
        <p>Вариант: 320998</p>
    </header>

    <main class="main">
        <div class="top-section">
            <section class="graph-section">
                <h2>Координатная плоскость</h2>
                <canvas id="coordinateCanvas" width="400" height="400"></canvas>
            </section>

            <section class="form-section">
                <h2>Ввод данных:</h2>
                <form id="pointForm">
                    <div class="form-group">
                        <label for="x">Выберите X:</label>
                        <select id="x" name="x" >
                            <option value="-4">-4</option>
                            <option value="-3">-3</option>
                            <option value="-2">-2</option>
                            <option value="-1">-1</option>
                            <option value="0" selected>0</option>
                            <option value="1">1</option>
                            <option value="2">2</option>
                            <option value="3">3</option>
                            <option value="4">4</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="y">Введите Y (-3 ... 5): </label>
                        <input type="text" id="y" name="y" placeholder="Введите значение Y">
                    </div>

                    <div class="form-group">
                        <p>Выберите R:</p>
                        <button type="button" class="r-btn" value="1">1</button>
                        <button type="button" class="r-btn" value="2">2</button>
                        <button type="button" class="r-btn" value="3">3</button>
                        <button type="button" class="r-btn" value="4">4</button>
                        <button type="button" class="r-btn" value="5">5</button>
                    </div>

                    <div id="errorMessage"></div>

                    <button type="submit">Проверить</button>
                </form>
            </section>
        </div>

        <section class="results-section">
            <h2>Результаты</h2>
            <table id="resultsTable">
                <thead>
                    <tr>
                        <th>X</th>
                        <th>Y</th>
                        <th>R</th>
                        <th>Результат</th>
                        <th>Дата и время</th>
                        <th>Время работы, нс.</th>
                    </tr>
                </thead>
                <tbody id="resultBody">
                    <c:forEach var="res" items="${applicationScope.resultsHistory.all}">
                        <tr
                                data-x="${res.x}" data-y="${res.y}" data-r="${res.r}" data-hit="${res.hit}">
                            <td>${res.x.toPlainString()}</td>
                            <td>${res.y.toPlainString()}</td>
                            <td>${res.r.toPlainString()}</td>
                            <td>${res.hit ? 'Попадание' : 'Промах'}</td>
                            <td data-utc="${res.currentTime}">${res.currentTime}</td>
                            <td>${res.executionTime}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </section>
    </main>

    <script src="https://cdn.jsdelivr.net/npm/decimal.js@10.4.3/decimal.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/script.js"></script>
</body>
</html>