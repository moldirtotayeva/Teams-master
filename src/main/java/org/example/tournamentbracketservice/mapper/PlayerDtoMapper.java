package org.example.tournamentbracketservice.mapper;

import org.example.tournamentbracketservice.dto.PlayerDto;
import org.example.tournamentbracketservice.entity.Player;
import org.springframework.stereotype.Component;

@Component
public class PlayerDtoMapper {
    public PlayerDto toDto(Player player) {
        PlayerDto playerDto = new PlayerDto();
        playerDto.setId(player.getId());
        playerDto.setName(player.getName());
        playerDto.setAge(player.getAge());
        playerDto.setGender(player.getGender());
        playerDto.setHeight(player.getHeight());
        playerDto.setWeight(player.getWeight());
        playerDto.setInfo(player.getInfo());
        return playerDto;
    }
}
