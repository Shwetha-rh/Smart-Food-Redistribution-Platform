// ==================================================
// PEXELS IMAGE LOADER
// ==================================================

const PEXELS_API_KEY = "3MbBjEv55U5262WVjTEJNq0oyKXNvxJGyQdbVxJzoiqEq5JxQD7chQyq";

// Load one image into an <img> element
function loadPexelsImage(elementId, query) {

    const image = document.getElementById(elementId);

    if (!image) return;

    fetch(
        `https://api.pexels.com/v1/search?query=${encodeURIComponent(query)}&per_page=1`,
        {
            headers: {
                Authorization: PEXELS_API_KEY
            }
        }
    )
    .then(response => response.json())
    .then(data => {

        if (data.photos && data.photos.length > 0) {

            image.src = data.photos[0].src.large;

        }

    })
    .catch(error => {

        console.error("Pexels Error:", error);

    });

}