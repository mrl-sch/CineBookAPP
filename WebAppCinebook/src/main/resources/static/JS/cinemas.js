const citySelect = document.getElementById("city");
const cinemaList = document.getElementById("cinemaList");

function Cities() {
    return CINEMAS.map(function (cinema) {
        return cinema.ville;
    }).filter(function (ville, index, villes) {
        return villes.indexOf(ville) === index;
    });
}

function CinemaCard(cinema, favoriteId) {
    const favorite = cinema.id === favoriteId;

    return `<article class="Card">
                <div class="Card-body">
                    <h3 class="Card-title">${cinema.nom}</h3>
                    <p class="Card-meta">${cinema.adresse} · ${cinema.salles} salles</p>
                </div>
                ${favorite
                    ? `<span class="Card-status active">Mon cinéma</span>`
                    : `<button class="Btn small" data-id="${cinema.id}">Choisir</button>`}
            </article>`;
}

function ShowCinemas() {
    const favoriteId = FavoriteCinema().id;

    cinemaList.innerHTML = CINEMAS.filter(function (cinema) {
        return cinema.ville === citySelect.value;
    }).map(function (cinema) {
        return CinemaCard(cinema, favoriteId);
    }).join("");
}

function ChooseCinema(event) {
    const button = event.target.closest("[data-id]");

    if (button) {
        SaveFavoriteCinema(button.dataset.id);
        ShowCinemas();
        ShowFavoriteCinema();
    }
}

citySelect.innerHTML = Cities().map(function (ville) {
    const selected = ville === FavoriteCinema().ville ? " selected" : "";
    return `<option value="${ville}"${selected}>${ville}</option>`;
}).join("");

ShowCinemas();

citySelect.addEventListener("change", ShowCinemas);
cinemaList.addEventListener("click", ChooseCinema);
