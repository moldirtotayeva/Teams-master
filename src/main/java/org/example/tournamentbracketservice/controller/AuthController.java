package org.example.tournamentbracketservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.tournamentbracketservice.entity.Role;
import org.example.tournamentbracketservice.entity.RoleName;
import org.example.tournamentbracketservice.entity.User;
import org.example.tournamentbracketservice.service.RoleService;
import org.example.tournamentbracketservice.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class AuthController {
    private final PasswordEncoder passwordEncoder;
    private final RoleService roleService;
    private final UserService userService;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegisterPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerPage(@ModelAttribute User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role role = roleService.getRoleByName(RoleName.ROLE_USER);
        user.setRoles(List.of(role));
        userService.save(user);
        return "redirect:/login";
    }
}
