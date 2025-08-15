package com.angelvb.trainings.cruz_azul_team.model;

import java.io.Serial;
import java.io.Serializable;

public record PlayerUpdateInput(
    String id,
    String name,
    String position,
    Integer number,
    Integer age,
    String nationality,
    String joinDate
) implements Serializable {

    @Serial
    private static final long serialVersionUID = -8394836383673025415L;
}
