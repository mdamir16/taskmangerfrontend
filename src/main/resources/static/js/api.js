function apiFetch(url, options = {}) {
    const token = localStorage.getItem("token");

    const headers = options.headers || {};
    headers["Content-Type"] = "application/json";

    if (token) {
        headers["Authorization"] = "Bearer " + token;
    }

    return fetch(url, {
        ...options,
        headers
    }).then(res => {

        if (res.status === 401 || res.status === 403) {
            logout();
            throw new Error("Unauthorized");
        }

        // ✅ No content (POST/PUT/DELETE success)
        if (res.status === 204) {
            return null;
        }

        // ✅ If response has JSON
        const contentType = res.headers.get("content-type");
        if (contentType && contentType.includes("application/json")) {
            return res.json();
        }

        // ✅ Fallback
        return null;
    });
}
