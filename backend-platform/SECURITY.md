# SECURITY

## Objectif

Documenter les controles de securite du prototype backend et les actions de suivi.

## Mesures en place

- Authentification stateless via JWT
- Endpoint public: `POST /api/login`
- Endpoint protege: `GET /api/me`
- Filtre JWT applique avant `UsernamePasswordAuthenticationFilter`
- Politique de session: `STATELESS`

## Controle d'acces

- Sans token valide, les endpoints proteges retournent `401`.
- Avec token valide, l'utilisateur peut acceder a ses ressources protegees.

## Configuration sensible

Fichier concerne: `etudiant-backend-app/src/main/resources/application.yml`

- `jwt.secret`
- `jwt.expiration-millis`
- identifiants demo (`app.auth.demo-user.*`)

### Regles de hygiene

- Ne pas commiter de secret de production en clair.
- Utiliser des variables d'environnement pour les secrets hors environnement local.
- Conserver des secrets differents par environnement (dev/test/prod).

## Scan de securite (a produire pour le rendu)

Commande Maven utile:

```powershell
mvn -f pom.xml dependency:tree
```

Exemple d'outils a integrer en CI (selon contexte de rendu):

- Scan CVE des dependances Maven
- Secret scanning GitHub

## Risques residuels identifies

- Prototype avec utilisateur de demonstration unique.
- Pas de gestion de rotation/revocation de token.
- Pas de gestion avancee anti-bruteforce sur l'endpoint login.

## Plan de remediation court terme

1. Externaliser les secrets par variables d'environnement.
2. Ajouter une verification de robustesse des tokens (tests supplementaires).
3. Integrer un scan de dependances dans la CI et traiter les CVE critiques.

