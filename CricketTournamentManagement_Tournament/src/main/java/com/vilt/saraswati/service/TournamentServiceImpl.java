package com.vilt.saraswati.service;

import java.nio.file.AccessDeniedException;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.vilt.saraswati.dto.TournamentRequestDTO;
import com.vilt.saraswati.dto.TournamentResponseDTO;
import com.vilt.saraswati.dto.TournamentUpdateDTO;
import com.vilt.saraswati.exception.CancelledTournamentException;
import com.vilt.saraswati.exception.TournamentNotFoundException;
import com.vilt.saraswati.model.Tournament;
import com.vilt.saraswati.model.TournamentStatus;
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
        String name = getLoggedInUsername();
        tournament.setOrganizerUserName(name);
        Tournament saved = tournamentRepository.save(tournament);
        return toDto(saved);
    }

    @Override
    public TournamentResponseDTO updateTournament(Long id, TournamentUpdateDTO request) throws AccessDeniedException {
    	String name = getLoggedInUsername();
        Tournament existing = tournamentRepository.findById(id)
                .orElseThrow(() -> new TournamentNotFoundException(id));
        
        if (!existing.getOrganizerUserName().equals(name)) {
            throw new AccessDeniedException("You are not authorized to update this tournament");
        }

        existing.setName(request.name());
        existing.setStartDate(request.startDate());
        existing.setEndDate(request.endDate());
        existing.setLocation(request.location());

        Tournament updated = tournamentRepository.save(existing);
        return toDto(updated);
    }

    @Override
    public TournamentResponseDTO updateTournamentStatus(Long id, TournamentStatus status) throws CancelledTournamentException {
        Tournament tournament = tournamentRepository.findById(id)
                .orElseThrow(() -> new TournamentNotFoundException(id));  
        
        if(tournament.getStatus() == TournamentStatus.CANCELLED) {
        	throw new CancelledTournamentException();
        }

        tournament.setStatus(status);
        Tournament updated = tournamentRepository.save(tournament);
        return toDto(updated);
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
    
    private String getLoggedInUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication.getName();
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
                tournament.getLocation(),
                tournament.getOrganizerUserName(),
                tournament.getStatus()
        );
    }
}