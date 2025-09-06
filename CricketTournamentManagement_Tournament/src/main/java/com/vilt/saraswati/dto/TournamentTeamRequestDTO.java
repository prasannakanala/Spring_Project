package com.vilt.saraswati.dto;

import jakarta.validation.constraints.NotNull;

public record TournamentTeamRequestDTO (

    @NotNull(message = "Tournament ID is required")
    Long tournamentId,

    @NotNull(message = "Team ID is required")
    Long teamId
) {}