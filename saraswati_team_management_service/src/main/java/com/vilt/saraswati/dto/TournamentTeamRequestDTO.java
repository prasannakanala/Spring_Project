package com.vilt.saraswati.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

//TournamentTeamRequestDTO
public record TournamentTeamRequestDTO (

	    @NotNull(message = "Tournament ID is required")
	    Long tournamentId,

	    @NotNull(message = "Team ID is required")
	    Long teamId
	) {}