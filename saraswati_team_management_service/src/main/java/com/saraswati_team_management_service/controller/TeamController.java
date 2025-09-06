package com.saraswati_team_management_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.saraswati_team_management_service.dto.TeamDto;
import com.saraswati_team_management_service.dto.TeamStatsDto;
import com.saraswati_team_management_service.service.TeamService;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
public class TeamController {

    @Autowired
    private TeamService teamService;

    // Fetch all teams
    @GetMapping
    public List<TeamDto> getAllTeams() {
        return teamService.getAllTeams();
    }

    // Fetch single team
    @GetMapping("/{teamId}")
    public TeamDto getTeamById(@PathVariable Long teamId) {
        return teamService.getTeam(teamId);
    }

    // Fetch team stats
    @GetMapping("/{teamId}/stats")
    public TeamStatsDto getTeamStats(@PathVariable Long teamId) {
        return teamService.getTeamStats(teamId);
    }
}
