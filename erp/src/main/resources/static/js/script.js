async function loadDashboard() {

    try {

        const response = await fetch("/api/home");

        if (!response.ok) {
            throw new Error("API request failed");
        }

        const data = await response.json();

        document.getElementById("message").textContent =
            data.message;

        document.getElementById("employees").textContent =
            data.totalEmployees;

        document.getElementById("products").textContent =
            data.totalProducts;

        document.getElementById("sales").textContent =
            data.totalSales;

    } catch (error) {

        console.error(error);

        document.getElementById("message").textContent =
            "Backend connection failed";
    }
}

loadDashboard();