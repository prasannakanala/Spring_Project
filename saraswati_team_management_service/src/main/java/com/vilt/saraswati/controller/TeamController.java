package com.vilt.saraswati.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.vilt.saraswati.dto.LoginDto;
import com.vilt.saraswati.dto.LoginResponseDto;
import com.vilt.saraswati.dto.TeamDto;
import com.vilt.saraswati.dto.TeamStatsDto;
import com.vilt.saraswati.dto.TournamentResponseDTO;
import com.vilt.saraswati.dto.UserRegistrationDto;
import com.vilt.saraswati.service.TeamService;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
public class TeamController {

    @Autowired
    private TeamService teamService;
    
    

    @GetMapping("/tournaments")
    public ResponseEntity<List<TournamentResponseDTO>> getAllTournaments() {
        return teamService.getAllTournaments();
    }
    
    @GetMapping("/tournament/{id}")
    public ResponseEntity<TournamentResponseDTO> getTournamentById(@PathVariable Long id) {
        return teamService.getTournamentById(id);
    }
    
    @GetMapping("/teams/{teamId}/tournaments")
    public ResponseEntity<List<TournamentResponseDTO>> getTournamentsByTeam(@PathVariable Long teamId){
    	 return teamService.getTournamentsByTeam(teamId);
    }
    
    
    @GetMapping("/all")
    public List<TeamDto> getAllTeams() {
        return teamService.getAllTeams();
    }

    // Fetch single team
    @GetMapping("/id/{teamId}")
    public TeamDto getTeamById(@PathVariable Long teamId) {
        return teamService.getTeam(teamId);
    }

   
}
