# etudiant-backend-app

Application exemple qui consomme `auth-core`.

## Endpoints

- `POST /api/login` (public)
- `GET /api/me` (protege, token JWT requis)

## Lancer l'application

```powershell
mvn -f backend-platform/etudiant-backend-app/pom.xml spring-boot:run
```

## Documentation associee

- Contrat API: `../docs/openapi.yaml`
- Plan de test: `../TESTING.md`
- Securite: `../SECURITY.md`
- Performance: `../PERF.md`

