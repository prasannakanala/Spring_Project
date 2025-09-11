package com.vilt.saraswati.controller;

import java.nio.file.AccessDeniedException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vilt.saraswati.dto.TournamentRequestDTO;
import com.vilt.saraswati.dto.TournamentResponseDTO;
import com.vilt.saraswati.dto.TournamentUpdateDTO;
import com.vilt.saraswati.model.Tournament;
import com.vilt.saraswati.model.TournamentStatus;
import com.vilt.saraswati.service.TournamentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tournaments")
@RequiredArgsConstructor
public class TournamentController {

    private final TournamentService tournamentService;

    // PLAYER, ORGANIZER, ADMIN
    @GetMapping
    public ResponseEntity<?> getAllTournaments() {
        List<TournamentResponseDTO> tournaments = tournamentService.getAllTournaments();

        if (tournaments.isEmpty()) {
            return ResponseEntity.ok("No tournaments added yet.");
        }

        return ResponseEntity.ok(tournaments);
    }


    // PLAYER, ORGANIZER, ADMIN
    @GetMapping("/{id}")
    public ResponseEntity<TournamentResponseDTO> getTournamentById(@PathVariable Long id) {
        return ResponseEntity.ok(tournamentService.getTournamentById(id));
    }

    // ORGANIZER, ADMIN
    @PostMapping
    public ResponseEntity<?> createTournament(@Valid @RequestBody TournamentRequestDTO dto) {
    	if(dto.endDate().isBefore(dto.startDate())) {
    		return ResponseEntity.badRequest().body("End Date cannot be before start date");
    	}
        return ResponseEntity.status(HttpStatus.CREATED).body(tournamentService.createTournament(dto));
    }

    // ORGANIZER, ADMIN
    @PutMapping("/{id}")
    public ResponseEntity<?> updateTournament(
            @PathVariable Long id,
            @Valid @RequestBody TournamentUpdateDTO dto) throws AccessDeniedException {
    	
    	if(dto.endDate().isBefore(dto.startDate())) {
    		return ResponseEntity.badRequest().body("End Date cannot be before start date");
    	}
        return ResponseEntity.ok(tournamentService.updateTournament(id, dto));
    }

    //ADMIN
    @PutMapping("/{id}/status/{status}")
    public ResponseEntity<TournamentResponseDTO> updateStatus(
            @PathVariable Long id,
            @PathVariable TournamentStatus status) {

        TournamentResponseDTO updated = tournamentService.updateTournamentStatus(id, status);
        return ResponseEntity.ok(updated);
    }
}
