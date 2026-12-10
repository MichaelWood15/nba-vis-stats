package com.nbavis.nbavisualstats.player;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "api/v1/player")
public class PlayerController {

    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    /**
     * Search players. Uses the first filter given, in this order:
     * name + team, team, name, points, assists, rebounds, threePointPercentage.
     * Numeric filters return players above the given per-game value.
     */
    @GetMapping
    public List<Player> getPlayers(
            @RequestParam(required = false) String team,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Float points,
            @RequestParam(required = false) Float rebounds,
            @RequestParam(required = false) Float assists,
            @RequestParam(required = false) Float threePointPercentage) {
        if (team != null && name != null) {
            return playerService.getPlayersByNameAndTeam(name, team);
        } else if (team != null) {
            return playerService.getPlayersByTeam(team);
        } else if (name != null) {
            return playerService.getPlayersByName(name);
        } else if (points != null) {
            return playerService.getPlayersByPoints(points);
        } else if (assists != null) {
            return playerService.getPlayersByAssists(assists);
        } else if (rebounds != null) {
            return playerService.getPlayersByRebounds(rebounds);
        } else if (threePointPercentage != null) {
            return playerService.getPlayersByThreePointPercentage(threePointPercentage);
        }
        return playerService.getPlayers();
    }

    @PostMapping
    public ResponseEntity<Player> addPlayer(@RequestBody Player player) {
        return new ResponseEntity<>(playerService.addPlayer(player), HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<Player> updatePlayer(@RequestBody Player player) {
        return playerService.updatePlayer(player)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{playerId}")
    public ResponseEntity<Void> deletePlayer(@PathVariable Integer playerId) {
        return playerService.deletePlayer(playerId)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
