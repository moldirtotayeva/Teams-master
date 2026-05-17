package org.example.tournamentbracketservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "teams")
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private Integer score = 0;

    @OneToMany(mappedBy = "firstTeam")
    private List<Schedule> schedules = new ArrayList<>();

    @OneToMany(mappedBy = "secondTeam")
    private List<Schedule> schedulesSecond = new ArrayList<>();

    @OneToMany(mappedBy = "winner")
    private List<Schedule> schedulesWinner = new ArrayList<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "team_players",
            joinColumns = @JoinColumn(name = "team_id"),
            inverseJoinColumns = @JoinColumn(name = "player_id"))
    private List<Player> players = new ArrayList<>();
}
