package com.vilt.saraswati.Service;

import com.vilt.saraswati.dto.PlayerStatsDto;
import com.vilt.saraswati.Model.Player;

public interface PlayerStatsService {
    PlayerStatsDto getStats(long id);

    int getMatchesPlayed(long id);

    PlayerStatsDto updateMatchesPlayed(long id, int matchesPlayed);

    PlayerStatsDto updateStats(long id, PlayerStatsDto dto);

    PlayerStatsDto createStatsForPlayer(Long playerId, PlayerStatsDto dto);

    Player getPlayerFromStats(Long statsId);
}
