package org.example.tournamentbracketservice.dto;

import lombok.Data;

import java.util.List;

@Data
public class TeamEditDto {
    private Integer id;
    private String name;
    private List<Integer> playerIds;
}
