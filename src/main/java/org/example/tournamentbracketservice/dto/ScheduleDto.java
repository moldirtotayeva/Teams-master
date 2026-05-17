package org.example.tournamentbracketservice.dto;

import lombok.Data;
import org.example.tournamentbracketservice.entity.Team;

import java.time.LocalDateTime;

@Data
public class ScheduleDto {
    private Integer id;
    private String firstTeam;
    private String secondTeam;
    private String winnerTeam;
    private LocalDateTime date;
    private boolean finished;
}
