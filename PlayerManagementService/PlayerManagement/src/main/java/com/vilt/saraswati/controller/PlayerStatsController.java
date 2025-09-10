package com.vilt.saraswati.controller;

import com.vilt.saraswati.dto.PlayerStatsDto;
import com.vilt.saraswati.Model.Player;
import com.vilt.saraswati.Service.PlayerStatsServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/playerStats")
public class PlayerStatsController {

    private final PlayerStatsServiceImpl playerStatsService;

    @Autowired
    public PlayerStatsController(PlayerStatsServiceImpl playerStatsService) {
        this.playerStatsService = playerStatsService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlayerStatsDto> getStats(@PathVariable long id) {
        return ResponseEntity.ok(playerStatsService.getStats(id));
    }

    @GetMapping("/{id}/matches-played")
    public ResponseEntity<Integer> getMatchesPlayed(@PathVariable long id) {
        return ResponseEntity.ok(playerStatsService.getMatchesPlayed(id));
    }

    @PutMapping("/{id}/matches-played")
    public ResponseEntity<PlayerStatsDto> updateMatchesPlayed(
            @PathVariable long id,
            @RequestParam int matchesPlayed) {
        return ResponseEntity.ok(playerStatsService.updateMatchesPlayed(id, matchesPlayed));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlayerStatsDto> updateStats(
            @PathVariable long id,
            @Valid @RequestBody PlayerStatsDto updatedStats) {
        return ResponseEntity.ok(playerStatsService.updateStats(id, updatedStats));
    }

    @GetMapping("/{id}/player")
    public ResponseEntity<Player> getPlayerFromStats(@PathVariable long id) {
        return ResponseEntity.ok(playerStatsService.getPlayerFromStats(id));
    }

    @PostMapping("/player/{playerId}")
    public ResponseEntity<PlayerStatsDto> createStatsForPlayer(
            @PathVariable Long playerId,
            @Valid @RequestBody PlayerStatsDto statsDto) {
        return ResponseEntity.ok(playerStatsService.createStatsForPlayer(playerId, statsDto));
    }



}
