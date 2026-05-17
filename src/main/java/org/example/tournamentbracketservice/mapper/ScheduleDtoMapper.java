package org.example.tournamentbracketservice.mapper;

import org.example.tournamentbracketservice.dto.ScheduleDto;
import org.example.tournamentbracketservice.entity.Schedule;
import org.springframework.stereotype.Component;

@Component
public class ScheduleDtoMapper {
    public ScheduleDto toDto(Schedule schedule) {
        ScheduleDto scheduleDto = new ScheduleDto();
        scheduleDto.setId(schedule.getId());
        scheduleDto.setFirstTeam(schedule.getFirstTeam() != null
                ? schedule.getFirstTeam().getName()
                : "TBA");
        scheduleDto.setSecondTeam(schedule.getSecondTeam() != null
                ? schedule.getSecondTeam().getName()
                : "TBA");
        scheduleDto.setWinnerTeam(schedule.getWinner() != null
                ? schedule.getWinner().getName()
                : "TBA");
        scheduleDto.setDate(schedule.getDate());
        scheduleDto.setFinished(schedule.isFinished());
        return scheduleDto;
    }
}
