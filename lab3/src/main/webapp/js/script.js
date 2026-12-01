const canvas = document.getElementById("coordinateCanvas");
const ctx = canvas.getContext("2d");

const width = canvas.width;
const height = canvas.height;
const centerX = width / 2;
const centerY = height / 2;
const scale = 64;

const ALLOWED_X = [-4,-3,-2,-1,0,1,2,3,4];
const ALLOWED_R = [1,2,3,4,5];

let currentR = null;
let points = [];

Decimal.set({precision: 50, toExpNeg: -100, toExpPos: 100});

function drawCoordinates() {
    ctx.beginPath();
    ctx.strokeStyle = '#000000';
    ctx.fillStyle = '#000000';
    ctx.lineWidth = 2;

    ctx.moveTo(0, centerY);
    ctx.lineTo(width, centerY);
    ctx.moveTo(centerX, 0);
    ctx.lineTo(centerX, height);
    ctx.stroke();

    ctx.beginPath();
    ctx.moveTo(centerX - 5, 10);
    ctx.lineTo(centerX, 0);
    ctx.lineTo(centerX + 5, 10);
    ctx.stroke();
    ctx.font = "14px sans-serif";
    ctx.fillText("y", centerX + 10, 15);

    ctx.beginPath();
    ctx.moveTo(width - 10, centerY - 5);
    ctx.lineTo(width, centerY);
    ctx.lineTo(width - 10, centerY + 5);
    ctx.stroke();
    ctx.fillText("x", width - 15, centerY - 10);

    for (let x = -2; x <= 2; x++) {
        if (x === 0) continue;
        const canvasX = centerX + x * scale;
        ctx.beginPath();
        ctx.moveTo(canvasX, centerY - 5);
        ctx.lineTo(canvasX, centerY + 5);
        ctx.stroke();

        let text = "";
        if (x === -2) text = "-R";
        else if (x === -1) text = "-R/2";
        else if (x === 1) text = "R/2";
        else if (x === 2) text = "R";
        ctx.fillText(text, canvasX - 10, centerY + 20);
    }

    for (let y = -2; y <= 2; y++) {
        if (y === 0) continue;
        const canvasY = centerY - y * scale;
        ctx.beginPath();
        ctx.moveTo(centerX - 5, canvasY);
        ctx.lineTo(centerX + 5, canvasY);
        ctx.stroke();

        let text = "";
        if (y === -2) text = "-R";
        else if (y === -1) text = "-R/2";
        else if (y === 1) text = "R/2";
        else if (y === 2) text = "R";
        ctx.fillText(text, centerX + 10, canvasY + 5);
    }
}

function drawArea() {
    ctx.fillStyle = '#3399FF';
    const canvasR = scale * 2;
    const halfR = canvasR / 2;

    ctx.fillRect(centerX - halfR, centerY - canvasR, halfR, canvasR);

    ctx.beginPath();
    ctx.moveTo(centerX, centerY);
    ctx.lineTo(centerX + halfR, centerY);
    ctx.lineTo(centerX, centerY - canvasR);
    ctx.closePath();
    ctx.fill();

    ctx.beginPath();
    ctx.moveTo(centerX, centerY);
    ctx.arc(centerX, centerY, canvasR, Math.PI / 2, Math.PI, false);
    ctx.closePath();
    ctx.fill();
}

function drawPoint(x, y, hit) {
    if (!points || points.length === 0) return;
        const canvasR = scale * 2;
        const pointX = centerX + (x / currentR) * canvasR;
        const pointY = centerY - (y / currentR) * canvasR;

        ctx.beginPath();
        ctx.arc(pointX, pointY, 4.5, 0, 2 * Math.PI);
        ctx.fillStyle = hit ? '#2ecc71' : '#ed0707';
        ctx.fill();
        ctx.strokeStyle = '#000000';
        ctx.stroke();
}

function drawPoints() {
    if (!currentR) return;
    points
        .filter(p => p.r === currentR)
        .forEach(p => drawPoint(p.x, p.y, p.hit));
}

function redraw() {
    ctx.clearRect(0, 0, width, height);
    drawArea();
    drawCoordinates();
    drawPoints();
}

document.querySelectorAll(".r-btn").forEach(btn => {
    btn.addEventListener("click", () => {
        clearError();
        try {
            currentR = validateR(btn.value);
        } catch (err) {
            showError(err.message);
            return;
        }
        document.querySelectorAll(".r-btn").forEach(b => b.classList.remove("selected"));
        btn.classList.add("selected");
        redraw();
    });
});

function loadPointsFromTable() {
    points = [];
    const rows = document.querySelectorAll("#resultBody tr");
    rows.forEach(row => {
        if (row.dataset.x !== undefined) {
            points.push({
                x: parseFloat(row.dataset.x),
                y: parseFloat(row.dataset.y),
                r: parseFloat(row.dataset.r),
                hit: row.dataset.hit === 'true'
            });
        }
    });
}

function parseDecimal(value, fieldName) {
    const normalized = String(value).trim().replace(",", ".");

    if (normalized === "") {
        throw new Error(`Введите значение ${fieldName}`);
    }
    if(!/^-?\d+(\.\d+)?$/.test(normalized)) {
        throw new Error(`Некорректный формат ${fieldName}`);
    }

    return new Decimal(normalized);
}

function validateY(yVal) {
    const norm = String(yVal).trim().replace(",", ".");
    if (norm === "") {
        throw new Error("Y должен быть числом");
    }

    const y = parseDecimal(norm, "Y");

    if (y.lte(-3) || y.gte(5)) {
        throw new Error("Значение Y должно быть в интервале от -3 до 5");
    }
    return y.toString();
}


function validateX(xVal) {
    if (xVal === "" || xVal === null) {
        throw new Error("X должен входить в набор допустимых значений");
    }

    const x = Number(xVal)

    if(!ALLOWED_X.includes(x)) {
        throw new Error("X должен входить в набор допустимых значений");
    }

    return x;
}
function validateRangeX(xVal) {
    const x = Number(xVal);
    if (x < -4 || x > 4) {
        throw new Error("X должен находиться в границах от -4 до 4");
    }

    return x;
}

function validateR(rVal) {
    const r = Number(rVal);
    if (!ALLOWED_R.includes(r)) {
        throw new Error("R должен входить в набор допустимых значений");
    }

    return r;
}

const form = document.getElementById("pointForm");
const yInput = document.getElementById("y");
const xInput = document.getElementById("x");

form.addEventListener("submit", async function (event) {
    clearError();
    yInput.classList.remove("errorY");

    try {
        event.preventDefault();
        const x = validateX(xInput.value);
        const y = validateY(yInput.value);

        if (!currentR) {
            throw new Error("Выберите значение радиуса");
        }

        const r = validateR(currentR);

        await sendPoint(x, y, r, "form");

    } catch (err) {
        showError(err.message);
        if (err.message.includes("Y")) {
            yInput.classList.add("errorY");
        }
    }
});

canvas.addEventListener("click", async function (e) {
    clearError();

    if (!currentR) {
        showError("Выберите значение радиуса");
        return;
    }

    const rect = canvas.getBoundingClientRect();
    const clickX = e.clientX - rect.left;
    const clickY = e.clientY - rect.top;

    const canvasR = scale * 2;
    const calcX = ((clickX - centerX) / canvasR) * currentR;
    const calcY = ((centerY - clickY) / canvasR) * currentR;
    try {
        const x = validateRangeX(calcX);
        const y = validateY(calcY);
        const r = validateR(currentR);

        await sendPoint(x, y, r, "canvas");
    } catch (err) {
        showError(err.message);
    }




});

async function sendPoint(x, y, r, source) {
    try {
        const response = await fetch(`/lab3/controller`, {
            method: "POST",
            headers: {
                "Content-Type" : "application/json;charset=UTF-8"
            },
            body: JSON.stringify({
                x : String(x),
                y : String(y),
                r : String(r),
                source: source}
            )});

        if (!response.ok) {
            const html = await response.text();
            const doc = new DOMParser().parseFromString(html, "text/html");
            const errorText = doc.getElementById("errorText");
            showError(errorText ? errorText.textContent.trim() : "Ошибка сервера: " + response);
            return;
        }

        sessionStorage.setItem("lastR", currentR);

        window.location.href = "/lab3/controller";
    } catch (err) {
        showError("Не удалось связаться с сервером " + err.message);
    }
}

function showError(message) {
    document.getElementById("errorMessage").textContent = message;
}

function clearError() {
    document.getElementById("errorMessage").textContent = "";
}

const savedR = sessionStorage.getItem("lastR");
if (savedR !== null) {
    const btn = document.querySelector(`.r-btn[value="${savedR}"]`);
    if(btn) {
        btn.classList.add("selected");
        currentR = validateR(savedR);
    }
    sessionStorage.removeItem("lastR");
}

document.querySelectorAll("[data-utc]").forEach(el => {
    el.textContent = new Date(el.dataset.utc).toLocaleString("ru-RU");
});

loadPointsFromTable();
redraw();