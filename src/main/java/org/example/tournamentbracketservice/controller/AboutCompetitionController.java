package org.example.tournamentbracketservice.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AboutCompetitionController {
    @RequestMapping("/about")
    public String index() {
        return "match/index";
    }
}
