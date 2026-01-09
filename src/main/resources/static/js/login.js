document.addEventListener("DOMContentLoaded", function () {

    const form = document.getElementById("loginForm");
    if (!form) {
        console.error("loginForm not found");
        return;
    }

    form.addEventListener("submit", function(e) {
        e.preventDefault();

        fetch("/api/auth/login", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({
                username: document.getElementById("username").value,
                password: document.getElementById("password").value
            })
        })
        .then(res => {
            if (!res.ok) throw new Error();
            return res.json();
        })
        .then(data => {
            localStorage.setItem("token", data.token);
            window.location.href = "/dashboard.html"; // ✅ single redirect
        })
        .catch(() => {
            document.getElementById("error").classList.remove("d-none");
        });
    });

});
