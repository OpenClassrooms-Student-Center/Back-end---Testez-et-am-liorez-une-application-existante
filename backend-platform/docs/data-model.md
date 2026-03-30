# Modele de donnees (MVP actuel)

## Contexte

Le prototype actuel couvre le socle d'authentification JWT.
Le domaine "transfert de fichiers" sera ajoute dans les US suivantes.

## Entites logiques actuelles

### DemoUser (configuration)

Source: `application.yml`

- `login`
- `password` (format Spring Security, ex. `{noop}demo123`)

Ce n'est pas encore une entite persistee en base de donnees.

### JWT Claims

Generees par `JwtService`:

- `sub` : login utilisateur
- `iat` : date d'emission
- `exp` : date d'expiration

## Projection cible (etape fichiers)

A implementer pour les US de transfert:

### User

- `id` (UUID)
- `email` ou `login`
- `password_hash`
- `created_at`

### FileAsset

- `id` (UUID)
- `owner_id` (FK -> User)
- `original_name`
- `storage_path`
- `size_bytes`
- `content_type`
- `created_at`

### ShareLink

- `id` (UUID)
- `file_id` (FK -> FileAsset)
- `token`
- `expires_at`
- `created_at`

## Relations cibles

- `User` 1..n `FileAsset`
- `FileAsset` 1..n `ShareLink`

## Note architecture

Ce document complete `docs/architecture.md` et le contrat `docs/openapi.yaml`.

