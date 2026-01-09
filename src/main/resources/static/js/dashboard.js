document.addEventListener("DOMContentLoaded", () => {

    requireAuth();
    loadDashboard();

});

function loadDashboard() {

    apiFetch("/api/tasks")
        .then(tasks => {

            const total = tasks.length;
            const completed = tasks.filter(t => t.status === "COMPLETED").length;
            const pending = tasks.filter(t => t.status === "PENDING").length;

            document.getElementById("totalTasks").innerText = total;
            document.getElementById("completedTasks").innerText = completed;
            document.getElementById("pendingTasks").innerText = pending;
        })
        .catch(err => {
            console.error("Dashboard load failed", err);
        });
}
