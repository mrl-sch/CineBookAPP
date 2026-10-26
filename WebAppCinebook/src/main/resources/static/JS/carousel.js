const track = document.getElementById("carouselTrack");

function ScrollTrack(direction) {
    track.scrollBy({ left: direction * track.clientWidth * 0.8, behavior: "smooth" });
}

document.getElementById("carouselPrev").addEventListener("click", function () {
    ScrollTrack(-1);
});

document.getElementById("carouselNext").addEventListener("click", function () {
    ScrollTrack(1);
});
