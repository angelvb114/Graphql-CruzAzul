package com.angelvb.trainings.cruz_azul_team.repository;

import com.angelvb.trainings.cruz_azul_team.model.Player;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class PlayerRepositoryImpl implements PlayerRepository {
    
    private final Map<String, Player> players = new ConcurrentHashMap<>();
    
    @Override
    public Flux<Player> findAll() {
        return Flux.fromIterable(players.values());
    }
    
    @Override
    public Mono<Player> findById(String id) {
        return Mono.justOrEmpty(players.get(id));
    }
    
    @Override
    public Mono<Player> save(Player player) {
        String id = UUID.randomUUID().toString();
        player.setId(id);
        players.put(id, player);
        return Mono.just(player);
    }
    
    @Override
    public Mono<Player> update(Player player) {
        if (player.getId() == null || !players.containsKey(player.getId())) {
            return Mono.empty();
        }
        players.put(player.getId(), player);
        return Mono.just(player);
    }
    
    @Override
    public Mono<Void> deleteById(String id) {
        players.remove(id);
        return Mono.empty();
    }
}