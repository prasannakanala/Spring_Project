package com.vilt.saraswati.dto;

import com.vilt.saraswati.dto.PlayerStatsDto;
import com.vilt.saraswati.model.PlayerStats;

public class PlayerStatsMapper {

    public static PlayerStatsDto toDto(PlayerStats stats) {
        return PlayerStatsDto.builder()
                .id(stats.getId())
                .matchesPlayed(stats.getMatchesPlayed())
                .runScored(stats.getRunScored())
                .wicketsTaken(stats.getWicketsTaken())
                .battingAverage(stats.getBattingAverage())
                .bowlingAverage(stats.getBowlingAverage())
                .playerId(stats.getPlayer() != null ? stats.getPlayer().getId() : 0)
                .build();
    }

    public static PlayerStats toEntity(PlayerStatsDto dto) {
        PlayerStats stats = new PlayerStats();
        stats.setId(dto.getId());
        stats.setMatchesPlayed(dto.getMatchesPlayed());
        stats.setRunScored(dto.getRunScored());
        stats.setWicketsTaken(dto.getWicketsTaken());
        stats.setBattingAverage(dto.getBattingAverage());
        stats.setBowlingAverage(dto.getBowlingAverage());
        return stats;
    }
}
