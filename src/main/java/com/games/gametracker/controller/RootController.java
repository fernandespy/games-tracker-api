package com.games.gametracker.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RootController {

    @GetMapping("/")
    public ResponseEntity<Map<String, String>> readRoot() {
        return ResponseEntity.ok(Map.of("message", "API rodando com sucesso!"));
    }
}
