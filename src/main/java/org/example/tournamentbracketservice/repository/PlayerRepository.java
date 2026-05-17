package org.example.tournamentbracketservice.repository;

import org.example.tournamentbracketservice.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PlayerRepository extends JpaRepository<Player, Integer> {
    @Query("select p from Player p where p.user.login=:login and p.accepted = true ")
    Optional<Player> findByUserLoginAndAcceptedTrue(@Param("login") String login);

    Optional<Player> findByUserLogin(String login);

    List<Player> findAllByAcceptedFalse();

    List<Player> findByTeamsIsEmpty();

    @Query("select p from Player p join p.teams t where t.id = :teamId")
    List<Player> findByTeamId(@Param("teamId") Integer teamId);
}
