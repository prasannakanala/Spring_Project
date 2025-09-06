package com.saraswati_team_management_service.dto;

import lombok.*;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class TeamStatsDto {
    private Long teamId;
    private int matchesPlayed;
    private int wins;
    private int losses;
}
