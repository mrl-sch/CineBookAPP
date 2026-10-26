const BASE = "../../";

const NAV = {
    admin: [
        { page: "stats", label: "Stats", icon: "chart.png" },
        { page: "salles", label: "Salles", icon: "couch.png" },
        { page: "films", label: "Films", icon: "video.png" },
        { page: "seances", label: "Séances", icon: "activity.png" }
    ],
    superadmin: [
        { page: "utilisateurs", label: "Utilisateurs", icon: "Avatar.png" }
    ]
};

const CURRENT_USER = { name: "Pascal Lopez", email: "pascallopez@gmail.com" };

const role = document.body.dataset.role;
const page = document.body.dataset.page;

function NavLinks() {
    return NAV[role].map(function (link) {
        const state = link.page === page ? " active" : "";
        return `<a href="${link.page}.html" class="Sidebar-link${state}">
                    <img src="${BASE}img/${link.icon}" alt="" class="Sidebar-icon">${link.label}
                </a>`;
    }).join("");
}

function BuildSidebar() {
    document.body.insertAdjacentHTML("afterbegin", `
        <div class="Overlay" id="overlay"></div>

        <header class="Sidebar">
            <div class="Sidebar-header">
                <img class="Sidebar-header-logo" src="${BASE}img/Cinebook.png" alt="Cinebook">
            </div>

            <nav class="Sidebar-nav">${NavLinks()}</nav>

            <a class="Sidebar-user${page === "parametres" ? " active" : ""}" href="parametres.html">
                <figure class="Sidebar-avatar">
                    <img src="${BASE}img/Avatar.png" alt="">
                </figure>
                <div class="Sidebar-userInfo">
                    <p class="Sidebar-username">${CURRENT_USER.name}</p>
                    <p class="Sidebar-email">${CURRENT_USER.email}</p>
                </div>
            </a>
        </header>
    `);
}

function BuildMenuButton() {
    const header = document.querySelector(".Main-Page-header");
    header.insertAdjacentHTML("afterbegin", `
        <button class="Sidebar-open" id="openMenu" aria-label="Ouvrir le menu">
            <span></span>
            <span></span>
            <span></span>
        </button>
    `);
}

function OpenMenu() {
    document.body.classList.add("open");
}

function CloseMenu() {
    document.body.classList.remove("open");
}

BuildSidebar();
BuildMenuButton();

document.getElementById("openMenu").addEventListener("click", OpenMenu);
document.getElementById("overlay").addEventListener("click", CloseMenu);
