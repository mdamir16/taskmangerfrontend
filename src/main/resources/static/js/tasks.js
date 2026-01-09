let editModal;
let cachedTasks = [];

document.addEventListener("DOMContentLoaded", () => {
    requireAuth();

    editModal = new bootstrap.Modal(
        document.getElementById("editTaskModal")
    );

    loadCategories();
    loadTasks();

    document.getElementById("categoryForm")
        .addEventListener("submit", createCategory);

    document.getElementById("taskForm")
        .addEventListener("submit", createTask);
});

/* =========================
   CATEGORY
   ========================= */
function createCategory(e) {
    e.preventDefault();

    const name = categoryName.value.trim();
    if (!name) return;

    apiFetch("/api/categories", {
        method: "POST",
        body: JSON.stringify({ name })
    }).then(() => {
        categoryName.value = "";
        loadCategories();
    });
}

function loadCategories() {
    apiFetch("/api/categories").then(categories => {
        taskCategory.innerHTML = "";

        if (categories.length === 0) return;

        categories.forEach((c, index) => {
            const opt = document.createElement("option");
            opt.value = c.id;
            opt.textContent = c.name;
            if (index === 0) opt.selected = true;
            taskCategory.appendChild(opt);
        });
    });
}

/* =========================
   CREATE TASK
   ========================= */
function createTask(e) {
    e.preventDefault();

    apiFetch("/api/tasks", {
        method: "POST",
        body: JSON.stringify({
            title: taskTitle.value,
            description: taskDescription.value,
            dueDate: taskDueDate.value || null,
            priority: taskPriority.value,
            status: "PENDING",
            categoryId: Number(taskCategory.value)
        })
    }).then(() => {
        e.target.reset();
        loadTasks();
    });
}

/* =========================
   LOAD TASKS
   ========================= */
function loadTasks() {
    apiFetch("/api/tasks").then(tasks => {
        cachedTasks = tasks;
        taskTable.innerHTML = "";

        tasks.forEach(t => {

            /* =========================
               STATUS LOGIC
               ========================= */
            let statusClass = "badge-status-pending";
            let statusLabel = t.status;

            if (t.status === "COMPLETED") {
                statusClass = "badge-status-completed";
            } else if (t.dueDate && new Date(t.dueDate) < new Date()) {
                statusClass = "badge-status-overdue";
                statusLabel = "OVERDUE";
            }

            /* =========================
               RENDER ROW (ALIGNED)
               ========================= */
            taskTable.innerHTML += `
                <tr>
                    <td>${t.title}</td>
                    <td>${t.description || ""}</td>
                    <td>${t.dueDate || ""}</td>
                    <td>${t.priority}</td>
                    <td>
                        <span class="badge ${statusClass}">
                            ${statusLabel}
                        </span>
                    </td>
                    <td>
                        ${t.status === "PENDING"
                            ? `<button class="btn btn-sm btn-success me-1"
                                       onclick="markCompleted(${t.id})">
                                   Complete
                               </button>`
                            : ""}
                        <button class="btn btn-sm btn-warning me-1"
                                onclick="openEditModal(${t.id})">
                            Edit
                        </button>
                        <button class="btn btn-sm btn-danger"
                                onclick="deleteTask(${t.id})">
                            Delete
                        </button>
                    </td>
                </tr>
            `;
        });
    });
}

/* =========================
   COMPLETE
   ========================= */
function markCompleted(id) {
    const task = cachedTasks.find(t => t.id === id);
    if (!task) return;

    apiFetch(`/api/tasks/${id}`, {
        method: "PUT",
        body: JSON.stringify({
            title: task.title,
            description: task.description,
            dueDate: task.dueDate,
            priority: task.priority,
            status: "COMPLETED",
            categoryId: task.categoryId
        })
    }).then(loadTasks);
}

/* =========================
   DELETE
   ========================= */
function deleteTask(id) {
    if (!confirm("Delete this task?")) return;
    apiFetch(`/api/tasks/${id}`, { method: "DELETE" })
        .then(loadTasks);
}

/* =========================
   EDIT / UPDATE
   ========================= */
function openEditModal(id) {
    const task = cachedTasks.find(t => t.id === id);
    if (!task) return;

    editTaskId.value = task.id;
    editTitle.value = task.title;
    editDescription.value = task.description || "";
    editDueDate.value = task.dueDate || "";
    editPriority.value = task.priority;
    editStatus.value = task.status;

    editModal.show();
}

function updateTask() {
    const task = cachedTasks.find(t => t.id == editTaskId.value);
    if (!task) return;

    apiFetch(`/api/tasks/${task.id}`, {
        method: "PUT",
        body: JSON.stringify({
            title: editTitle.value,
            description: editDescription.value,
            dueDate: editDueDate.value,
            priority: editPriority.value,
            status: editStatus.value,
            categoryId: task.categoryId
        })
    }).then(() => {
        editModal.hide();
        loadTasks();
    });
}