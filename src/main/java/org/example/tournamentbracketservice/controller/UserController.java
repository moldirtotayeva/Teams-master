package org.example.tournamentbracketservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.tournamentbracketservice.dto.PlayerDto;
import org.example.tournamentbracketservice.service.PlayerService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user")
@PreAuthorize("hasRole('USER')")
@RequiredArgsConstructor
public class UserController {
    private final PlayerService playerService;

    @GetMapping
    public String index() {
        return "user/user-menu";
    }

    @GetMapping("/profile")
    public String profile(Authentication authentication, Model model) {
        String login = authentication.getName();
        PlayerDto player = playerService.getAcceptedPlayerByLogin(login).orElse(null);
        if (player == null) {
            return "redirect:/user/edit";
        }
        model.addAttribute("player", player);
        return "user/profile";
    }

    @GetMapping("/edit")
    public String editProfile(Authentication authentication, Model model) {
        String login = authentication.getName();
        PlayerDto player = playerService.getPlayerByLogin(login).orElse(new PlayerDto());
        model.addAttribute("player", player);
        return "user/edit";
    }

    @PostMapping("/save")
    public String saveProfile(Authentication authentication, @ModelAttribute("player") PlayerDto playerDto) {
        String login = authentication.getName();
        playerService.savePlayer(playerDto, login);
        return "user/edit";
    }
}
