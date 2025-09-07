package com.vilt.saraswati.dto;

import lombok.*;


import java.time.LocalDate;

import jakarta.validation.constraints.PastOrPresent;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class TeamRegistrationRequest {
    @PastOrPresent(message = "Registration date cannot be in the future")
    private LocalDate regDate;
}
