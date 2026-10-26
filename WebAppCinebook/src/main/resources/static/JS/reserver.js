const ROWS = ["A", "B", "C", "D", "E", "F", "G", "H"];
const SEATS_PER_ROW = 12;
const MAX_SEATS = 6;

const TAKEN = [
    "A1", "A2", "A5", "A6", "A9", "A10", "B3", "B4", "B7", "B8", "B11", "B12",
    "C1", "C2", "C6", "C7", "C8", "D4", "D5", "D9", "D10", "D11", "E2", "E3",
    "E6", "E7", "F1", "F5", "F6", "F10", "F11", "F12", "G2", "G3", "G4", "G8",
    "G9", "H1", "H2", "H6", "H7", "H11", "H12", "C11", "C12", "D1", "E11", "G12"
];

const seatMap = document.getElementById("seatMap");
const dialog = document.getElementById("seatDialog");
const recapSeats = document.getElementById("recapSeats");
const seatBtn = document.getElementById("openSeats");
const submitBooking = document.getElementById("submitBooking");
const placesInput = document.getElementById("places");

let selected = [];

function BuildSeatMap() {
    seatMap.innerHTML = ROWS.map(function (row) {
        const seats = [];

        for (let number = 1; number <= SEATS_PER_ROW; number += 1) {
            const id = row + number;
            const taken = TAKEN.includes(id) ? " taken" : "";
            const disabled = taken ? " disabled" : "";
            seats.push(`<button class="Seat${taken}" type="button" data-seat="${id}"${disabled}>${number}</button>`);
        }

        return `<div class="Seats-row"><span class="Seats-letter">${row}</span>${seats.join("")}</div>`;
    }).join("");
}

function ToggleSeat(event) {
    const button = event.target.closest(".Seat");

    if (!button || button.disabled) {
        return;
    }

    const id = button.dataset.seat;
    const index = selected.indexOf(id);

    if (index > -1) {
        selected.splice(index, 1);
    } else if (selected.length < MAX_SEATS) {
        selected.push(id);
    } else {
        return;
    }

    button.classList.toggle("selected", index === -1);
}

function ConfirmSeats() {
    const places = selected.slice().sort();

    recapSeats.textContent = places.length ? places.join(", ") : "Aucun siège choisi";
    seatBtn.textContent = places.length ? `Sièges : ${places.join(", ")}` : "Choisir son siège";
    placesInput.value = places.join(",");
    submitBooking.disabled = places.length === 0;
    dialog.close();
}

BuildSeatMap();

seatMap.addEventListener("click", ToggleSeat);
seatBtn.addEventListener("click", function () {
    dialog.showModal();
});
document.getElementById("cancelSeats").addEventListener("click", function () {
    dialog.close();
});
document.getElementById("confirmSeats").addEventListener("click", ConfirmSeats);
