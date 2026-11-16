const BASE = "/";

const TABS = [
    { page: "accueil", label: "Accueil", icon: '<path d="M3 11l9-8 9 8v9a1 1 0 0 1-1 1h-5v-6H9v6H4a1 1 0 0 1-1-1z"/>' },
    { page: "film", label: "Films", icon: '<rect x="3" y="3" width="18" height="18" rx="2"/><path d="M7 3v18M17 3v18M3 8h4M3 16h4M17 8h4M17 16h4M3 12h18"/>' },
    { page: "reservations", label: "Réservations", icon: '<path d="M3 7h18v3a2 2 0 0 0 0 4v3H3v-3a2 2 0 0 0 0-4z"/><path d="M14 7v2M14 11v2M14 15v2"/>' },
    { page: "compte", label: "Compte", icon: '<circle cx="12" cy="8" r="4"/><path d="M4 21a8 8 0 0 1 16 0"/>' }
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
        return `<a href="/${tab.page}" class="Tabbar-link${state}" aria-label="${tab.label}">
                    <svg class="Tabbar-icon" viewBox="0 0 24 24" aria-hidden="true">${tab.icon}</svg>
                    <span class="Tabbar-label">${tab.label}</span>
                </a>`;
    }).join("");
}

function BuildTopbar() {
    const cinema = FavoriteCinema();

    document.body.insertAdjacentHTML("afterbegin", `
        <header class="Topbar">
            <a class="Topbar-home" href="/" aria-label="Cinebook - accueil">
                <img class="Topbar-logo" src="${BASE}img/Cinebook.png" alt="Cinebook">
            </a>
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
