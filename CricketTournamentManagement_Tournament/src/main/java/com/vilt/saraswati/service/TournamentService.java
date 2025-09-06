package com.vilt.saraswati.service;

import java.util.List;

import com.vilt.saraswati.dto.TournamentRequestDTO;
import com.vilt.saraswati.dto.TournamentResponseDTO;

public interface TournamentService {

    TournamentResponseDTO createTournament(TournamentRequestDTO request);

    TournamentResponseDTO updateTournament(Long id, TournamentRequestDTO request);

    void deleteTournament(Long id);

    TournamentResponseDTO getTournamentById(Long id);

    List<TournamentResponseDTO> getAllTournaments();
}
