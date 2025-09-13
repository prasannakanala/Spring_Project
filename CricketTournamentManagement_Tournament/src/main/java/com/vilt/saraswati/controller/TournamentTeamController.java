package com.vilt.saraswati.controller;

import java.nio.file.AccessDeniedException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vilt.saraswati.dto.TournamentResponseDTO;
import com.vilt.saraswati.dto.TournamentTeamRequestDTO;
import com.vilt.saraswati.dto.TournamentTeamResponseDTO;
import com.vilt.saraswati.service.TournamentTeamService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tournament-teams")
@RequiredArgsConstructor
public class TournamentTeamController {

    private final TournamentTeamService tournamentTeamService;

    // ORGANIZER, ADMIN
    @PostMapping
    public ResponseEntity<TournamentTeamResponseDTO> addTeamToTournament(@RequestBody @Valid TournamentTeamRequestDTO dto) throws AccessDeniedException {
        TournamentTeamResponseDTO response = tournamentTeamService.addTeamToTournament(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ORGANIZER, ADMIN
    @DeleteMapping("/{tournamentId}/teams/{teamId}")
    public ResponseEntity<String> removeTeamFromTournament(@PathVariable Long tournamentId, @PathVariable Long teamId) {
        tournamentTeamService.removeTeamFromTournament(tournamentId, teamId);
        return ResponseEntity.ok("Team removed from tournament successfully");
    }

    // PLAYER, ORGANIZER, ADMIN
    @GetMapping("/tournaments/{tournamentId}/teams")
    public ResponseEntity<List<TournamentTeamResponseDTO>> getTeamsByTournament(@PathVariable Long tournamentId) {
        return ResponseEntity.ok(tournamentTeamService.getTeamsByTournament(tournamentId));
    }

    // PLAYER, ORGANIZER, ADMIN
    @GetMapping("/teams/{teamId}/tournaments")
    public ResponseEntity<List<TournamentResponseDTO>> getTournamentsByTeam(@PathVariable Long teamId) {
        return ResponseEntity.ok(
                tournamentTeamService.getTournamentsByTeam(teamId).stream()
                        .map(t -> new TournamentResponseDTO(
                                t.getId(),
                                t.getName(),
                                t.getStartDate(),
                                t.getEndDate(),
                                t.getLocation(),
                                t.getOrganizerUserName(),
                                t.getStatus()
                        ))
                        .toList()
        );
    }
}

