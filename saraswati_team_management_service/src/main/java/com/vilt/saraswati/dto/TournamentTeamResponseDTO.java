package com.vilt.saraswati.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TournamentTeamResponseDTO {
    private Long tournamentId;
    private Long teamId;
    private String teamName;
}