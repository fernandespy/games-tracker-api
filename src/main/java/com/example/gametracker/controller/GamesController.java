package com.example.gametracker.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.gametracker.model.Game;

@RestController
@RequestMapping("/api/v1/games-tracker")
public class GamesController {

    private final List<Game> dbTemp = new ArrayList<>();

    @GetMapping("/check")
    public ResponseEntity<Map<String, String>> check() {
        return ResponseEntity.status(201).body(Map.of("message", "Game Tracker API is checked and running successfully!"));
    }

    @PostMapping("/games")
    public ResponseEntity<Map<String, String>> create(@RequestBody Game game) {
        dbTemp.add(game);
        return ResponseEntity.ok(Map.of("message", "Game created successfully!: " + game));
    }

    @GetMapping("/games")
    public ResponseEntity<Map<String, Object>> listGames() {
        return ResponseEntity.ok(Map.of("games", dbTemp));
    }
}
