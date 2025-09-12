package com.vilt.saraswati.dto;

import jakarta.validation.constraints.Min;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlayerStatsDto {

    private long id;

    @Min(value = 0, message = "Matches played cannot be negative")
    private int matchesPlayed;

    @Min(value = 0, message = "Runs scored cannot be negative")
    private long runScored;

    @Min(value = 0, message = "Wickets taken cannot be negative")
    private int wicketsTaken;

    private double battingAverage;
    private double bowlingAverage;

    private long playerId;  // instead of exposing full Player
}
