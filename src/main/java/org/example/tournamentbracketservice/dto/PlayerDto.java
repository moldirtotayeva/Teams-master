package org.example.tournamentbracketservice.dto;

import lombok.Data;
import org.example.tournamentbracketservice.entity.Gender;

@Data
public class PlayerDto {
    private Integer id;
    private String name;
    private Integer age;
    private Gender gender;
    private Double height;
    private Double weight;
    private String info;
}


