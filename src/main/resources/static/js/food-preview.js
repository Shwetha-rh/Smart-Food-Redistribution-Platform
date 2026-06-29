const foodTitle = document.getElementById("foodTitle");
const previewImage = document.getElementById("previewImage");

const previewTitle = document.getElementById("previewTitle");
const previewType = document.getElementById("previewType");
const previewQty = document.getElementById("previewQty");
const previewServings = document.getElementById("previewServings");

const foodType = document.getElementById("foodType");
const quantity = document.getElementById("quantityKg");
const servings = document.getElementById("servings");

let timeout;

const description =
    document.querySelector("textarea");

const previewDescription =
    document.getElementById("previewDescription");
    description.addEventListener("input", () => {

    previewDescription.textContent =
        description.value ||
        "Food description will appear here.";

});

foodTitle.addEventListener("input", () => {

    previewTitle.innerText =
        foodTitle.value || "Food Name";

    clearTimeout(timeout);

    timeout = setTimeout(loadImage, 600);

});

foodType.addEventListener("change", () => {

    previewType.innerText =
        foodType.value || "-";

});

quantity.addEventListener("input", () => {

    previewQty.innerText =
        quantity.value
            ? quantity.value + " Kg"
            : "-";

});

servings.addEventListener("input", () => {

    previewServings.innerText =
        servings.value || "-";

});

async function loadImage() {

    if (foodTitle.value.trim() === "") {

        previewImage.src =
                "/images/default-food.jpg";

        return;

    }

    previewImage.src =
        "/images/loading.gif";

    try {

        const response =
            await fetch("/api/food-image?query="
                + encodeURIComponent(foodTitle.value));

        const data =
            await response.json();

        if (
            data.photos &&
            data.photos.length > 0
        ) {

            previewImage.src =
                data.photos[0].src.large;

        }
        else {

            previewImage.src =
                "/images/default-food.jpg";

        }

    }

    catch (e) {

        previewImage.src =
            "/images/default-food.jpg";

    }

}