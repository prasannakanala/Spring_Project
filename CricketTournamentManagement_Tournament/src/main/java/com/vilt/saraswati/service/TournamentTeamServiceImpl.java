package com.vilt.saraswati.service;

import java.nio.file.AccessDeniedException;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.vilt.saraswati.client.TeamClient;
import com.vilt.saraswati.dto.TournamentTeamRequestDTO;
import com.vilt.saraswati.dto.TournamentTeamResponseDTO;
import com.vilt.saraswati.exception.TeamAlreadyAssignedException;
import com.vilt.saraswati.exception.TournamentNotFoundException;
import com.vilt.saraswati.model.Tournament;
import com.vilt.saraswati.model.TournamentTeam;
import com.vilt.saraswati.model.TournamentTeamId;
import com.vilt.saraswati.repository.TournamentRepo;
import com.vilt.saraswati.repository.TournamentTeamsRepo;

import feign.FeignException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TournamentTeamServiceImpl implements TournamentTeamService {

    private final TournamentTeamsRepo tournamentTeamRepository;
    private final TournamentRepo tournamentRepository;
    private final TeamClient teamClient;

    @Override
    public TournamentTeamResponseDTO addTeamToTournament(TournamentTeamRequestDTO dto) throws AccessDeniedException {
        Tournament tournament = tournamentRepository.findById(dto.tournamentId())
                .orElseThrow(() -> new TournamentNotFoundException(dto.tournamentId()));
        
    	String name = getLoggedInUsername();
        if (!tournament.getOrganizerUserName().equals(name)) {
            throw new AccessDeniedException("You are not authorized to add teams to this tournament");
        }
        
        try {
            teamClient.getTeamById(dto.teamId());
        } catch (FeignException.NotFound e) {
            throw new IllegalArgumentException("Team not found with id: " + dto.teamId());
        }

        TournamentTeamId id = new TournamentTeamId(dto.tournamentId(), dto.teamId());

        if (tournamentTeamRepository.existsById(id)) {
            throw new TeamAlreadyAssignedException(dto.teamId(), dto.tournamentId());
        }

        TournamentTeam tournamentTeam = new TournamentTeam();
        tournamentTeam.setId(id);
        tournamentTeam.setTournament(tournament);

        TournamentTeam saved = tournamentTeamRepository.save(tournamentTeam);

        return new TournamentTeamResponseDTO(
                saved.getId().getTournamentId(),
                saved.getId().getTeamId()
        );
    }

    @Override
    public void removeTeamFromTournament(Long tournamentId, Long teamId) {
        TournamentTeamId id = new TournamentTeamId(tournamentId, teamId);
        if (!tournamentTeamRepository.existsById(id)) {
            throw new TeamAlreadyAssignedException(
                    teamId, tournamentId);
        }
        tournamentTeamRepository.deleteById(id);
    }

    
    //how do i check whether the tournament is there or not?
    @Override
    public List<TournamentTeamResponseDTO> getTeamsByTournament(Long tournamentId) {
        Tournament tournament = tournamentRepository.findById(tournamentId)
                .orElseThrow(() -> new TournamentNotFoundException(tournamentId));

        List<TournamentTeam> teams = tournamentTeamRepository.findByTournament_Id(tournamentId);
        return teams.stream()
                .map(tt -> new TournamentTeamResponseDTO(
                        tt.getId().getTournamentId(),
                        tt.getId().getTeamId()
                ))
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Tournament> getTournamentsByTeam(Long teamId) {
        List<TournamentTeam> tournamentTeams = tournamentTeamRepository.findById_TeamId(teamId);

        return tournamentTeams.stream()
                .map(TournamentTeam::getTournament)
                .toList();
    }
    
    private String getLoggedInUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication.getName();
    }
}