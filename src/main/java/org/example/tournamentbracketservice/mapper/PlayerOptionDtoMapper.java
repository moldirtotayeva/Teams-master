package org.example.tournamentbracketservice.mapper;

import org.example.tournamentbracketservice.dto.PlayerOptionDto;
import org.example.tournamentbracketservice.entity.Player;
import org.springframework.stereotype.Component;

@Component
public class PlayerOptionDtoMapper {
    public PlayerOptionDto toDto(Player player) {
        PlayerOptionDto playerOptionDto = new PlayerOptionDto();
        playerOptionDto.setId(player.getId());
        playerOptionDto.setName(player.getName());
        return playerOptionDto;
    }
}
