package com.vilt.saraswati.clients;

import java.util.List;

//import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.vilt.saraswati.clientsdto.*;

import jakarta.validation.Valid;

//@FeignClient(name = "tournament-service")
public interface TournamentClient {
	
	@GetMapping("/tournaments")
	List<TournamentResponseDTO> getAllTournaments();
	
	@GetMapping("/tournaments/{id}")
	TournamentResponseDTO getTournamentById(@PathVariable Long id);
	
	@PostMapping
	TournamentResponseDTO createTournament(@Valid @RequestBody TournamentRequestDTO dto);
	
	@PutMapping("/tournaments/{id}")
	TournamentResponseDTO updateTournament( @PathVariable Long id,
            @Valid @RequestBody TournamentUpdateDTO dto);
	
	@DeleteMapping("/tournaments/{id}")
	String deleteTournament(@PathVariable Long id);

}
