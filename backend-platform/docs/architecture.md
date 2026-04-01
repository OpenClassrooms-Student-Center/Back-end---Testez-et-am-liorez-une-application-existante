# Architecture du starter kit

## Objectif

Avoir une base lisible, reutilisable et versionnable pour l'authentification JWT.

## Modules

### `auth-core`

Contient le coeur technique reutilisable:
- configuration JWT (`jwt.secret`, `jwt.expiration-millis`)
- service de generation/validation de token
- auto-configuration Spring Boot

### `etudiant-backend-app`

Contient la logique applicative du domaine user:
- endpoint `/api/login`
- filtre JWT HTTP
- regles d'autorisation (`SecurityFilterChain`)
- endpoint protege de demonstration (`/api/me`)

## Principe de separation

- Ce qui depend du domaine metier reste dans l'application.
- Ce qui est purement technique et reutilisable va dans `auth-core`.

