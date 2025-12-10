package com.jeux.demo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "games")
public class Game {

    @Id
    private String id;

    private String titre;
    private List<String> genre;
    private List<String> plateforme;
    private String editeur;
    private String developpeur;
    private Integer annee_sortie;
    private Integer metacritic_score;
    private Integer temps_jeu_heures;
    private boolean termine;

    private LocalDateTime date_ajout;
    private LocalDateTime date_modification;

    public Game() {
        this.date_ajout = LocalDateTime.now();
        this.date_modification = LocalDateTime.now();
    }

    // GETTERS & SETTERS
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public List<String> getGenre() { return genre; }
    public void setGenre(List<String> genre) { this.genre = genre; }

    public List<String> getPlateforme() { return plateforme; }
    public void setPlateforme(List<String> plateforme) { this.plateforme = plateforme; }

    public String getEditeur() { return editeur; }
    public void setEditeur(String editeur) { this.editeur = editeur; }

    public String getDeveloppeur() { return developpeur; }
    public void setDeveloppeur(String developpeur) { this.developpeur = developpeur; }

    public Integer getAnnee_sortie() { return annee_sortie; }
    public void setAnnee_sortie(Integer annee_sortie) { this.annee_sortie = annee_sortie; }

    public Integer getMetacritic_score() { return metacritic_score; }
    public void setMetacritic_score(Integer metacritic_score) { this.metacritic_score = metacritic_score; }

    public Integer getTemps_jeu_heures() { return temps_jeu_heures; }
    public void setTemps_jeu_heures(Integer temps_jeu_heures) { this.temps_jeu_heures = temps_jeu_heures; }

    public boolean isTermine() { return termine; }
    public void setTermine(boolean termine) { this.termine = termine; }

    public LocalDateTime getDate_ajout() { return date_ajout; }
    public void setDate_ajout(LocalDateTime date_ajout) { this.date_ajout = date_ajout; }

    public LocalDateTime getDate_modification() { return date_modification; }
    public void setDate_modification(LocalDateTime date_modification) { this.date_modification = date_modification; }
}
