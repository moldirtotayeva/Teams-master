package org.example.tournamentbracketservice.service;

import lombok.RequiredArgsConstructor;
import org.example.tournamentbracketservice.dto.TeamEditDto;
import org.example.tournamentbracketservice.dto.TeamWithPlayersDto;
import org.example.tournamentbracketservice.entity.Player;
import org.example.tournamentbracketservice.entity.Team;
import org.example.tournamentbracketservice.mapper.TeamWithPlayersDtoMapper;
import org.example.tournamentbracketservice.repository.PlayerRepository;
import org.example.tournamentbracketservice.repository.TeamRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamService {
    private final TeamRepository teamRepository;
    private final TeamWithPlayersDtoMapper teamWithPlayersDtoMapper;
    private final PlayerRepository playerRepository;

    public Page<TeamWithPlayersDto> getTeams(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Team> teams = teamRepository.findAll(pageable);
        return teams.map(teamWithPlayersDtoMapper::toDto);
    }

    public void save(Team team) {
        teamRepository.save(team);
    }

    public Team getTeamById(int id) {
        return teamRepository.findById(id).orElseThrow();
    }

    public Team getTeamByName(String teamName) {
        return teamRepository.findTeamByName(teamName);
    }

    public void updateTeam(TeamEditDto teamEditDto) {
        Team team = teamRepository.findById(teamEditDto.getId()).orElseThrow();
        List<Player> selectedPlayers = playerRepository.findAllById(teamEditDto.getPlayerIds());
        team.setPlayers(selectedPlayers);
        teamRepository.save(team);
    }

    public List<Team> getTeams() {
        return teamRepository.findAll();
    }
}
