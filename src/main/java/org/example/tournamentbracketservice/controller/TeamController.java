package org.example.tournamentbracketservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.tournamentbracketservice.dto.TeamWithPlayersDto;
import org.example.tournamentbracketservice.service.TeamService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
public class TeamController {
    private final TeamService teamService;

    @RequestMapping("/teams")
    public String index(Model model) {
        Page<TeamWithPlayersDto> page = teamService.getTeams(0, 4);
        model.addAttribute("number", page.getNumber());
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("teams", page.getContent());
        return "team/index";
    }

    @RequestMapping("/teams/{id}")
    public String index(@PathVariable int id, Model model) {
        Page<TeamWithPlayersDto> page = teamService.getTeams(id, 4);
        model.addAttribute("number", page.getNumber());
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("teams", page.getContent());
        return "team/index";
    }
}
