package com.angelvb.trainings.cruz_azul_team.repository;

import com.angelvb.trainings.cruz_azul_team.model.Player;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PlayerRepository {
    Flux<Player> findAll();
    Mono<Player> findById(String id);
    Mono<Player> save(Player player);
    Mono<Player> update(Player player);
    Mono<Void> deleteById(String id);
}