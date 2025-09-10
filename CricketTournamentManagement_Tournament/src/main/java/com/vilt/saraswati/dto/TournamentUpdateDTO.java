package com.vilt.saraswati.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TournamentUpdateDTO(
	@NotBlank(message = "Tournament name is required")
    String name,

    @NotNull(message = "Start date is required")
	@FutureOrPresent
    LocalDate startDate,

    @NotNull(message = "End date is required")
	@FutureOrPresent
    LocalDate endDate,

    @NotBlank(message = "Location is required")
    String location) {
	
}
