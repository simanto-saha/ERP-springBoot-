document.getElementById("employeeForm")
    .addEventListener("submit", async function(event) {

        event.preventDefault();

        const employee = {
            name: document.getElementById("name").value,
            department: document.getElementById("department").value,
            salary: Number(document.getElementById("salary").value)
        };

        try {

            const response = await fetch("/api/employees/add", {
                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(employee)
            });

            if (!response.ok) {
                throw new Error("Request failed");
            }

            const data = await response.json();

            document.getElementById("message").textContent =
                data.message;

            console.log(data);

        } catch (error) {

            document.getElementById("message").textContent =
                "Something went wrong";

            console.error(error);
        }
    });