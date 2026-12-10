package com.nbavis.nbavisualstats.player;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Integer> {

    List<Player> findByNameContainingIgnoreCase(String name);

    List<Player> findByTeamContainingIgnoreCase(String team);

    List<Player> findByNameContainingIgnoreCaseAndTeamContainingIgnoreCase(String name, String team);

    List<Player> findByPpgGreaterThan(float ppg);

    List<Player> findByApgGreaterThan(float apg);

    List<Player> findByRbGreaterThan(float rb);

    List<Player> findByThreePointerPercentageGreaterThan(float threePointerPercentage);
}
