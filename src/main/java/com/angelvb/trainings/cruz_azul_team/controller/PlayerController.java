package com.angelvb.trainings.cruz_azul_team.controller;

import com.angelvb.trainings.cruz_azul_team.model.Player;
import com.angelvb.trainings.cruz_azul_team.model.PlayerInput;
import com.angelvb.trainings.cruz_azul_team.model.PlayerUpdateInput;
import com.angelvb.trainings.cruz_azul_team.service.PlayerService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Controller
@RequiredArgsConstructor
public class PlayerController {
    
    private final PlayerService playerService;
    
    @QueryMapping
    public Flux<Player> allPlayers() {
        return playerService.getAllPlayers();
    }
    
    @QueryMapping
    public Mono<Player> playerById(@Argument String id) {
        return playerService.getPlayerById(id);
    }
    
    @MutationMapping
    public Mono<Player> createPlayer(@Argument PlayerInput player) {
        return playerService.createPlayer(mapToPlayer(player));
    }
    
    @MutationMapping
    public Mono<Player> updatePlayer(@Argument PlayerUpdateInput player) {
        return playerService.updatePlayer(mapToPlayer(player));
    }
    
    @MutationMapping
    public Mono<Boolean> deletePlayer(@Argument String id) {
        return playerService.deletePlayer(id).thenReturn(true);
    }
    
    private Player mapToPlayer(PlayerInput input) {
        return Player.builder()
                .name(input.name())
                .position(input.position())
                .number(input.number())
                .age(input.age())
                .nationality(input.nationality())
                .joinDate(LocalDate.parse(input.joinDate(), DateTimeFormatter.ISO_DATE))
                .build();
    }
    
    private Player mapToPlayer(PlayerUpdateInput input) {
        return Player.builder()
                .id(input.id())
                .name(input.name())
                .position(input.position())
                .number(input.number())
                .age(input.age())
                .nationality(input.nationality())
                .joinDate(LocalDate.parse(input.joinDate(), DateTimeFormatter.ISO_DATE))
                .build();
    }

}