package com.angelvb.trainings.cruz_azul_team.service;

import com.angelvb.trainings.cruz_azul_team.model.Player;
import com.angelvb.trainings.cruz_azul_team.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class PlayerServiceImpl implements PlayerService {
    
    private final PlayerRepository playerRepository;
    
    @Override
    public Flux<Player> getAllPlayers() {
        return playerRepository.findAll();
    }
    
    @Override
    public Mono<Player> getPlayerById(String id) {
        return playerRepository.findById(id);
    }
    
    @Override
    public Mono<Player> createPlayer(Player player) {
        return playerRepository.save(player);
    }
    
    @Override
    public Mono<Player> updatePlayer(Player player) {
        return playerRepository.update(player);
    }
    
    @Override
    public Mono<Void> deletePlayer(String id) {
        return playerRepository.deleteById(id);
    }
}