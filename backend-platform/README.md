# backend-platform

Monorepo Maven propre pour separer:
- `auth-core`: librairie JWT reutilisable
- `etudiant-backend-app`: application Spring Boot qui consomme `auth-core`

## Structure

```text
backend-platform/
  auth-core/
  etudiant-backend-app/
  docs/
  pom.xml
```

## Prerequis

- Java 21
- Maven 3.9+

## Build global

```powershell
mvn -f backend-platform/pom.xml clean test
```

## Ouvrir dans IntelliJ

1. `File > Open` puis choisir le dossier `backend-platform`.
2. Laisser IntelliJ importer le projet Maven racine.
3. Verifier que les 2 modules apparaissent: `auth-core`, `etudiant-backend-app`.

## Conventions Git (simples)

- Branches: `main`, puis `feature/*`
- Commits: Conventional Commits (`feat:`, `fix:`, `docs:`, `chore:`)
- PR: courte, un objectif technique par PR

Exemples:
- `feat(auth-core): add reusable jwt service`
- `docs(repo): add architecture and setup guide`

## Kit workflow pro pret a l'emploi

- CI GitHub Actions: `.github/workflows/ci-maven.yml`
- Template PR: `.github/pull_request_template.md`
- Guide contribution: `CONTRIBUTING.md`
- Template de commit: `.gitmessage`

Activer le template de commit en local:

```powershell
git config commit.template .gitmessage
```

## Livrables mission

- Plan de tests: `TESTING.md`
- Securite: `SECURITY.md`
- Performance: `PERF.md`
- Maintenance: `MAINTENANCE.md`
- Contrat API: `docs/openapi.yaml`
- Modele de donnees: `docs/data-model.md`

