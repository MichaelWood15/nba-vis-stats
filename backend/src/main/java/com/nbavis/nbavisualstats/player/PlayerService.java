package com.nbavis.nbavisualstats.player;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Player lookups and CRUD. Filtering is done by the database through
 * Spring Data derived queries instead of loading every row into memory.
 */
@Service
public class PlayerService {

    private final PlayerRepository playerRepository;

    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    public List<Player> getPlayers() {
        return playerRepository.findAll();
    }

    public List<Player> getPlayersByTeam(String team) {
        return playerRepository.findByTeamContainingIgnoreCase(team);
    }

    public List<Player> getPlayersByName(String name) {
        return playerRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Player> getPlayersByNameAndTeam(String name, String team) {
        return playerRepository.findByNameContainingIgnoreCaseAndTeamContainingIgnoreCase(name, team);
    }

    public List<Player> getPlayersByPoints(float points) {
        return playerRepository.findByPpgGreaterThan(points);
    }

    public List<Player> getPlayersByAssists(float assists) {
        return playerRepository.findByApgGreaterThan(assists);
    }

    public List<Player> getPlayersByRebounds(float rebounds) {
        return playerRepository.findByRbGreaterThan(rebounds);
    }

    public List<Player> getPlayersByThreePointPercentage(float threePointPercentage) {
        return playerRepository.findByThreePointerPercentageGreaterThan(threePointPercentage);
    }

    public Player addPlayer(Player player) {
        return playerRepository.save(player);
    }

    /** Replaces an existing player's stats. Returns empty if no player has that id. */
    public Optional<Player> updatePlayer(Player updatedPlayer) {
        if (updatedPlayer.getId() == null || !playerRepository.existsById(updatedPlayer.getId())) {
            return Optional.empty();
        }
        return Optional.of(playerRepository.save(updatedPlayer));
    }

    /** Returns false if no player has that id. */
    @Transactional
    public boolean deletePlayer(Integer playerId) {
        if (!playerRepository.existsById(playerId)) {
            return false;
        }
        playerRepository.deleteById(playerId);
        return true;
    }
}
