const viewToggle = document.getElementById("viewToggle");
const seanceList = document.getElementById("seanceList");
const schedule = document.getElementById("schedule");
const addSeance = document.getElementById("addSeance");

function ToggleView() {
    const showSchedule = schedule.hidden;

    schedule.hidden = !showSchedule;
    seanceList.hidden = showSchedule;
    addSeance.hidden = showSchedule;
    viewToggle.textContent = showSchedule ? "Voir la liste" : "Voir le planning";
}

viewToggle.addEventListener("click", ToggleView);
