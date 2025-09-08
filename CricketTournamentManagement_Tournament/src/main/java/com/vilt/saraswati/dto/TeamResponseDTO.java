package com.vilt.saraswati.dto;

import lombok.*;
import java.time.Instant;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeamResponseDTO {
    private Long teamId;
    private String name;
    private String logo;
    private Long captainId;
    private String captainName;
    private List<PlayerLite> players;
    private int matchesPlayed;
    private int wins;
    private int losses;
    private Long organizerId;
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
