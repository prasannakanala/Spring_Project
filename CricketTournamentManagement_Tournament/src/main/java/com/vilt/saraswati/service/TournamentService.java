package com.vilt.saraswati.service;

import java.nio.file.AccessDeniedException;
import java.util.List;

import com.vilt.saraswati.dto.TournamentRequestDTO;
import com.vilt.saraswati.dto.TournamentResponseDTO;
import com.vilt.saraswati.dto.TournamentUpdateDTO;
import com.vilt.saraswati.exception.CancelledTournamentException;
import com.vilt.saraswati.model.TournamentStatus;

public interface TournamentService {

    TournamentResponseDTO createTournament(TournamentRequestDTO request);

    TournamentResponseDTO updateTournament(Long id, TournamentUpdateDTO request) throws AccessDeniedException;

    TournamentResponseDTO updateTournamentStatus(Long id, TournamentStatus status) throws CancelledTournamentException;

    TournamentResponseDTO getTournamentById(Long id);

    List<TournamentResponseDTO> getAllTournaments();
}
