package com.vilt.saraswati.Service;

import com.vilt.saraswati.dto.PlayerStatsDto;
import com.vilt.saraswati.Exception.PlayerNotFoundException;
import com.vilt.saraswati.Exception.StatsNotFoundException;
import com.vilt.saraswati.dto.PlayerStatsMapper;
import com.vilt.saraswati.Model.Player;
import com.vilt.saraswati.Model.PlayerStats;
import com.vilt.saraswati.Repository.PlayerRepository;
import com.vilt.saraswati.Repository.PlayerStatsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerStatsServiceImpl implements com.vilt.saraswati.Service.PlayerStatsService {

    @Autowired
    private PlayerRepository playerRepository;

    private final PlayerStatsRepository playerStatsRepository;

    public PlayerStatsServiceImpl(PlayerStatsRepository playerStatsRepository) {
        this.playerStatsRepository = playerStatsRepository;
    }

    @Override
    public PlayerStatsDto getStats(long id) {
        PlayerStats stats = playerStatsRepository.findById(id)
                .orElseThrow(() -> new StatsNotFoundException("Stats with id " + id + " not found"));
        return PlayerStatsMapper.toDto(stats);
    }

    @Override
    public int getMatchesPlayed(long id) {
        PlayerStats stats = playerStatsRepository.findById(id)
                .orElseThrow(() -> new StatsNotFoundException("Stats with id " + id + " not found"));
        return stats.getMatchesPlayed();
    }

    @Override
    public PlayerStatsDto updateMatchesPlayed(long id, int matchesPlayed) {
        PlayerStats stats = playerStatsRepository.findById(id)
                .orElseThrow(() -> new StatsNotFoundException("Stats with id " + id + " not found"));
        stats.setMatchesPlayed(matchesPlayed);
        return PlayerStatsMapper.toDto(playerStatsRepository.save(stats));
    }

    @Override
    public PlayerStatsDto updateStats(long id, PlayerStatsDto dto) {
        PlayerStats stats = playerStatsRepository.findById(id)
                .orElseThrow(() -> new StatsNotFoundException("Stats with id " + id + " not found"));

        stats.setMatchesPlayed(dto.getMatchesPlayed());
        stats.setRunScored(dto.getRunScored());
        stats.setWicketsTaken(dto.getWicketsTaken());
        stats.setBattingAverage(dto.getBattingAverage());
        stats.setBowlingAverage(dto.getBowlingAverage());

        return PlayerStatsMapper.toDto(playerStatsRepository.save(stats));
    }

    @Override
    public PlayerStatsDto createStatsForPlayer(Long playerId, PlayerStatsDto dto) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new PlayerNotFoundException("Player with id " + playerId + " not found"));

        PlayerStats stats = PlayerStatsMapper.toEntity(dto);
        stats.setPlayer(player);

        PlayerStats saved = playerStatsRepository.save(stats);
        return PlayerStatsMapper.toDto(saved);
    }

    @Override
    public Player getPlayerFromStats(Long statsId) {
        PlayerStats stats = playerStatsRepository.findById(statsId)
                .orElseThrow(() -> new StatsNotFoundException("Stats with id " + statsId + " not found"));
        return stats.getPlayer();
    }


}
