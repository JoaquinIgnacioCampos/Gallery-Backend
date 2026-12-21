# 1. PostgreSQL instead of MySQL

Status: accepted

## Context
The project started on MySQL. To publish a live demo at no cost it needs a hosted database with a free tier, and
Neon offers one for PostgreSQL.

## Decision
Use PostgreSQL as the only supported database. The driver and dialect were swapped and the application was tested end
to end against it.

## Consequences
- MySQL's default collation ignored case and accents; PostgreSQL does not. To keep the previous behaviour, email,
  username and style-name lookups compare in lower case, and text searches go through the `unaccent` extension
  (the first Flyway migration creates it).
- Queries use JPQL only, with no native SQL, so the change stayed small.
- A local database is one `docker compose up -d` away, with no MySQL install.
