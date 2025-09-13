package com.vilt.saraswati.controller;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.vilt.saraswati.dto.AddPlayerRequest;
import com.vilt.saraswati.dto.LoginDto;
import com.vilt.saraswati.dto.LoginResponseDto;
import com.vilt.saraswati.dto.TeamDto;
//import com.vilt.saraswati.dto.TeamRegistrationDto;
//import com.vilt.saraswati.dto.TeamRegistrationRequest;
import com.vilt.saraswati.dto.TeamRequest;
import com.vilt.saraswati.dto.TeamStatsDto;
import com.vilt.saraswati.dto.TournamentResponseDTO;
import com.vilt.saraswati.dto.UserRegistrationDto;
import com.vilt.saraswati.service.TeamService;

@RestController
@RequestMapping("/api/organizer/teams")
public class OrganizerTeamController {

    @Autowired
    private TeamService teamService;
    
    // Create new team → uses TeamDto (since you want full details)
    @PostMapping
    public TeamDto createTeam(@Valid @RequestBody TeamDto teamDto) {
        return teamService.createTeam(teamDto);
    }
    
    

    // Update captain only (using TeamRequest)
    @PutMapping("/{teamId}/captain")
    public TeamDto changeCaptain(@PathVariable Long teamId,@Valid @RequestBody TeamRequest teamRequest) {
        return teamService.changeCaptain(teamId, teamRequest.getCaptainId());
    }

 // Delete a team
    @DeleteMapping("/{teamId}")
    public ResponseEntity<Void> deleteTeam(@PathVariable Long teamId) {
        teamService.deleteTeam(teamId);
        return ResponseEntity.noContent().build(); // returns 204 No Content
    }


    // Add a player to team
 // Add a player to team
    @PostMapping("/{teamId}/player")
    public TeamDto addPlayer(
            @PathVariable Long teamId,
            @Valid @RequestBody AddPlayerRequest request) {
        return teamService.addPlayer(teamId, request.getPlayerId());
    }


    // Remove a player from team
    @DeleteMapping("/{teamId}/{playerId}")
    public TeamDto removePlayer(@PathVariable Long teamId, @PathVariable Long playerId) {
        return teamService.removePlayer(teamId, playerId);
    }
    
    @PutMapping("/{teamId}/stats")
    public TeamStatsDto updateTeamStats(
            @PathVariable Long teamId,
            @RequestBody TeamStatsDto statsRequest) {
        return teamService.updateTeamStats(teamId, statsRequest);
    }
   
    
}
