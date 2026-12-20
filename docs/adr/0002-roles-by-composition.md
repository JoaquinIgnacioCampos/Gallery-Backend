# 2. Roles by composition

Status: accepted

## Context
The same person can buy artworks and sell their own. Modelling `Cliente` and `Artista` as separate user types would
force two accounts for that person.

## Decision
There is one `Usuario` with a `Rol` (`CLIENTE`, `ARTISTA`, `ARTISTA_CLIENTE`, `ADMIN`). Selling is a separate,
optional `PerfilArtista` linked one-to-one to the user. Creating the profile promotes a `CLIENTE` to
`ARTISTA_CLIENTE`. The token carries only the email: the role is read from the database on every request, and the
caller's identity never comes from the request body.

## Consequences
- A role change takes effect on the next request, without waiting for a token to expire.
- Route-level rules live in `SecurityConfig`; "is this resource yours?" checks live in the services (`OwnershipGuard`).
- An `ADMIN` has no artist profile, so `/me` artist routes answer 403 for them.
