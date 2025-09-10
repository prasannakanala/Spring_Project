package com.vilt.saraswati.Service;

import com.vilt.saraswati.dto.PlayerDto;
import com.vilt.saraswati.Model.PlayerStats;
import com.vilt.saraswati.Model.PreferredPosition;
import com.vilt.saraswati.Model.Skill_Level;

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
