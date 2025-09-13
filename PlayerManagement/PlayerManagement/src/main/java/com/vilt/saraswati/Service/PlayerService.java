package com.vilt.saraswati.service;

import com.vilt.saraswati.dto.PlayerDto;
import com.vilt.saraswati.model.PlayerStats;

import java.time.LocalDate;
import java.util.List;

public interface PlayerService {
    PlayerDto getPlayer(long id);

    PlayerDto savePlayer(PlayerDto dto);

    PlayerDto updatePlayerContactNo(long id, String newContact);

    PlayerDto updatePlayerName(long id, String newName);

    PlayerDto updatePlayerEmail(long id, String newEmail);

    PlayerDto updatePlayerDob(Long playerId, LocalDate newDob);

    PlayerDto updatePlayerSkillLevel(long id, String newSkillLevel);

    PlayerDto updatePlayerPreferredPosition(long id, String newPosition);

    PlayerDto updatePlayerTeam(long id, int newTeamId);

    PlayerStats getStatsFromPlayer(Long playerId);

    List<PlayerDto> getPlayersByTeam(int teamId);
}
