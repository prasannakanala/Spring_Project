package com.vilt.saraswati.service;

import java.util.List;

import com.vilt.saraswati.dto.TournamentRequestDTO;
import com.vilt.saraswati.dto.TournamentResponseDTO;
import com.vilt.saraswati.dto.TournamentUpdateDTO;

public interface TournamentService {

    TournamentResponseDTO createTournament(TournamentRequestDTO request);

    TournamentResponseDTO updateTournament(Long id, TournamentUpdateDTO request);

    String deleteTournament(Long id);

    TournamentResponseDTO getTournamentById(Long id);

    List<TournamentResponseDTO> getAllTournaments();
}
