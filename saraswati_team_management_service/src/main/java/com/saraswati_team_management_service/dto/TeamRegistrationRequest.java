package com.saraswati_team_management_service.dto;

import lombok.*;


import java.time.LocalDate;

import jakarta.validation.constraints.PastOrPresent;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class TeamRegistrationRequest {
    @PastOrPresent(message = "Registration date cannot be in the future")
    private LocalDate regDate;
}
