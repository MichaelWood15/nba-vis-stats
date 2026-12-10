import Link from "next/link";
import Navigation from "./navigation";
import styles from "./Styles/Player.module.css";

export default function Home() {
  return (
    <main>
      <Navigation />
      <section className={styles.home}>
        <h1>NBA player stats</h1>
        <p>
          Look up per-game stats by <Link href="/player">player name</Link> or
          by <Link href="/team">team</Link>.
        </p>
      </section>
    </main>
  );
}
