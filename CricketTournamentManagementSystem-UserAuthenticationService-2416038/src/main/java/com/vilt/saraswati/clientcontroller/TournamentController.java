package com.vilt.saraswati.clientcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vilt.saraswati.clients.TournamentClient;
import com.vilt.saraswati.clientsdto.TournamentRequestDTO;
import com.vilt.saraswati.clientsdto.TournamentResponseDTO;
import com.vilt.saraswati.clientsdto.TournamentUpdateDTO;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tournaments")
public class TournamentController {

    @Autowired
    private TournamentClient tournamentClient;

    @GetMapping
    public ResponseEntity<List<TournamentResponseDTO>> getAllTournaments(
            @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(tournamentClient.getAllTournaments(token));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TournamentResponseDTO> getTournamentById(@PathVariable Long id,
                                                                   @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(tournamentClient.getTournamentById(id, token));
    }

    @PostMapping
    public ResponseEntity<TournamentResponseDTO> createTournament(
            @Valid @RequestBody TournamentRequestDTO dto,
            @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(tournamentClient.createTournament(dto, token));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TournamentResponseDTO> updateTournament(@PathVariable Long id,
                                                                   @Valid @RequestBody TournamentUpdateDTO dto,
                                                                   @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(tournamentClient.updateTournament(id, dto, token));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTournament(@PathVariable Long id,
                                                   @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(tournamentClient.deleteTournament(id, token));
    }
}
