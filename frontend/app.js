const API_URL = "http://localhost:8080/api/games";
let currentEditId = null;

window.onload = () => {
    loadGames();
    loadStats();
};

/* ------------------   AJOUT + MODIFICATION   ------------------ */
document.getElementById("gameForm").addEventListener("submit", async (e) => {
    e.preventDefault();

    const titre = document.getElementById("title").value.trim();
    const genre = document.getElementById("genre").value.trim();
    const plateforme = document.getElementById("platform").value.trim();

    if (!titre || !genre || !plateforme) {
        alert("Titre, Genre et Plateforme sont obligatoires.");
        return;
    }

    const game = {
        titre,
        genre: [genre],
        plateforme: [plateforme],
        editeur: document.getElementById("publisher").value || null,
        developpeur: document.getElementById("developer").value || null,
        annee_sortie: document.getElementById("releaseYear").value || null,
        metacritic_score: document.getElementById("metacritic").value || null,
        temps_jeu_heures: document.getElementById("hoursPlayed").value || null,
        termine: document.getElementById("completed").checked
    };

    let response;

    if (currentEditId === null) {
        response = await fetch(API_URL, {
            method: "POST",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify(game)
        });
    } else {
        response = await fetch(`${API_URL}/${currentEditId}`, {
            method: "PUT",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify(game)
        });

        currentEditId = null;
        document.querySelector("button[type='submit']").innerText = "Ajouter";
    }

    if (response.ok) {
        document.getElementById("gameForm").reset();
        loadGames();
        loadStats();
    }
});

/* ------------------   CHARGER JEUX   ------------------ */
async function loadGames() {
    const response = await fetch(API_URL);
    const games = await response.json();
    displayGames(games);
}

/* ------------------   AFFICHAGE JEUX   ------------------ */
function displayGames(games) {
    const listDiv = document.getElementById("gameList");

    if (games.length === 0) {
        listDiv.innerHTML = "<p>Aucun jeu trouvé.</p>";
        return;
    }

    listDiv.innerHTML = "";

    games.forEach(game => {
        const item = document.createElement("div");
        item.classList.add("game-item");

        item.innerHTML = `
            <p>
                <strong>${game.titre}</strong><br>
                🎮 ${game.plateforme.join(", ")}<br>
                🏷️ ${game.genre.join(", ")}<br>
            </p>
            <button class="edit-btn" onclick="editGame('${game.id}')">Modifier</button>
            <button class="delete-btn" onclick="deleteGame('${game.id}')">Supprimer</button>
        `;

        listDiv.appendChild(item);
    });
}

/* ------------------   SUPPRESSION   ------------------ */
async function deleteGame(id) {
    if (!confirm("Voulez-vous supprimer ce jeu ?")) return;

    await fetch(`${API_URL}/${id}`, { method: "DELETE" });
    loadGames();
    loadStats();
}

/* ------------------   MODIFIER   ------------------ */
async function editGame(id) {
    currentEditId = id;

    const response = await fetch(`${API_URL}/${id}`);
    const game = await response.json();

    document.getElementById("title").value = game.titre;
    document.getElementById("genre").value = game.genre[0];
    document.getElementById("platform").value = game.plateforme[0];
    document.getElementById("publisher").value = game.editeur || "";
    document.getElementById("developer").value = game.developpeur || "";
    document.getElementById("releaseYear").value = game.annee_sortie || "";
    document.getElementById("metacritic").value = game.metacritic_score || "";
    document.getElementById("hoursPlayed").value = game.temps_jeu_heures || "";
    document.getElementById("completed").checked = game.termine;

    document.querySelector("button[type='submit']").innerText = "Mettre à jour";
}

/* ------------------   RECHERCHE / FILTRE   ------------------ */
async function searchGames() {
    const title = document.getElementById("searchTitle").value;
    const genre = document.getElementById("searchGenre").value;
    const platform = document.getElementById("searchPlatform").value;

    let url = API_URL + "/search?";

    if (title) url += `titre=${title}&`;
    if (genre) url += `genre=${genre}&`;
    if (platform) url += `plateforme=${platform}&`;

    const response = await fetch(url);
    const games = await response.json();

    displayGames(games);
}

/* ------------------   STATISTIQUES   ------------------ */
async function loadStats() {
    const res = await fetch(API_URL + "/stats");
    const stats = await res.json();

    const plateformes = Object.entries(stats.jeuxParPlateforme)
        .map(([p, count]) => `
            <div class="stat-card">
                <span class="stat-label">${p}</span>
                <span class="stat-value">${count} jeu(x)</span>
            </div>
        `).join("");

    const genres = Object.entries(stats.jeuxParGenre)
        .map(([g, count]) => `
            <div class="stat-card">
                <span class="stat-label">${g}</span>
                <span class="stat-value">${count} jeu(x)</span>
            </div>
        `).join("");

    document.getElementById("statsBox").innerHTML = `
        <p><strong>Total de jeux :</strong> ${stats.totalJeux}</p>
        <p><strong>Total d'heures jouées :</strong> ${stats.totalHeures}</p>
        <p><strong>Jeux terminés :</strong> ${stats.jeuxTermines}</p>
        <p><strong>Jeux en cours :</strong> ${stats.jeuxEnCours}</p>
        <p><strong>Moyenne Metacritic :</strong> ${stats.moyenneMetacritic}</p>

        <div class="stats-section">
            <h3>🎮 Jeux par plateforme</h3>
            ${plateformes}
        </div>

        <div class="stats-section">
            <h3>🏷️ Jeux par genre</h3>
            ${genres}
        </div>
    `;
}

