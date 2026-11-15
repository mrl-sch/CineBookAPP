const cookieBanner = document.getElementById("cookieBanner");

function SaveConsent(choice) {
    localStorage.setItem("cookieConsent", choice);

    if (choice === "refused") {
        localStorage.removeItem("cinemaId");
    }

    cookieBanner.hidden = true;
}

document.getElementById("cookieAccept").addEventListener("click", function () {
    SaveConsent("accepted");
});

document.getElementById("cookieRefuse").addEventListener("click", function () {
    SaveConsent("refused");
});

document.getElementById("cookieSettings").addEventListener("click", function () {
    cookieBanner.hidden = false;
});

cookieBanner.hidden = localStorage.getItem("cookieConsent") !== null;
