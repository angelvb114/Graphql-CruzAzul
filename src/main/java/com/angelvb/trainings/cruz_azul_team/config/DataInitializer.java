package com.angelvb.trainings.cruz_azul_team.config;

import com.angelvb.trainings.cruz_azul_team.model.Player;
import com.angelvb.trainings.cruz_azul_team.repository.PlayerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final PlayerRepository playerRepository;

    @Override
    public void run(String... args) {
        // Add some sample Cruz Azul players
        log.info("Initializing sample data...");
        
        Player player1 = Player.builder()
                .name("Carlos Rodríguez")
                .position("Midfielder")
                .number(7)
                .age(27)
                .nationality("Mexican")
                .joinDate(LocalDate.of(2022, 1, 1))
                .build();
        
        Player player2 = Player.builder()
                .name("Uriel Antuna")
                .position("Forward")
                .number(11)
                .age(27)
                .nationality("Mexican")
                .joinDate(LocalDate.of(2022, 1, 1))
                .build();
        
        Player player3 = Player.builder()
                .name("Jesús Corona")
                .position("Goalkeeper")
                .number(1)
                .age(44)
                .nationality("Mexican")
                .joinDate(LocalDate.of(2009, 12, 8))
                .build();
        
        playerRepository.save(player1).subscribe(p -> log.info("Player saved: {}", p.getName()));
        playerRepository.save(player2).subscribe(p -> log.info("Player saved: {}", p.getName()));
        playerRepository.save(player3).subscribe(p -> log.info("Player saved: {}", p.getName()));
    }
}