package com.saraswati_team_management_service.service;

import java.util.List;

import com.saraswati_team_management_service.dto.TeamDto;
import com.saraswati_team_management_service.dto.TeamRegistrationDto;
import com.saraswati_team_management_service.dto.TeamRegistrationRequest;
import com.saraswati_team_management_service.dto.TeamRequest;
import com.saraswati_team_management_service.dto.TeamStatsDto;



public interface TeamService {
    List<TeamDto> getAllTeams();
    TeamDto getTeam(Long teamId);
    TeamStatsDto getTeamStats(Long teamId);

    TeamDto createTeam(TeamDto teamDto);
    TeamDto updateTeam(Long teamId, TeamRequest req); // ✅ must return TeamDto
    void deleteTeam(Long teamId);

    TeamDto addPlayer(Long teamId, Long playerId);
    TeamDto removePlayer(Long teamId, Long playerId);
    TeamDto changeCaptain(Long teamId, Long captainId);

    TeamRegistrationDto registerTeam(Long teamId, Long tournamentId, TeamRegistrationRequest req);
}
