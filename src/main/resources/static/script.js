
const form = document.getElementById("registrationForm");
const message = document.getElementById("message");

form.addEventListener("submit", async function(event) {

    event.preventDefault();

    const team = document.getElementById("team").value.trim();
    const captain = document.getElementById("captain").value.trim();
    const phone = document.getElementById("phone").value.trim();
    const college = document.getElementById("college").value.trim();
    const district = document.getElementById("district").value.trim();
    const confirmed = document.getElementById("confirm").checked;

    // Validate required fields
    if (!team || !captain || !phone || !college || !district) {
        showMessage("Please fill in all required fields.", "error");
        return;
    }

    // Validate mobile number
    if (!/^[0-9]{10}$/.test(phone)) {
        showMessage("Please enter a valid 10-digit mobile number.", "error");
        return;
    }

    // Validate confirmation
    if (!confirmed) {
        showMessage("Please confirm your registration details.", "error");
        return;
    }

    // Prepare registration data
    const registrationData = {
        teamName: team,
        captainName: captain,
        contactNumber: phone,
        collegeInstitution: college,
        district: district,
        informationConfirmed: confirmed
    };

    const submitButton = form.querySelector(".submit-btn");

    submitButton.disabled = true;
    submitButton.textContent = "Submitting...";

    try {

        const response = await fetch(
            "http://localhost:8080/api/registrations",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(registrationData)
            }
        );

        if (!response.ok) {
            throw new Error("Registration failed. Please try again.");
        }

        const result = await response.json();

        showMessage(
            "Congratulations, " + captain +
            "! Your team registration was successful. Registration ID: " +
            result.id,
            "success"
        );

        form.reset();

    } catch (error) {

        showMessage(
            "Unable to submit registration. Please check your connection and try again.",
            "error"
        );

        console.error(error);

    } finally {

        submitButton.disabled = false;
        submitButton.textContent = "Submit Registration ↗";

    }

});

function showMessage(text, type) {

    message.textContent = text;
    message.className = type;

    message.scrollIntoView({
        behavior: "smooth",
        block: "nearest"
    });

}
