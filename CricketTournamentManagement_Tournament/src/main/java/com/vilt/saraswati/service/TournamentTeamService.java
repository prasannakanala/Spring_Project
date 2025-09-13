package com.vilt.saraswati.service;

import java.nio.file.AccessDeniedException;
import java.util.List;

import com.vilt.saraswati.dto.TournamentTeamRequestDTO;
import com.vilt.saraswati.dto.TournamentTeamResponseDTO;
import com.vilt.saraswati.model.Tournament;

public interface TournamentTeamService {

    TournamentTeamResponseDTO addTeamToTournament(TournamentTeamRequestDTO dto) throws AccessDeniedException;

    void removeTeamFromTournament(Long tournamentId, Long teamId);

    List<TournamentTeamResponseDTO> getTeamsByTournament(Long tournamentId);
    
    List<Tournament> getTournamentsByTeam(Long teamId);

}
