# etudiant-backend-app

Application exemple du domaine user qui consomme `auth-core`.

## Endpoints

- `POST /api/login` (public)
- `GET /api/me` (protege, token JWT requis)

## Lancer l'application

Variables d'environnement requises:

- `JWT_SECRET` (obligatoire)
- `JWT_EXPIRATION_MILLIS` (optionnel, defaut `86400000`)
- `APP_AUTH_DEMO_USER_LOGIN` (obligatoire)
- `APP_AUTH_DEMO_USER_PASSWORD` (obligatoire, ex: `{noop}demo123`)

```powershell
setx JWT_SECRET "change_me_with_a_long_random_secret_key"
setx APP_AUTH_DEMO_USER_LOGIN "demo"
setx APP_AUTH_DEMO_USER_PASSWORD "{noop}demo123"

mvn -f backend-platform/etudiant-backend-app/pom.xml spring-boot:run
```

## Documentation associee

- Contrat API: `../docs/openapi.yaml`
- Plan de test: `../TESTING.md`
- Securite: `../SECURITY.md`
- Performance: `../PERF.md`

