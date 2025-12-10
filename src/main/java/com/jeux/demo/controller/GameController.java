package com.jeux.demo.controller;

import com.jeux.demo.model.Game;
import com.jeux.demo.service.GameService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/games")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class GameController {

    private final GameService service;

    // CREATE
    @PostMapping
    public Game addGame(@RequestBody Game game) {
        return service.addGame(game);
    }

    // READ ALL
    @GetMapping
    public List<Game> getAll() {
        return service.getAll();
    }

    // READ ONE
    @GetMapping("/{id}")
    public Game getById(@PathVariable String id) {
        return service.getById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Game update(@PathVariable String id, @RequestBody Game game) {
        return service.updateGame(id, game);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteGame(id);
    }

    // SEARCH
    @GetMapping("/search")
    public List<Game> search(
            @RequestParam(required = false) String titre,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String plateforme
    ) {
        return service.searchGames(titre, genre, plateforme);
    }

    // STATS
    @GetMapping("/stats")
    public Map<String, Object> getStats() {
        return service.getStats();
    }
}
