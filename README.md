🎮 Game Collection Manager

API REST + Interface Web pour gérer une collection personnelle de jeux vidéo.
Développé avec Spring Boot, MongoDB Atlas, et un Frontend Vanilla JS, ce projet propose un CRUD complet, un moteur de recherche, des statistiques dynamiques et une interface moderne.

🚀 Fonctionnalités principales
✔ CRUD complet
Ajouter un jeu
Modifier un jeu
Supprimer un jeu
Voir tous les jeux

✔ Recherche & filtres
Recherche par titre
Filtre par genre
Filtre par plateforme

✔ Statistiques automatiques
Endpoint : /api/games/stats
Les statistiques incluent :
Nombre total de jeux
Total d'heures jouées
Jeux terminés / en cours
Moyenne Metacritic
Répartition des jeux par genre
Répartition par plateforme

✔ Dates automatiques
date_ajout générée à la création
date_modification mise à jour à chaque modification

✔ Interface graphique moderne
Palette lilas / blanc cassé
Formulaire esthétique
Switch animé pour "Terminé ?"
Liste de jeux sous forme de cartes
Affichage des statistiques sous forme de blocs stylisés

🏗 Architecture du projet

demo/
 ├── frontend/
 │    ├── index.html
 │    ├── style.css
 │    └── app.js
 ├── src/
 │    ├── main/java/com/jeux/demo/
 │    │     ├── controller/      → API REST
 │    │     ├── service/         → Logique métier
 │    │     ├── repository/      → Connexion MongoDB
 │    │     └── model/           → Structure Game
 │    └── main/resources/
 │          └── application.properties
 ├── pom.xml
 └── README.md

🛠 Technologies utilisées
Backend
Java 17
Spring Boot
Spring Web
Spring Data MongoDB
Lombok
Base de données
MongoDB Atlas
Frontend
HTML5 / CSS3
JavaScript (Vanilla)
Fetch API

📦 Installation & Exécution
1️⃣ Cloner le projet
git clone https://github.com/<ton-user>/game-collection.git
cd game-collection

2️⃣ Configurer MongoDB
Dans application.properties, ajouter :spring.data.mongodb.uri=mongodb+srv://<username>:<password>@<cluster-url>/?retryWrites=true&w=majority
server.port=8080

3️⃣ Lancer le backend (Spring Boot)

Via Maven :
mvn spring-boot:run
Ou directement via IntelliJ (Run DemoApplication).

4️⃣ Lancer le frontend

Il suffit d’ouvrir :
frontend/index.html
Aucune installation supplémentaire n'est requise.

🧩 Endpoints API
🎮 Jeux vidéo (CRUD)
➤ Ajouter un jeu

POST /api/games
{
  "titre": "The Witcher 3",
  "genre": ["RPG"],
  "plateforme": ["PC"],
  "editeur": "CD Projekt",
  "developpeur": "CD Projekt RED",
  "annee_sortie": 2015,
  "metacritic_score": 93,
  "temps_jeu_heures": 120,
  "termine": true
}

➤ Obtenir tous les jeux
GET /api/games

➤ Obtenir un jeu spécifique
GET /api/games/{id}

➤ Modifier un jeu
PUT /api/games/{id}

➤ Supprimer un jeu
DELETE /api/games/{id}

🔍 Recherche et filtres
GET /api/games/search?titre=Halo&genre=FPS&plateforme=PC

📊 Statistiques
GET /api/games/stats

Exemple de réponse :

{
  "totalJeux": 12,
  "totalHeures": 324,
  "jeuxTermines": 5,
  "jeuxEnCours": 7,
  "moyenneMetacritic": 82,
  "jeuxParPlateforme": {
    "PC": 5,
    "PS5": 3
  },
  "jeuxParGenre": {
    "RPG": 4,
    "FPS": 3
  }
}
🎨 Interface utilisateur

Formulaire clair et responsive
Design lilas / blanc cassé
Switch moderne pour indiquer si le jeu est terminé
Liste de jeux sous forme de cartes
Statistiques regroupées et mises en forme

📌 Améliorations futures possibles

⭐ Système de favoris
⭐ Export CSV / JSON
⭐ Graphiques Chart.js pour les stats
⭐ Authentification utilisateurs
⭐ Système de pagination
⭐ Thème sombre
💡 Auteur

Projet développé par Chéïma Hamrouni
Étudiante à EFREI Paris – Développement FullStack

🟣 Licence
Libre d'utilisation dans un cadre pédagogique ou personnel.

## 🎬 Vidéo de démonstration

Vous pouvez télécharger la vidéo ici :

➡️ [Télécharger la vidéo (.mkv)](media/demo_Cheima_H.mkv)
