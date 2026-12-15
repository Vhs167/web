const canvas = document.getElementById("plot");
const ctx = canvas.getContext("2d");

const width = canvas.width;
const height = canvas.height;
const centerX = width / 2;
const centerY = height / 2;
const scale = 64;

const ALLOWED_X = [-5, -4, -3, -2, -1, 0, 1, 2, 3];
const ALLOWED_R = [1, 1.5, 2, 2.5, 3];
const X_MIN = -5;
const X_MAX = 3;

let selectedR = null;
let points = [];

Decimal.set({precision: 50, toExpNeg: -100, toExpPos: 100});

const form = document.getElementById("point-form");
const xInput = document.getElementById("x");
const yInput = document.getElementById("y");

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

    ctx.fillRect(centerX, centerY - canvasR, halfR, canvasR);

    ctx.beginPath();
    ctx.moveTo(centerX, centerY);
    ctx.lineTo(centerX - canvasR, centerY);
    ctx.lineTo(centerX, centerY - halfR);
    ctx.closePath();
    ctx.fill();

    ctx.beginPath();
    ctx.moveTo(centerX, centerY);
    ctx.arc(centerX, centerY, canvasR, 0, Math.PI / 2, false);
    ctx.closePath();
    ctx.fill();
}

function drawPoint(x, y, hit) {
    const canvasR = scale * 2;
    const pointX = centerX + (x / selectedR) * canvasR;
    const pointY = centerY - (y / selectedR) * canvasR;

    ctx.beginPath();
    ctx.arc(pointX, pointY, 4.5, 0, 2 * Math.PI);
    ctx.fillStyle = hit ? '#2ecc71' : '#ed0707';
    ctx.fill();
    ctx.strokeStyle = '#000000';
    ctx.lineWidth = 1;
    ctx.stroke();
}

function drawPoints() {
    if (!selectedR) return;
    points
        .filter(p => p.r === selectedR)
        .forEach(p => drawPoint(p.x, p.y, p.hit));
}

function redraw() {
    ctx.clearRect(0, 0, width, height);
    drawArea();
    drawCoordinates();
    drawPoints();
}

function loadPointsFromTable() {
    points = [];
    const rows = document.querySelectorAll("#results tbody tr");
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
    if (!/^-?\d+(\.\d+)?$/.test(normalized)) {
        throw new Error(`Некорректный формат ${fieldName}`);
    }

    return new Decimal(normalized);
}

function validateY(yVal) {
    const y = parseDecimal(yVal, "Y");

    if (y.lt(-5) || y.gt(5)) {
        throw new Error("Значение Y должно быть в интервале от -5 до 5");
    }
    return y.toString();
}

function validateX(xVal) {
    if (xVal === "" || xVal === null) {
        throw new Error("Выберите значение X");
    }

    const x = Number(xVal);

    if (!ALLOWED_X.includes(x)) {
        throw new Error("X должен входить в набор допустимых значений");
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

function showError(message) {
    document.getElementById("client-error").textContent = message;
}

function clearError() {
    document.getElementById("client-error").textContent = "";
}

function selectXButton(button) {
    document.querySelectorAll(".x-btn").forEach(b => b.classList.remove("active"));
    if (button) {
        button.classList.add("active");
    }
}

document.querySelectorAll(".x-btn").forEach(btn => {
    btn.addEventListener("click", () => {
        clearError();
        try {
            xInput.value = validateX(btn.dataset.x);
        } catch (err) {
            showError(err.message);
            return;
        }
        selectXButton(btn);
    });
});

document.querySelectorAll("[data-ts]").forEach(el => {
    const date = new Date(Number(el.dataset.ts));
    el.textContent = date.toLocaleString("ru-RU");
});

document.querySelectorAll('input[name="r"]').forEach(radio => {
    radio.addEventListener("change", () => {
        clearError();
        try {
            selectedR = validateR(radio.value);
        } catch (err) {
            showError(err.message);
            return;
        }
        redraw();
    });
});

yInput.addEventListener("input", () => {
    clearError();
    yInput.classList.remove("invalid");
});

form.addEventListener("submit", function (event) {
    clearError();
    yInput.classList.remove("invalid");

    try {
        validateX(xInput.value);
        yInput.value = validateY(yInput.value);

        if (!selectedR) {
            throw new Error("Выберите значение радиуса");
        }
        validateR(selectedR);

    } catch (err) {
        event.preventDefault();
        showError(err.message);
        if (err.message.includes("Y")) {
            yInput.classList.add("invalid");
        }
    }
});

canvas.addEventListener("click", function (e) {
    clearError();

    if (!selectedR) {
        showError("Выберите значение радиуса");
        return;
    }

    const rect = canvas.getBoundingClientRect();
    const clickX = (e.clientX - rect.left - canvas.clientLeft) * (width / canvas.clientWidth);
    const clickY = (e.clientY - rect.top - canvas.clientTop) * (height / canvas.clientHeight);

    const canvasR = scale * 2;
    const calcX = new Decimal(clickX - centerX).div(canvasR).times(selectedR);
    const calcY = new Decimal(centerY - clickY).div(canvasR).times(selectedR);

    try {
        if (calcX.lt(X_MIN) || calcX.gt(X_MAX)) {
            throw new Error(`X должен находиться в границах от ${X_MIN} до ${X_MAX}`);
        }
        const y = validateY(calcY.toString());
        validateR(selectedR);

        selectXButton(null);
        xInput.value = calcX.toString();
        yInput.value = y;
        form.submit();
    } catch (err) {
        showError(err.message);
    }
});


if (typeof currentR !== "undefined" && currentR !== null) {
    const radio = document.querySelector(`input[name="r"][value="${currentR}"]`);
    if (radio) {
        radio.checked = true;
        selectedR = validateR(currentR);
    }
}

loadPointsFromTable();
redraw();
