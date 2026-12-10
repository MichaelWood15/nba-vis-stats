"use client";

import { useEffect, useState } from "react";
import axios from "axios";
import Navigation from "../navigation";
import PlayerCard from "./playerCard";
import styles from "../Styles/Player.module.css";

/**
 * Search box plus result cards. `param` is the API filter to search by
 * ("name" or "team"); results update as the user types.
 */
export default function PlayerSearch({ param, placeholder }) {
  const [query, setQuery] = useState("");
  const [players, setPlayers] = useState([]);
  const [error, setError] = useState(null);

  useEffect(() => {
    if (!query.trim()) {
      setPlayers([]);
      return;
    }

    // Ignore responses that arrive after the user has typed something newer.
    let cancelled = false;
    axios
      .get("/api/v1/player", { params: { [param]: query.trim() } })
      .then((response) => {
        if (!cancelled) {
          setPlayers(response.data);
          setError(null);
        }
      })
      .catch(() => {
        if (!cancelled) {
          setPlayers([]);
          setError("Couldn't reach the stats server. Is the backend running?");
        }
      });

    return () => {
      cancelled = true;
    };
  }, [query, param]);

  return (
    <main>
      <Navigation />
      <section className={styles.container}>
        <input
          className={styles.search}
          type="text"
          placeholder={placeholder}
          value={query}
          onChange={(event) => setQuery(event.target.value)}
        />
      </section>
      {error && <p className={styles.message}>{error}</p>}
      <div className={styles.playerCardsContainer}>
        {players.length > 0
          ? players.map((player) => (
              <PlayerCard key={player.id} player={player} />
            ))
          : query.trim() &&
            !error && <p className={styles.message}>No players found.</p>}
      </div>
    </main>
  );
}
