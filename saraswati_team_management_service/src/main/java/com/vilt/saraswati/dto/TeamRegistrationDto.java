package com.vilt.saraswati.dto;

import lombok.*;

import java.time.LocalDate;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class TeamRegistrationDto {
    private Long regId;
    private Long teamId;
    private Long tournamentId;
    private LocalDate regDate;
    private TournamentTeamResponseDTO tournamentTeamResponse;  // Optional: Include response from Tournament Service
}

