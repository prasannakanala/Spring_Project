package com.vilt.saraswati.dto;

import jakarta.validation.constraints.Min;
import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class TeamStatsDto {
    private Long teamId;
    @Min(value = 0, message = "matchesPlayed must be greater than or equal to 0")
    private int matchesPlayed;

    @Min(value = 0, message = "wins must be greater than or equal to 0")
    private int wins;

    @Min(value = 0, message = "losses must be greater than or equal to 0")
    private int losses;
}
