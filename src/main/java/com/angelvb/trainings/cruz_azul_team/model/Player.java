package com.angelvb.trainings.cruz_azul_team.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Player implements Serializable {

    @Serial
    private static final long serialVersionUID = 5903569678236765741L;

    private String id;
    private String name;
    private String position;
    private Integer number;
    private Integer age;
    private String nationality;
    private LocalDate joinDate;
}