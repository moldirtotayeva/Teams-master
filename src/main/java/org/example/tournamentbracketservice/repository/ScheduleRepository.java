package org.example.tournamentbracketservice.repository;

import org.example.tournamentbracketservice.entity.Schedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScheduleRepository extends JpaRepository<Schedule, Integer> {
    @EntityGraph(attributePaths = {"firstTeam", "secondTeam", "winner"})
    Page<Schedule> findAll(Pageable pageable);
}
