document.addEventListener("DOMContentLoaded", function () {

    const menu = document.getElementById("menuToggle");
    const nav = document.querySelector(".nav-links");

    if (menu) {

        menu.addEventListener("click", function () {

            nav.classList.toggle("active");

        });

    }

});