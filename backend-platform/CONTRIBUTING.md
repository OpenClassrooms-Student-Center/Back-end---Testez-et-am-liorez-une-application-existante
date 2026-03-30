# Contributing

Ce projet suit un workflow Git/Maven simple et professionnel.

## Branching

- `main`: branche stable
- `feature/<sujet-court>`: nouvelle fonctionnalite
- `fix/<sujet-court>`: correction

Exemples:
- `feature/jwt-refresh-token`
- `fix/login-error-message`

## Commits

- Format: Conventional Commits
- Modele local: `./.gitmessage`

Exemples:
- `feat(auth-core): add claim extraction helper`
- `fix(etudiant-app): handle invalid token as 401`
- `test(auth-core): add expired token test`

Configurer le template de commit (une seule fois):

```powershell
git config commit.template .gitmessage
```

## Pull Requests

- 1 objectif technique par PR
- Petite PR preferee a grosse PR
- Le template PR est dans `.github/pull_request_template.md`

Checklist minimale avant PR:
- tests locaux OK
- pas de regression fonctionnelle evidente
- docs mises a jour si comportement modifie

## Verification locale

A la racine `backend-platform`:

```powershell
mvn -f pom.xml clean test
```

## CI GitHub

La CI est definie dans `.github/workflows/ci-maven.yml`:
- declenchement sur `push` et `pull_request` vers `main`
- Java 21
- commande: `mvn -B -ntp -f pom.xml clean verify`

## Regles d'hygiene

- Ne pas commiter `target/`
- Ne pas commiter de secrets (`.env`, `*.pem`, `*.key`)
- Garder les warnings techniques sous controle (deprecation, config)

