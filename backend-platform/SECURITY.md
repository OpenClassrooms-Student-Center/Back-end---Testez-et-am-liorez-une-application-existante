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

Variables d'environnement attendues:

- `JWT_SECRET` -> `jwt.secret`
- `JWT_EXPIRATION_MILLIS` -> `jwt.expiration-millis`
- `APP_AUTH_DEMO_USER_LOGIN` -> `app.auth.demo-user.login`
- `APP_AUTH_DEMO_USER_PASSWORD` -> `app.auth.demo-user.password`

## Methodologie de scan

### Dependances (CVE)

- Outil utilise: validation CVE sur dependances Maven.
- Date du scan: 2026-03-30.
- Surveillance continue: scan CI sur chaque Pull Request vers `main` + execution nightly.
- Politique de blocage: echec CI si CVSS >= 7 (High/Critical).
- Perimetre scanne (direct dependencies):
  - `org.springframework.boot:spring-boot-starter-web@3.5.5`
  - `org.springframework.boot:spring-boot-starter-security@3.5.5`
  - `org.springframework.boot:spring-boot-starter-test@3.5.5`
  - `io.jsonwebtoken:jjwt-api@0.12.6`
  - `io.jsonwebtoken:jjwt-impl@0.12.6`
  - `io.jsonwebtoken:jjwt-jackson@0.12.6`
  - `org.projectlombok:lombok@1.18.38`

### Secrets

- Verifications manuelles en cours dans le repo.
- Secret scanning automatise recommande en CI (GitHub Advanced Security ou equivalent).

## Resultats du scan

- CVE connues trouvees sur le perimetre ci-dessus: **0**.
- Niveau de risque immediat sur dependances directes: **faible**.

## Limites du resultat

- Le scan couvre les dependances directes; les transitives doivent etre surveillees en CI.
- Un scan ponctuel ne remplace pas une surveillance continue.

## Integration CI

- Workflow: `.github/workflows/ci-maven.yml`
- Job dedie: `cve-scan`
- Commande utilisee:

```powershell
mvn -B -ntp -f pom.xml org.owasp:dependency-check-maven:12.1.0:check -Dformat=HTML -Dformat=JSON -DfailBuildOnCVSS=7
```

- Rapports publies en artefact CI:
  - `dependency-check-report.html`
  - `dependency-check-report.json`

## Risques residuels identifies

- Prototype avec utilisateur de demonstration unique.
- Pas de gestion de rotation/revocation de token.
- Pas de gestion avancee anti-bruteforce sur l'endpoint login.

## Plan de remediation court terme (priorise)

1. Externaliser les secrets par variables d'environnement.
2. Integrer un scan CVE en CI (PR + nightly) et traiter les CVE High/Critical en priorite.
3. Ajouter une verification de robustesse des tokens (tests supplementaires).
4. Activer un secret scanning automatique et definir une procedure de rotation des secrets.


