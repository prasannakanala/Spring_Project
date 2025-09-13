package com.vilt.saraswati.dto;

import lombok.*;

import java.time.Instant;
import java.util.List;

import com.vilt.saraswati.dto.TeamStatsDto.TeamStatsDtoBuilder;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeamDto {
    private Long teamId;

    @NotBlank(message = "Team name is required")
    @Size(max = 100, message = "Team name cannot exceed 100 characters")
    private String name;

    @NotBlank(message = "Team logo is required")
    @Size(max = 255, message = "Logo URL cannot exceed 255 characters")
    private String logo;

    private Long captainId;
    private String captainName;

    private List<PlayerLite> players;

    private int matchesPlayed;
    private int wins;
    private int losses;

    @NotNull(message = "Organizer ID is required")
    private Long organizerId;

    private String organizerName;   // <-- Add this field

    private Instant createdAt;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PlayerLite {
        private Long playerId;
        private String name;
        private String status;
    }
}

