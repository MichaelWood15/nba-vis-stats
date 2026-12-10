# NBA Vis Stats

A full-stack web app for looking up NBA player per-game stats by player name or team.

- **Backend:** Java 21, Spring Boot 3 (Web, Data JPA), PostgreSQL
- **Frontend:** Next.js 14 (App Router), React 18, Axios

<!-- Add a screenshot once the app is running locally:
![Player search](docs/screenshot.png)
-->

## How it works

```
Next.js frontend  ──/api/*──▶  Spring Boot REST API  ──JPA──▶  PostgreSQL
 (localhost:3000)   rewrite      (localhost:8080)              (player_stats)
```

- The frontend calls relative `/api/...` URLs. `next.config.mjs` forwards them to the backend, so no CORS setup is needed.
- Searches run as database queries (Spring Data derived queries such as `findByNameContainingIgnoreCase`), not by loading every row and filtering in memory.
- The search box updates as you type, and ignores out-of-date responses so results never flicker back to an older query.

## API

Base path: `/api/v1/player`

| Method | Path | Description |
|---|---|---|
| `GET` | `/api/v1/player` | All players |
| `GET` | `/api/v1/player?name=curry` | Players whose name contains the text (case-insensitive) |
| `GET` | `/api/v1/player?team=warriors` | Players whose team contains the text |
| `GET` | `/api/v1/player?name=curry&team=warriors` | Both filters together |
| `GET` | `/api/v1/player?points=25` | Players above 25 points per game (also `assists`, `rebounds`, `threePointPercentage`) |
| `POST` | `/api/v1/player` | Add a player (JSON body) |
| `PUT` | `/api/v1/player` | Replace a player's stats by `id`; `404` if not found |
| `DELETE` | `/api/v1/player/{id}` | Delete a player; `204` on success, `404` if not found |

## Running locally

**Prerequisites:** Java 21, Maven, Node.js 18+, PostgreSQL.

1. Create the database:

   ```bash
   createdb nbavisstats
   ```

2. Start the backend. Database settings come from environment variables (see `.env.example`); the password is never stored in the repo.

   ```bash
   cd backend
   export DB_PASSWORD=your-local-password   # DB_URL and DB_USERNAME are optional
   mvn spring-boot:run
   ```

   Hibernate creates the `player_stats` table on first start.

3. Add a player (any values work):

   ```bash
   curl -X POST http://localhost:8080/api/v1/player \
     -H "Content-Type: application/json" \
     -d '{"id": 1, "name": "Sample Player", "team": "Sample Team", "ppg": 21.4, "apg": 5.2, "rb": 6.8, "fgPercentage": 48.1}'
   ```

4. Start the frontend:

   ```bash
   cd frontend
   npm install
   npm run dev
   ```

   Open http://localhost:3000 and search on the Player or Team page.

## Project structure

```
backend/    Spring Boot API (controller → service → JPA repository)
frontend/   Next.js app (shared PlayerSearch component used by the Player and Team pages)
```
