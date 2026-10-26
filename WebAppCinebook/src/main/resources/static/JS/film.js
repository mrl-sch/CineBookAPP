const desktop = window.matchMedia("(min-width: 992px)");
const films = document.querySelectorAll(".Film");

function SyncFilms() {
    films.forEach(function (film) {
        film.open = !desktop.matches;
    });
}

function CloseFilms(except) {
    films.forEach(function (film) {
        if (film !== except) {
            film.open = false;
        }
    });
}

function HandleHeadClick(event) {
    const film = event.currentTarget.parentElement;

    if (!desktop.matches) {
        event.preventDefault();
        location.href = film.dataset.href;
        return;
    }

    CloseFilms(film);
    film.classList.toggle("flip", film.getBoundingClientRect().right + 340 > window.innerWidth);
}

function HandleOutsideClick(event) {
    if (desktop.matches && !event.target.closest(".Film")) {
        CloseFilms();
    }
}

function HandleEscape(event) {
    if (desktop.matches && event.key === "Escape") {
        CloseFilms();
    }
}

films.forEach(function (film) {
    film.querySelector(".Film-head").addEventListener("click", HandleHeadClick);
});

SyncFilms();

desktop.addEventListener("change", SyncFilms);
document.addEventListener("click", HandleOutsideClick);
document.addEventListener("keydown", HandleEscape);
