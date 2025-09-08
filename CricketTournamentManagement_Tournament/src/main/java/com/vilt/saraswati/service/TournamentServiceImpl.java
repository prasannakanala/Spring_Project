package com.vilt.saraswati.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.vilt.saraswati.dto.TournamentRequestDTO;
import com.vilt.saraswati.dto.TournamentResponseDTO;
import com.vilt.saraswati.dto.TournamentUpdateDTO;
import com.vilt.saraswati.exception.TournamentNotFoundException;
import com.vilt.saraswati.model.Tournament;
import com.vilt.saraswati.repository.TournamentRepo;

@Service
public class TournamentServiceImpl implements TournamentService {

    private final TournamentRepo tournamentRepository;

    public TournamentServiceImpl(TournamentRepo tournamentRepository) {
        this.tournamentRepository = tournamentRepository;
    }

    @Override
    public TournamentResponseDTO createTournament(TournamentRequestDTO request) {
        Tournament tournament = toEntity(request);
        Tournament saved = tournamentRepository.save(tournament);
        return toDto(saved);
    }

    @Override
    public TournamentResponseDTO updateTournament(Long id, TournamentUpdateDTO request) {
        Tournament existing = tournamentRepository.findById(id)
                .orElseThrow(() -> new TournamentNotFoundException(id));

        existing.setName(request.name());
        existing.setStartDate(request.startDate());
        existing.setEndDate(request.endDate());
        existing.setLocation(request.location());

        Tournament updated = tournamentRepository.save(existing);
        return toDto(updated);
    }

    @Override
    public String deleteTournament(Long id) {
        Tournament existing = tournamentRepository.findById(id)
                .orElseThrow(() -> new TournamentNotFoundException(id));
        tournamentRepository.delete(existing);
        String del = "Tournament with id: " + id + " deleted";
        return del;
    }

    @Override
    public TournamentResponseDTO getTournamentById(Long id) {
        Tournament tournament = tournamentRepository.findById(id)
                .orElseThrow(() -> new TournamentNotFoundException(id));
        return toDto(tournament);
    }

    @Override
    public List<TournamentResponseDTO> getAllTournaments() {
        return tournamentRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    //Mapping
    private Tournament toEntity(TournamentRequestDTO dto) {
        Tournament t = new Tournament();
        t.setName(dto.name());
        t.setStartDate(dto.startDate());
        t.setEndDate(dto.endDate());
        t.setLocation(dto.location());
        return t;
    }

    private TournamentResponseDTO toDto(Tournament tournament) {
        return new TournamentResponseDTO(
                tournament.getId(),
                tournament.getName(),
                tournament.getStartDate(),
                tournament.getEndDate(),
                tournament.getLocation()
        );
    }
}