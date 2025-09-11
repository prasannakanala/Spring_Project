package com.vilt.saraswati.Service;

import com.vilt.saraswati.dto.PlayerDto;
import com.vilt.saraswati.Exception.PlayerNotFoundException;
import com.vilt.saraswati.dto.PlayerMapper;
import com.vilt.saraswati.Model.Player;
import com.vilt.saraswati.Model.PlayerStats;
import com.vilt.saraswati.Model.PreferredPosition;
import com.vilt.saraswati.Model.Skill_Level;
import com.vilt.saraswati.Repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlayerServiceImpl implements PlayerService {

    @Autowired
    private PlayerRepository playerRepository;

    @Override
    public PlayerDto getPlayer(long id) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new PlayerNotFoundException("Player with id " + id + " not found"));
        return PlayerMapper.toDto(player);
    }

    @Override
    public PlayerDto savePlayer(PlayerDto dto) {
        Player player = PlayerMapper.toEntity(dto);
        Player saved = playerRepository.save(player);
        return PlayerMapper.toDto(saved);
    }

    @Override
    public PlayerDto updatePlayerContactNo(long id, String newContact) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new PlayerNotFoundException("Player with id " + id + " not found"));
        player.setContactNo(newContact);
        return PlayerMapper.toDto(playerRepository.save(player));
    }

    @Override
    public PlayerDto updatePlayerName(long id, String newName) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new PlayerNotFoundException("Player with id " + id + " not found"));
        player.setName(newName);
        return PlayerMapper.toDto(playerRepository.save(player));
    }

    @Override
    public PlayerDto updatePlayerEmail(long id, String newEmail) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new PlayerNotFoundException("Player with id " + id + " not found"));
        player.setEmail(newEmail);
        return PlayerMapper.toDto(playerRepository.save(player));
    }

    @Override
    public PlayerDto updatePlayerDob(Long playerId, LocalDate newDob) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new PlayerNotFoundException("Player with id " + playerId + " not found"));
        player.setDateOfBirth(newDob);
        return PlayerMapper.toDto(playerRepository.save(player));
    }

    @Override
    public PlayerDto updatePlayerSkillLevel(long id, String newSkillLevel) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new PlayerNotFoundException("Player with id " + id + " not found"));
        player.setSkillLevel(newSkillLevel);
        return PlayerMapper.toDto(playerRepository.save(player));
    }

    @Override
    public PlayerDto updatePlayerPreferredPosition(long id, String newPosition) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new PlayerNotFoundException("Player with id " + id + " not found"));
        player.setPreferredPosition(newPosition);
        return PlayerMapper.toDto(playerRepository.save(player));
    }

    @Override
    public PlayerDto updatePlayerTeam(long id, int newTeamId) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new PlayerNotFoundException("Player with id " + id + " not found"));
        player.setTeamId(newTeamId);
        return PlayerMapper.toDto(playerRepository.save(player));
    }

    @Override
    public PlayerStats getStatsFromPlayer(Long playerId) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new PlayerNotFoundException("Player with id " + playerId + " not found"));
        return player.getStats();
    }

    @Override
    public List<PlayerDto> getPlayersByTeam(int teamId) {
        List<Player> players = playerRepository.findByTeamId(teamId);
        if (players.isEmpty()) {
            throw new RuntimeException("No players found for teamId: " + teamId);
        }
        return players.stream()
                .map(PlayerMapper::toDto)
                .collect(Collectors.toList());
    }
//    public PlayerDto getPlayerbyName(String name) {
//        Player player =(Player) playerRepository.findByName(name)
//                .orElseThrow(() -> new PlayerNotFoundException("Player with name " + name + " not found"));
//        return PlayerMapper.toDto(player);
//    }

    public void deletePlayer(long id) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Player not found with id: " + id));
        playerRepository.delete(player);
    }
}
