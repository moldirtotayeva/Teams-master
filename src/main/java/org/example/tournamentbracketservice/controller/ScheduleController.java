package org.example.tournamentbracketservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.tournamentbracketservice.dto.ScheduleDto;
import org.example.tournamentbracketservice.service.ScheduleService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequiredArgsConstructor
public class ScheduleController {
    private final ScheduleService scheduleService;

    @GetMapping({"/", "/match"})
    public String index(Model model) {
        Page<ScheduleDto> page = scheduleService.getSchedules(0, 6);
        model.addAttribute("number", page.getNumber());
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("scheduleDtos", page.getContent());
        return "index";
    }

    @GetMapping("/match/{id}")
    public String page(@PathVariable int id, Model model) {
        Page<ScheduleDto> page = scheduleService.getSchedules(id, 6);
        model.addAttribute("number", page.getNumber());
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("scheduleDtos", page.getContent());
        return "index";
    }
}
