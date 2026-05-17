package org.example.tournamentbracketservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "players")
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String name;
    private Integer age;
    @Column(name = "gender")
    @Enumerated(EnumType.STRING)
    private Gender gender;
    private Double height;
    private Double weight;
    private String info;
    private Boolean accepted;

    @ManyToMany(mappedBy = "players")
    private List<Team> teams = new ArrayList<>();
}
