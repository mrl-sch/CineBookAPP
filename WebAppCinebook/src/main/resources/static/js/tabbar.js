const BASE = "/";

const TABS = [
    { page: "accueil", label: "Accueil" },
    { page: "film", label: "Films" },
    { page: "reservations", label: "Réservations" },
    { page: "compte", label: "Compte" }
];

const CINEMAS = [
    { id: 1, nom: "Cinebook Part-Dieu", ville: "Lyon", adresse: "12 rue Servient, 69003 Lyon", salles: 3 },
    { id: 2, nom: "Cinebook Bellecour", ville: "Lyon", adresse: "5 place Bellecour, 69002 Lyon", salles: 5 },
    { id: 3, nom: "Cinebook Prado", ville: "Marseille", adresse: "36 avenue du Prado, 13006 Marseille", salles: 4 },
    { id: 4, nom: "Cinebook Centre", ville: "Lille", adresse: "2 rue Faidherbe, 59800 Lille", salles: 6 },
    { id: 5, nom: "Cinebook Atlantis", ville: "Nantes", adresse: "Route de Vannes, 44800 Saint-Herblain", salles: 8 }
];

const page = document.body.dataset.page;

function PreferenceStorage() {
    return localStorage.getItem("cookieConsent") === "refused" ? sessionStorage : localStorage;
}

function FavoriteCinema() {
    const saved = CINEMAS.find(function (cinema) {
        return cinema.id === Number(PreferenceStorage().getItem("cinemaId"));
    });

    return saved || CINEMAS[0];
}

function SaveFavoriteCinema(id) {
    PreferenceStorage().setItem("cinemaId", id);
}

function TabLinks() {
    return TABS.map(function (tab) {
        const state = tab.page === page ? " active" : "";
        return `<a href="/${tab.page}" class="Tabbar-link${state}">${tab.label}</a>`;
    }).join("");
}

function BuildTopbar() {
    const cinema = FavoriteCinema();

    document.body.insertAdjacentHTML("afterbegin", `
        <header class="Topbar">
            <img class="Topbar-logo" src="${BASE}img/Cinebook.png" alt="Cinebook">
            <nav class="Tabbar">${TabLinks()}</nav>
            <a class="Place" href="/cinemas">
                <span class="Place-city" data-city>${cinema.ville}</span>
                <span class="Place-name" data-cinema>${cinema.nom}</span>
            </a>
        </header>
    `);
}

function ShowFavoriteCinema() {
    const cinema = FavoriteCinema();

    document.querySelectorAll("[data-cinema]").forEach(function (element) {
        element.textContent = cinema.nom;
    });

    document.querySelectorAll("[data-city]").forEach(function (element) {
        element.textContent = cinema.ville;
    });
}

BuildTopbar();
ShowFavoriteCinema();
