document.addEventListener("DOMContentLoaded", function () {

    const form = document.getElementById("registerForm");
    if (!form) {
        console.error("registerForm not found");
        return;
    }

    form.addEventListener("submit", function(e) {
        e.preventDefault();

        fetch("/api/auth/register", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({
                username: document.getElementById("username").value,
                email: document.getElementById("email").value,
                password: document.getElementById("password").value
            })
        })
        .then(res => {
            if (!res.ok) throw new Error();
            window.location.href = "/login.html";
        })
        .catch(() => {
            document.getElementById("error").classList.remove("d-none");
        });
    });

});
