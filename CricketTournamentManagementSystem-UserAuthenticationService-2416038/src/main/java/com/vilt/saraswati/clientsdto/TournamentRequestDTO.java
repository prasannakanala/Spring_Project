package com.vilt.saraswati.clientsdto;

import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TournamentRequestDTO(

	    @NotBlank(message = "Tournament name is required")
	    String name,

	    @NotNull(message = "Start date is required")
	    @FutureOrPresent(message = "Start date must be today or in the future")
	    LocalDate startDate,

	    @NotNull(message = "End date is required")
	    @FutureOrPresent(message = "End date must be today or in the future")
	    LocalDate endDate,

	    @NotBlank(message = "Location is required")
	    String location
	) {}

//CREATE TABLE `tournament` (
//		  `id` bigint NOT NULL AUTO_INCREMENT,
//		  `created_at` datetime(6) DEFAULT NULL,
//		  `end_date` date DEFAULT NULL,
//		  `location` varchar(255) DEFAULT NULL,
//		  `name` varchar(255) NOT NULL,
//		  `start_date` date DEFAULT NULL,
//		  `updated_at` datetime(6) DEFAULT NULL,
//		  PRIMARY KEY (`id`)
//		) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
