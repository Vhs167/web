const modal = document.getElementById("modal");
const openButton = document.getElementById("open-clear");
const cancelButton = document.getElementById("cancel-clear");

let lastFocused = null;

function openModal() {
    lastFocused = document.activeElement;
    modal.hidden = false;
    cancelButton.focus();
    document.addEventListener("keydown", onKeyDown);
}

function closeModal() {
    modal.hidden = true;
    document.removeEventListener("keydown", onKeyDown);
    if (lastFocused) {
        lastFocused.focus();
    }
}

function onKeyDown(event) {
    if (event.key === "Escape") {
        closeModal();
    }
}

function formatTimes() {
    document.querySelectorAll("[data-ts]").forEach(el => {
        const date = new Date(Number(el.dataset.ts));
        el.textContent = date.toLocaleString("ru-RU");
    });
}

openButton.addEventListener("click", openModal);
cancelButton.addEventListener("click", closeModal);

modal.addEventListener("click", function (event) {
    if (event.target === modal) {
        closeModal();
    }
});

formatTimes();