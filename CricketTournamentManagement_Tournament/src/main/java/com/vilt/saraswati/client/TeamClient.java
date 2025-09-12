package com.vilt.saraswati.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.vilt.saraswati.config.FeignConfig;
import com.vilt.saraswati.dto.TeamResponseDTO;

@FeignClient(name = "team-service", configuration = FeignConfig.class)
public interface TeamClient {
	
	@GetMapping("/api/teams")
    List<TeamResponseDTO> getAllTeams();

    // Fetch single team
    @GetMapping("/api/teams/id/{teamId}")
    TeamResponseDTO getTeamById(@PathVariable("teamId") Long teamId);

}
