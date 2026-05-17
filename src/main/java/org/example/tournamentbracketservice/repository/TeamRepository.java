package org.example.tournamentbracketservice.repository;

import org.example.tournamentbracketservice.entity.Team;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeamRepository extends JpaRepository<Team, Integer> {
    @EntityGraph(attributePaths = {"players"})
    Page<Team> findAll(Pageable pageable);

    List<Team> findAll();

    Team findTeamByName(String name);
}
