package com.angelvb.trainings.cruz_azul_team.service;

import com.angelvb.trainings.cruz_azul_team.model.Player;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PlayerService {
    Flux<Player> getAllPlayers();
    Mono<Player> getPlayerById(String id);
    Mono<Player> createPlayer(Player player);
    Mono<Player> updatePlayer(Player player);
    Mono<Void> deletePlayer(String id);
}