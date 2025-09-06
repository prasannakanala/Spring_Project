package com.saraswati_team_management_service.dto;

import lombok.*;

import java.time.LocalDate;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class TeamRegistrationDto {
    private Long regId;
    private Long teamId;
    private Long tournamentId;
    private LocalDate regDate;
}
