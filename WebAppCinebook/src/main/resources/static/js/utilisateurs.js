const search = document.getElementById("search");
const userCards = document.querySelectorAll("#userList .Card");

function FilterUsers() {
    const query = search.value.trim().toLowerCase();

    userCards.forEach(function (card) {
        card.hidden = !card.textContent.toLowerCase().includes(query);
    });
}

search.addEventListener("input", FilterUsers);
