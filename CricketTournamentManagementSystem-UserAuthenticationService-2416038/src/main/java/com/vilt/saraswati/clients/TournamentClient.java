package com.vilt.saraswati.clients;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import com.vilt.saraswati.clientsdto.TournamentRequestDTO;
import com.vilt.saraswati.clientsdto.TournamentResponseDTO;
import com.vilt.saraswati.clientsdto.TournamentUpdateDTO;

import jakarta.validation.Valid;

@FeignClient(name = "tournament-service", url = "http://localhost:8180")
public interface TournamentClient {

    @GetMapping("/tournaments")
    List<TournamentResponseDTO> getAllTournaments(@RequestHeader("Authorization") String token);

    @GetMapping("/tournaments/{id}")
    TournamentResponseDTO getTournamentById(@PathVariable Long id,
                                             @RequestHeader("Authorization") String token);

    @PostMapping("/tournaments")
    TournamentResponseDTO createTournament(@Valid @RequestBody TournamentRequestDTO dto,
                                           @RequestHeader("Authorization") String token);

    @PutMapping("/tournaments/{id}")
    TournamentResponseDTO updateTournament(@PathVariable Long id,
                                           @Valid @RequestBody TournamentUpdateDTO dto,
                                           @RequestHeader("Authorization") String token);

    @DeleteMapping("/tournaments/{id}")
    String deleteTournament(@PathVariable Long id,
                            @RequestHeader("Authorization") String token);
}
