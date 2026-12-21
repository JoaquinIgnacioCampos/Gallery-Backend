# Atelier Attack — Backend

[![CI](https://github.com/JoaquinIgnacioCampos/Gallery-Backend/actions/workflows/ci.yml/badge.svg)](https://github.com/JoaquinIgnacioCampos/Gallery-Backend/actions/workflows/ci.yml)

[Leer en español](README.es.md)

REST API for an online gallery of original artworks: catalog, cart and checkout (one invoice per artist),
commissions with an agreed price, an artist dashboard and administration.
Built for the Interactive Applications course at UADE (group 11). The React frontend lives in
[Gallery-Frontend](https://github.com/Pili-v/Gallery-Frontend).

**Stack:** Java 17, Spring Boot 4 (Web, Security with JWT, Data JPA), PostgreSQL, Cloudinary for images,
springdoc (Swagger UI).

## Run it locally

You need Java 17+, Docker and a free [Cloudinary](https://cloudinary.com) account (only for image uploads).

1. Start the database: `docker compose up -d`
2. Copy `src/main/resources/application.properties.example` to `application.properties` (it is not versioned) and set
   the JWT secret and `cloudinary.url`. The database values already match `docker-compose.yml`.
3. Start the API at `http://localhost:8080`:

```bash
./mvnw spring-boot:run      # on Windows: .\mvnw.cmd spring-boot:run
```

Flyway creates the tables on startup. Interactive API documentation is at
[`/swagger-ui.html`](http://localhost:8080/swagger-ui.html).

### Or run everything with Docker

Copy `.env.example` to `.env`, set `JWT_SECRET` (and `CLOUDINARY_URL` to upload photos) and run:

```bash
docker compose --profile app up --build
```

The API and its database start together at `http://localhost:8080`, with sample data (see [Demo mode](#demo-mode)). The image contains no secrets: all configuration
comes from environment variables.

## Configuration

The `prod` profile reads everything from environment variables:

| Variable | Purpose |
|---|---|
| `SPRING_PROFILES_ACTIVE` | `prod`, or `prod,demo` to load the sample data |
| `DB_URL` | JDBC URL, e.g. `jdbc:postgresql://host/db?sslmode=require` |
| `DB_USER`, `DB_PASSWORD` | Database credentials |
| `JWT_SECRET` | Key that signs the tokens, 32 characters or more |
| `CORS_ALLOWED_ORIGINS` | Deployed frontend URL(s), comma-separated; localhost is always allowed |
| `CLOUDINARY_URL` | Optional, only for photo uploads |
| `PORT` | Optional, 8080 by default |

The database schema lives in Flyway migrations (`src/main/resources/db/migration`). `/actuator/health` is the only
actuator endpoint exposed.

### Demo mode

The `demo` profile loads sample data. Every day at 5 am (Argentina) it **wipes the database** and loads it again, so
visitors can change anything safely; never use it with real data. Original photos cannot be deleted.

| Account | Email | Password |
|---|---|---|
| Client | `cliente1@gallery.com` | `Demo1234!` |
| Artist | `artista1@gallery.com` | `Demo1234!` |

## Tests

```bash
./mvnw verify
```

Integration tests start the whole application against a throwaway PostgreSQL with Testcontainers, so Docker must be
running. They cover checkout (stock, invoices, frozen prices, discounts, concurrent payments), commission payment and
authentication/authorization. They also run on every push and pull request with GitHub Actions.

## Architecture

`controllers` (HTTP and input validation) → `services` (business rules) → `repositories` (Spring Data JPA).
Also: `entities`, `exceptions` (a global handler maps them to 400, 403, 404 and 409 with a clear message),
`security` (JWT and resource ownership checks) and `config`.

## Main rules

- **Roles:** `CLIENTE`, `ARTISTA`, `ARTISTA_CLIENTE` and `ADMIN`. The caller's identity always comes from the token,
  never from the request body.
- **Checkout:** a single transaction that locks the cart, validates availability and stock for every item before
  writing anything, freezes prices in the invoice and decrements stock.
- **Prices:** a discount applies only while its end date has not passed. Cart and checkout compute the same price.
- **Commissions:** the artist proposes a price, the client accepts it (seeing the amount) and the invoice is issued
  only on payment.
- **Artworks:** soft-deleted. Each one travels with its variants and images; the gallery is saved whole or not at all.
- **Lists:** paginated (100 per page at most); an empty list answers 204.

## Design decisions

Short records of the choices that shape the code, in [`docs/adr`](docs/adr):

1. [PostgreSQL instead of MySQL](docs/adr/0001-postgresql.md)
2. [Roles by composition](docs/adr/0002-roles-by-composition.md)
3. [Transactional checkout](docs/adr/0003-transactional-checkout.md)
4. [Frozen prices and derived discounts](docs/adr/0004-frozen-prices.md)
5. [Atomic stock decrement](docs/adr/0005-atomic-stock.md)
6. [Commission payment and invoicing](docs/adr/0006-commission-payment.md)
7. [Images in external storage](docs/adr/0007-image-storage.md)

## Create an artist profile

`POST /api/usuarios/me/perfil-artista` with `Authorization: Bearer <token>` and the body
`{ "nombre_artistico": "…", "acepta_encargos": true }`. A `CLIENTE` becomes `ARTISTA_CLIENTE`.
