package com.vilt.saraswati.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;

import com.vilt.saraswati.dto.TournamentResponseDTO;
import java.util.List;

@FeignClient(name = "tournament-service" )
public interface TournamentFeignClient {

    @GetMapping("/tournaments")
    ResponseEntity<List<TournamentResponseDTO>> getAllTournaments();
    
    @GetMapping("/tournaments/{id}")
    ResponseEntity<TournamentResponseDTO> getTournamentById(@PathVariable("id")  Long id);
    
    @GetMapping("/tournament-teams/teams/{teamId}/tournaments")
    public ResponseEntity<List<TournamentResponseDTO>> getTournamentsByTeam(@PathVariable("teamId") Long teamId);
}
