const entreesParJour = {
    labels: ["16 sept.", "17 sept.", "18 sept.", "19 sept.", "20 sept.", "21 sept.", "22 sept."],
    values: [268, 241, 310, 452, 587, 503, 412]
};

const entreesParFilm = {
    labels: ["Dune : Deuxième partie", "Le Comte de Monte-Cristo", "Vice-versa 2", "La Petite Vadrouille"],
    values: [1124, 842, 613, 187]
};

const remplissageParSalle = {
    labels: ["Salle 1", "Salle 2", "Salle 3"],
    values: [78, 52, 61]
};

const PURPLE = "#A855F7";
const TEAL = "#0D9488";
const INK = "rgba(219, 219, 219, 0.6)";
const GRID = "rgba(255, 255, 255, 0.06)";

Chart.defaults.font.family = "Work Sans, Arial, sans-serif";
Chart.defaults.color = INK;

function Axis(extra) {
    return Object.assign({
        grid: { color: GRID, drawTicks: false },
        border: { display: false },
        ticks: { padding: 8 }
    }, extra);
}

function BaseOptions() {
    return {
        responsive: true,
        maintainAspectRatio: false,
        plugins: { legend: { display: false } },
        scales: { x: Axis(), y: Axis({ beginAtZero: true }) }
    };
}

new Chart(document.getElementById("chartEntrees"), {
    type: "line",
    data: {
        labels: entreesParJour.labels,
        datasets: [{
            data: entreesParJour.values,
            borderColor: PURPLE,
            backgroundColor: PURPLE,
            borderWidth: 2,
            pointRadius: 4,
            pointHoverRadius: 6,
            tension: 0.3
        }]
    },
    options: BaseOptions()
});

const filmsOptions = BaseOptions();
filmsOptions.indexAxis = "y";
filmsOptions.scales.y.grid.display = false;

new Chart(document.getElementById("chartFilms"), {
    type: "bar",
    data: {
        labels: entreesParFilm.labels,
        datasets: [{
            data: entreesParFilm.values,
            backgroundColor: PURPLE,
            borderRadius: 4,
            borderSkipped: "start",
            barPercentage: 0.6
        }]
    },
    options: filmsOptions
});

const sallesOptions = BaseOptions();
sallesOptions.scales.x.grid.display = false;
sallesOptions.scales.y.max = 100;
sallesOptions.scales.y.ticks.callback = (value) => value + " %";
sallesOptions.plugins.tooltip = { callbacks: { label: (item) => item.parsed.y + " % de remplissage" } };

new Chart(document.getElementById("chartSalles"), {
    type: "bar",
    data: {
        labels: remplissageParSalle.labels,
        datasets: [{
            data: remplissageParSalle.values,
            backgroundColor: TEAL,
            borderRadius: 4,
            borderSkipped: "bottom",
            barPercentage: 0.5
        }]
    },
    options: sallesOptions
});
