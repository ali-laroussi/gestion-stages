async function api(url, options = {}) {
    const response = await fetch(url, {
        credentials: "include",
        headers: { "Content-Type": "application/json", ...(options.headers || {}) },
        ...options
    });
    if (response.status === 204) {
        return null;
    }
    const text = await response.text();
    const data = text ? JSON.parse(text) : null;
    if (!response.ok) {
        const message = data && data.message ? data.message : "Erreur " + response.status;
        throw new Error(message);
    }
    return data;
}

function showMessage(text, ok) {
    const box = document.getElementById("msg");
    if (!box) return;
    box.className = "alert " + (ok ? "alert-ok" : "alert-err");
    box.textContent = text;
    box.style.display = "block";
}

function logout() {
    api("/api/auth/logout", { method: "POST" }).finally(() => {
        window.location.href = "/";
    });
}

async function requireRole(role) {
    try {
        const me = await api("/api/auth/me");
        if (me.role !== role) {
            window.location.href = "/";
            return null;
        }
        const name = document.getElementById("userName");
        if (name) {
            name.textContent = me.prenom + " " + me.nom;
        }
        return me;
    } catch (e) {
        window.location.href = "/";
        return null;
    }
}

function pageHome(role) {
    if (role === "ADMIN") return "/admin.html";
    if (role === "ENSEIGNANT") return "/enseignant.html";
    return "/etudiant.html";
}

function afficherOnglet(id, ids) {
    ids.forEach(section => {
        const el = document.getElementById(section);
        if (el) el.classList.toggle("hidden", section !== id);
    });
    document.querySelectorAll(".tabs button").forEach(btn => {
        btn.classList.toggle("active", btn.dataset.tab === id);
    });
}

async function chargerNotifications() {
    const liste = document.getElementById("notifications");
    const badge = document.getElementById("notifBadge");
    if (!liste) return;
    const notifications = await api("/api/notifications");
    const nonLues = notifications.filter(n => !n.lu).length;
    if (badge) {
        badge.textContent = nonLues;
        badge.style.display = nonLues > 0 ? "inline-block" : "none";
    }
    if (notifications.length === 0) {
        liste.innerHTML = "<p class='muted'>Aucune notification.</p>";
        return;
    }
    liste.innerHTML = notifications.map(n => `
        <div class="notif-item ${n.lu ? "" : "unread"}">
            <div>${n.message}</div>
            <div class="muted">${n.dateCreation}</div>
            ${n.lu ? "" : `<button onclick="lireNotification(${n.id})">Marquer comme lue</button>`}
        </div>`).join("");
}

async function lireNotification(id) {
    await api("/api/notifications/" + id + "/lire", { method: "PUT" });
    await chargerNotifications();
}

async function lireToutesNotifications() {
    await api("/api/notifications/lire-tout", { method: "PUT" });
    await chargerNotifications();
}
