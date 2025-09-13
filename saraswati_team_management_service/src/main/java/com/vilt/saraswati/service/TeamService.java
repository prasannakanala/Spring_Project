package com.vilt.saraswati.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.vilt.saraswati.dto.LoginDto;
import com.vilt.saraswati.dto.LoginResponseDto;
import com.vilt.saraswati.dto.TeamDto;
//import com.vilt.saraswati.dto.TeamRegistrationDto;
//import com.vilt.saraswati.dto.TeamRegistrationRequest;
import com.vilt.saraswati.dto.TeamRequest;
import com.vilt.saraswati.dto.TeamStatsDto;
import com.vilt.saraswati.dto.TournamentResponseDTO;
import com.vilt.saraswati.dto.UserRegistrationDto;

import jakarta.validation.Valid;



public interface TeamService {
    List<TeamDto> getAllTeams();
    TeamDto getTeam(Long teamId);
    TeamStatsDto getTeamStats(Long teamId);

    TeamDto createTeam(TeamDto teamDto);
    //TeamDto updateTeam(Long teamId, TeamRequest req); //  must return TeamDto
    void deleteTeam(Long teamId);

    TeamDto addPlayer(Long teamId, Long playerId);
    TeamDto removePlayer(Long teamId, Long playerId);
    TeamDto changeCaptain(Long teamId, Long captainId);

    //TeamRegistrationDto registerTeam(Long teamId, Long tournamentId, TeamRegistrationRequest req);
	ResponseEntity<List<TournamentResponseDTO>> getAllTournaments();
	ResponseEntity<TournamentResponseDTO> getTournamentById(Long id);
	ResponseEntity<List<TournamentResponseDTO>> getTournamentsByTeam(Long teamId);
	TeamStatsDto updateTeamStats(Long teamId, TeamStatsDto statsRequest);
	ResponseEntity<?> registerUser(@Valid UserRegistrationDto user);
	ResponseEntity<LoginResponseDto> login(LoginDto dto);
}
