package org.example.tournamentbracketservice.service;

import lombok.RequiredArgsConstructor;
import org.example.tournamentbracketservice.dto.PlayerDto;
import org.example.tournamentbracketservice.dto.PlayerOptionDto;
import org.example.tournamentbracketservice.entity.Player;
import org.example.tournamentbracketservice.entity.User;
import org.example.tournamentbracketservice.mapper.PlayerDtoMapper;
import org.example.tournamentbracketservice.mapper.PlayerOptionDtoMapper;
import org.example.tournamentbracketservice.repository.PlayerRepository;
import org.example.tournamentbracketservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PlayerService {
    private final PlayerRepository playerRepository;
    private final PlayerDtoMapper mapper;
    private final UserRepository userRepository;
    private final PlayerOptionDtoMapper playerOptionDtoMapper;

    public Optional<PlayerDto> getAcceptedPlayerByLogin(String login) {
        return playerRepository.findByUserLoginAndAcceptedTrue(login)
                .map(mapper::toDto);
    }

    public Optional<PlayerDto> getPlayerByLogin(String login) {
        return playerRepository.findByUserLogin(login).map(mapper::toDto);
    }

    public void savePlayer(PlayerDto playerDto, String login) {
        Player player = playerRepository.findByUserLogin(login).orElse(new Player());
        player.setName(playerDto.getName());
        player.setAge(playerDto.getAge());
        player.setGender(playerDto.getGender());
        player.setHeight(playerDto.getHeight());
        player.setWeight(playerDto.getWeight());
        player.setInfo(playerDto.getInfo());

        User user = userRepository.findUserByLogin(login).orElseThrow(() -> new RuntimeException("User not found"));

        player.setUser(user);
        player.setAccepted(false);
        playerRepository.save(player);
    }

    public List<PlayerDto> getPendingApplications() {
        List<Player> players = playerRepository.findAllByAcceptedFalse();
        return players.stream().map(mapper::toDto).toList();
    }

    public void acceptApplication(int id) {
        Player player = playerRepository.findById(id).orElseThrow(() -> new RuntimeException("Player not found"));
        player.setAccepted(true);
        playerRepository.save(player);
    }

    public List<PlayerOptionDto> getPlayersForTeamEdit(Integer teamId) {
        List<Player> teamPlayers = playerRepository.findByTeamId(teamId);
        List<Player> freePlayers = playerRepository.findByTeamsIsEmpty();
        List<Player> allPlayers = new ArrayList<>();
        allPlayers.addAll(teamPlayers);
        allPlayers.addAll(freePlayers);
        return allPlayers.stream().map(playerOptionDtoMapper::toDto).toList();
    }
}
