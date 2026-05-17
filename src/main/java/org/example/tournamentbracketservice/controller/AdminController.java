package org.example.tournamentbracketservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.tournamentbracketservice.dto.*;
import org.example.tournamentbracketservice.entity.Schedule;
import org.example.tournamentbracketservice.entity.Team;
import org.example.tournamentbracketservice.service.PlayerService;
import org.example.tournamentbracketservice.service.ScheduleService;
import org.example.tournamentbracketservice.service.TeamService;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    private final PlayerService playerService;
    private final TeamService teamService;
    private final ScheduleService scheduleService;

    @GetMapping
    public String dashboard() {
        return "admin/dashboard";
    }

    @GetMapping("/panel")
    public String adminPanel() {
        return "admin/admin-panel";
    }

    @GetMapping("/players")
    public String index(Model model) {
        List<PlayerDto> players = playerService.getPendingApplications();
        model.addAttribute("players", players);
        return "admin/players";
    }

    @PostMapping("/approved/{id}")
    public String accepted(@PathVariable int id) {
        playerService.acceptApplication(id);
        return "admin/players";
    }

    @GetMapping("/teams")
    public String teams(Model model) {
        Page<TeamWithPlayersDto> page = teamService.getTeams(0, 4);
        model.addAttribute("number", page.getNumber());
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("teams", page.getContent());
        return "admin/teams";
    }

    @GetMapping("/teams/{id:\\d+}")
    public String teamPage(@PathVariable int id, Model model) {
        Page<TeamWithPlayersDto> page = teamService.getTeams(id, 4);
        model.addAttribute("number", page.getNumber());
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("teams", page.getContent());
        return "admin/teams";
    }

    @GetMapping("teams/new")
    public String addTeam(Model model) {
        model.addAttribute("team", new Team());
        return "admin/create-team";
    }

    @PostMapping("/teams/save")
    public String saveTeam(@ModelAttribute("team") Team team) {
        teamService.save(team);
        return "redirect:/admin/teams";
    }

    @GetMapping("/teams/{id}/edit")
    public String editTeam(@PathVariable Integer id, Model model) {
        Team team = teamService.getTeamById(id);
        List<PlayerOptionDto> playersDto = playerService.getPlayersForTeamEdit(id);
        TeamEditDto teamEditDto = new TeamEditDto();
        teamEditDto.setId(team.getId());
        teamEditDto.setName(team.getName());
        teamEditDto.setPlayerIds(team.getPlayers().stream().map(player -> player.getId()).toList());
        model.addAttribute("team", teamEditDto);
        model.addAttribute("players", playersDto);
        return "admin/edit-team";
    }

    @PostMapping("/teams/update")
    public String updateTeam(@ModelAttribute TeamEditDto dto) {
        teamService.updateTeam(dto);
        return "redirect:/admin/teams";
    }

    @GetMapping("/schedule")
    public String createSchedule(Model model) {
        List<Team> teams = teamService.getTeams();
        model.addAttribute("teams", teams);
        model.addAttribute("schedule", new Schedule());

        Page<ScheduleDto> page = scheduleService.getSchedules(0, 6);
        model.addAttribute("number", page.getNumber());
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("scheduleDtos", page.getContent());
        return "admin/schedule";
    }

    @GetMapping("/schedule/{page}")
    public String page(@PathVariable int page, Model model) {
        List<Team> teams = teamService.getTeams();
        model.addAttribute("teams", teams);
        model.addAttribute("schedule", new Schedule());

        Page<ScheduleDto> list = scheduleService.getSchedules(page, 6);
        model.addAttribute("number", list.getNumber());
        model.addAttribute("totalPages", list.getTotalPages());
        model.addAttribute("scheduleDtos", list.getContent());
        return "admin/schedule";
    }

    @GetMapping("/schedule/edit/{id}")
    public String editSchedule(@PathVariable Integer id, Model model) {
        Schedule schedule = scheduleService.getScheduleById(id);
        List<Team> teams = teamService.getTeams();
        Page<ScheduleDto> list = scheduleService.getSchedules(0, 6);
        model.addAttribute("teams", teams);
        model.addAttribute("schedule", schedule);

        model.addAttribute("number", list.getNumber());
        model.addAttribute("totalPages", list.getTotalPages());
        model.addAttribute("scheduleDtos", list.getContent());
        return "admin/schedule";
    }

    @PostMapping("schedule/save")
    public String saveSchedule(@ModelAttribute Schedule schedule,
                               @RequestParam(name = "firstTeam", required = false) Integer firstTeamId,
                               @RequestParam(name = "secondTeam", required = false) Integer secondTeamId) {
        Team firstTeam = null;
        Team secondTeam = null;
        if (firstTeamId != null) {
            firstTeam = teamService.getTeamById(firstTeamId);
        }
        if (secondTeamId != null) {
            secondTeam = teamService.getTeamById(secondTeamId);
        }
        if (firstTeam != null && secondTeam != null) {
            if (firstTeam.getId().equals(secondTeam.getId())) {
                throw new RuntimeException("Нельзя выбрать одну и ту же команду");
            }
            if (firstTeam.getId() > secondTeam.getId()) {
                Team temp = firstTeam;
                firstTeam = secondTeam;
                secondTeam = temp;
            }
        }
        schedule.setFirstTeam(firstTeam);
        schedule.setSecondTeam(secondTeam);
        scheduleService.saveSchedule(schedule);
        return "redirect:/admin/schedule";
    }

    @PostMapping("/schedule/winner")
    public String setWinner(@RequestParam Integer scheduleId, @RequestParam String winnerTeam) {
        Schedule schedule = scheduleService.getScheduleById(scheduleId);
        Team winner = teamService.getTeamByName(winnerTeam);
        schedule.setWinner(winner);
        schedule.setFinished(true);
        winner.setScore(winner.getScore() + 3);
        teamService.save(winner);
        scheduleService.saveSchedule(schedule);
        return "redirect:/admin/schedule";
    }
}
