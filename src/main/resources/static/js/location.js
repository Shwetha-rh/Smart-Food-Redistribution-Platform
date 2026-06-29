function getCurrentLocation() {

    const status = document.getElementById("locationStatus");

    if (!navigator.geolocation) {

        status.innerHTML = "❌ Geolocation is not supported by your browser.";

        return;

    }

    status.innerHTML = "📍 Getting your current location...";

    navigator.geolocation.getCurrentPosition(

        async function(position) {

            const latitude = position.coords.latitude;
            const longitude = position.coords.longitude;

            // Hidden Fields

            document.getElementById("latitude").value = latitude;
            document.getElementById("longitude").value = longitude;

            try {

                // Reverse Geocoding (FREE)

                const response = await fetch(

                    `https://nominatim.openstreetmap.org/reverse?format=jsonv2&lat=${latitude}&lon=${longitude}`

                );

                const data = await response.json();

                const address = data.address || {};

                // Fill Form

                document.getElementById("pickupAddress").value =
                    data.display_name || "";

                document.getElementById("city").value =
                    address.city ||
                    address.town ||
                    address.village ||
                    "";

                document.getElementById("state").value =
                    address.state || "";

                document.getElementById("pincode").value =
                    address.postcode || "";

                // Preview

                const previewLocation = document.getElementById("previewLocation");

                if (previewLocation) {

                    previewLocation.innerHTML =
                        address.city || data.display_name;

                }

                // Google Map

                const map = document.getElementById("googleMap");

                map.src =
                    `https://maps.google.com/maps?q=${latitude},${longitude}&z=16&output=embed`;

                document.getElementById("mapContainer").style.display = "block";

                status.innerHTML = "✅ Location fetched successfully.";

            }

            catch (e) {

                console.error(e);

                status.innerHTML =
                    "⚠ Location found, but address lookup failed.";

            }

        },

        function(error) {

            switch (error.code) {

                case error.PERMISSION_DENIED:

                    status.innerHTML =
                        "❌ Location permission denied.";

                    break;

                case error.POSITION_UNAVAILABLE:

                    status.innerHTML =
                        "⚠ Location unavailable.";

                    break;

                case error.TIMEOUT:

                    status.innerHTML =
                        "⌛ Location request timed out.";

                    break;

                default:

                    status.innerHTML =
                        "❌ Unable to fetch location.";

            }

        },

        {

            enableHighAccuracy: true,

            timeout: 10000,

            maximumAge: 0

        }

    );

}