package com.vilt.saraswati.dto;

import java.time.LocalDate;

import com.vilt.saraswati.model.TournamentStatus;

public record TournamentResponseDTO(
	    Long id,
	    String name,
	    LocalDate startDate,
	    LocalDate endDate,
	    String location,
	    String organizer,
	    TournamentStatus status
	) {}