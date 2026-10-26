const cinemaForm = document.getElementById("cinemaForm");

function ConfirmChanges(event) {
    const confirmed = confirm("Ces informations sont visibles par les spectateurs et impactent les séances programmées. Confirmer les modifications ?");

    if (!confirmed) {
        event.preventDefault();
    }
}

cinemaForm.addEventListener("submit", ConfirmChanges);
