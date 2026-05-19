# Movie Watchlist Microservices

A simple Spring Boot microservices project to build movie watchlists.

## Architecture

- **service-registry** (port 8761) — Eureka server
- **api-gateway** (port 8765) — Spring Cloud Gateway, routes traffic to services
- **movie-service** — CRUD on movies, PostgreSQL `moviedb`
- **watchlist-service** (port 8090) — assembles watchlists by calling movie-service via Feign, PostgreSQL `watchlistdb`

## Prerequisites

- JDK 17
- Maven (the `mvnw` wrapper is included)
- PostgreSQL running on `localhost:5432`
- Two databases: `moviedb` and `watchlistdb`

```sql
CREATE DATABASE moviedb;
CREATE DATABASE watchlistdb;
```

Then load sample movies into `moviedb` from [movie-table-data.sql](movie-table-data.sql).

## Environment variables

DB credentials are loaded from a `.env` file at the project root (via [spring-dotenv](https://github.com/paulschwarz/spring-dotenv)). The file is gitignored — never commit it.

1. Copy the template: `cp .env.example .env`
2. Edit `.env` with your real values:

```
DB_USERNAME=postgres
DB_PASSWORD=your_password_here
MOVIE_DB_URL=jdbc:postgresql://localhost:5432/moviedb
WATCHLIST_DB_URL=jdbc:postgresql://localhost:5432/watchlistdb
```

Both `movie-service` and `watchlist-service` read these vars automatically when launched from their module directory (configured via `dotenv.directory=../` in their `application.properties`).

## Run

Start each module (in order):

```bash
cd service-registry && ./mvnw spring-boot:run
cd api-gateway      && ./mvnw spring-boot:run
cd movie-service    && ./mvnw spring-boot:run
cd watchlist-service && ./mvnw spring-boot:run
```

Eureka dashboard: http://localhost:8761

## Endpoints

All calls can go through the gateway: `http://localhost:8765/<service>/...`

### Movie service (`/movie`)

- `GET  /movie/allMovies` — list all movies
- `GET  /movie/genre/{genre}` — list movies by genre (Action, Comedy, Thriller, SciFi)
- `POST /movie/add` — add a new movie
- `GET  /movie/generate?genreName=Action&numMovies=5` — pick N random movie IDs by genre
- `POST /movie/getMovies` — body: list of IDs, returns movie summaries
- `POST /movie/getScore` — body: list of `{id, response}` (response = "watched"/"notWatched"), returns watched count

### Watchlist service (`/watchlist`)

- `POST /watchlist/create` — body: `{ "genreName": "Action", "numMovies": 5, "title": "Saturday night" }`
- `POST /watchlist/get/{id}` — returns the movies in the watchlist
- `POST /watchlist/submit/{id}` — body: list of `{id, response}`, returns watched count
