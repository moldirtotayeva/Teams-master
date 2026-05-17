package org.example.tournamentbracketservice.dto;

import lombok.Data;

import java.util.List;

@Data
public class TeamWithPlayersDto {
    private Integer id;
    private String name;
    private List<PlayerDto> playerDtos;
}
