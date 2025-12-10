package com.jeux.demo.service;

import com.jeux.demo.model.Game;
import com.jeux.demo.repository.GameRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GameService {

    private final GameRepository repository;

    @Autowired
    private MongoTemplate mongoTemplate;

    // CREATE
    public Game addGame(Game game) {
        game.setDate_ajout(LocalDateTime.now());
        game.setDate_modification(LocalDateTime.now());
        return repository.save(game);
    }

    // READ ALL
    public List<Game> getAll() {
        return repository.findAll();
    }

    // READ ONE
    public Game getById(String id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE
    public Game updateGame(String id, Game newGame) {
        Game existing = repository.findById(id).orElse(null);
        if (existing == null) return null;

        newGame.setId(id);
        newGame.setDate_ajout(existing.getDate_ajout());
        newGame.setDate_modification(LocalDateTime.now());

        return repository.save(newGame);
    }

    // DELETE
    public void deleteGame(String id) {
        repository.deleteById(id);
    }

    // SEARCH
    public List<Game> searchGames(String titre, String genre, String plateforme) {

        Query query = new Query();

        if (titre != null && !titre.isBlank()) {
            query.addCriteria(Criteria.where("titre").regex(titre, "i"));
        }

        if (genre != null && !genre.isBlank()) {
            query.addCriteria(Criteria.where("genre").in(genre));
        }

        if (plateforme != null && !plateforme.isBlank()) {
            query.addCriteria(Criteria.where("plateforme").in(plateforme));
        }

        return mongoTemplate.find(query, Game.class);
    }

    // STATS
    public Map<String, Object> getStats() {

        List<Game> games = repository.findAll();
        Map<String, Object> stats = new HashMap<>();

        stats.put("totalJeux", games.size());

        int totalHeures = games.stream()
                .filter(g -> g.getTemps_jeu_heures() != null)
                .mapToInt(Game::getTemps_jeu_heures)
                .sum();
        stats.put("totalHeures", totalHeures);

        long jeuxTermines = games.stream().filter(Game::isTermine).count();
        stats.put("jeuxTermines", jeuxTermines);
        stats.put("jeuxEnCours", games.size() - jeuxTermines);

        double moyenneMetacritic = games.stream()
                .filter(g -> g.getMetacritic_score() != null)
                .mapToInt(Game::getMetacritic_score)
                .average()
                .orElse(0);
        stats.put("moyenneMetacritic", Math.round(moyenneMetacritic));

        Map<String, Long> jeuxParPlateforme = games.stream()
                .flatMap(g -> g.getPlateforme().stream())
                .collect(Collectors.groupingBy(p -> p, Collectors.counting()));
        stats.put("jeuxParPlateforme", jeuxParPlateforme);

        Map<String, Long> jeuxParGenre = games.stream()
                .flatMap(g -> g.getGenre().stream())
                .collect(Collectors.groupingBy(g -> g, Collectors.counting()));
        stats.put("jeuxParGenre", jeuxParGenre);

        return stats;
    }
}
