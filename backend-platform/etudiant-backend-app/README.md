# etudiant-backend-app

Application exemple qui consomme `auth-core`.

## Endpoints

- `POST /api/login` (public)
- `GET /api/me` (protege, token JWT requis)

## Lancer l'application

```powershell
mvn -f backend-platform/etudiant-backend-app/pom.xml spring-boot:run
```

