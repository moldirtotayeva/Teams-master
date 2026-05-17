package org.example.tournamentbracketservice.mapper;

import org.example.tournamentbracketservice.dto.TeamWithPlayersDto;
import org.example.tournamentbracketservice.entity.Team;
import org.springframework.stereotype.Component;

@Component
public class TeamWithPlayersDtoMapper {
    public TeamWithPlayersDto toDto(Team team) {
        TeamWithPlayersDto teamWithPlayersDto = new TeamWithPlayersDto();
        teamWithPlayersDto.setId(team.getId());
        teamWithPlayersDto.setName(team.getName());
        teamWithPlayersDto.setPlayerDtos(team.getPlayers()
                .stream()
                .map(player -> new PlayerDtoMapper().toDto(player)).toList());
        return teamWithPlayersDto;
    }
}
