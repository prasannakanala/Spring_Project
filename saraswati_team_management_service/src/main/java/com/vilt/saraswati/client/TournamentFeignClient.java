package com.vilt.saraswati.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.vilt.saraswati.config.FeignConfig;
import com.vilt.saraswati.dto.TournamentResponseDTO;
import com.vilt.saraswati.dto.TournamentTeamRequestDTO;
import com.vilt.saraswati.dto.TournamentTeamResponseDTO;

import java.util.List;

@FeignClient(
	    name = "CricketTournamentManagement_Tournament",
	    fallback = TournamentFeignClientFallback.class,
	    configuration = FeignConfig.class
	)
	public interface TournamentFeignClient {

	    @GetMapping("/tournament-teams/tournaments")
	    List<TournamentResponseDTO> getAllTournaments();

	    @PostMapping("/tournament-teams")
	    TournamentTeamResponseDTO registerTeamToTournament(@RequestBody TournamentTeamRequestDTO dto);
	}

