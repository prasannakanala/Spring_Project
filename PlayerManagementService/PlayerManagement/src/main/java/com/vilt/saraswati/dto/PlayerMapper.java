package com.vilt.saraswati.dto;

import com.vilt.saraswati.dto.PlayerDto;
import com.vilt.saraswati.Model.Player;

public class PlayerMapper {

    // Convert Entity to DTO
    public static PlayerDto toDto(Player player) {
        return PlayerDto.builder()
                .id(player.getId())
                .name(player.getName())
                .contactNo(player.getContactNo())
                .email(player.getEmail())
                .dateOfBirth(player.getDateOfBirth())
                .skillLevel(player.getSkillLevel())
                .preferredPosition(player.getPreferredPosition())
                //.teamId(player.getTeamId())
                .build();
    }

    // Convert DTO to Entity
    public static Player toEntity(PlayerDto dto) {
        Player player = new Player();
        player.setId(dto.getId());
        player.setName(dto.getName());
        player.setContactNo(dto.getContactNo());
        player.setEmail(dto.getEmail());
        player.setDateOfBirth(dto.getDateOfBirth());
        player.setSkillLevel(dto.getSkillLevel());
        player.setPreferredPosition(dto.getPreferredPosition());
        //player.setTeamId(dto.getTeamId());
        return player;
    }
}
