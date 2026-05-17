package org.example.tournamentbracketservice.service;

import lombok.RequiredArgsConstructor;
import org.example.tournamentbracketservice.dto.ScheduleDto;
import org.example.tournamentbracketservice.entity.Schedule;
import org.example.tournamentbracketservice.mapper.ScheduleDtoMapper;
import org.example.tournamentbracketservice.repository.ScheduleRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ScheduleService {
    private final ScheduleRepository scheduleRepository;
    private final ScheduleDtoMapper scheduleDtoMapper;

    public Page<ScheduleDto> getSchedules(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Schedule> schedules = scheduleRepository.findAll(pageable);
        return schedules.map(scheduleDtoMapper::toDto);
    }

    public void saveSchedule(Schedule schedule) {
        scheduleRepository.save(schedule);
    }

    public Schedule getScheduleById(Integer id) {
        return scheduleRepository.findById(id).orElse(null);
    }
}
