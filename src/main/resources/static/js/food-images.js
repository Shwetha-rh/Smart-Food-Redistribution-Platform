document.addEventListener("DOMContentLoaded", async () => {

    const cards = document.querySelectorAll(".food-preview-image");

    for (const img of cards) {

        const food = img.dataset.food;

        if (!food) continue;

        try {

            const response = await fetch(
                "/api/food-image?query=" +
                encodeURIComponent(food)
            );

            const data = await response.json();

            if (data.photos && data.photos.length > 0) {

                img.src = data.photos[0].src.large;

            }

        } catch (e) {

            console.log("Image not found:", food);

        }

    }

});