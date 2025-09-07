package com.vilt.saraswati.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

//TournamentTeamRequestDTO
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TournamentTeamRequestDTO {
 private Long tournamentId;
 private Long teamId;
}
