package com.vilt.saraswati.dto;

import java.time.LocalDate;




public record TournamentResponseDTO(
	    Long id,
	    String name,
	    LocalDate startDate,
	    LocalDate endDate,
	    String location,
	    String organizer
	) {}