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
- Langue: resume du commit en francais
- Modele local: `./.gitmessage`

Exemples:
- `feat(auth-core): ajouter un helper d'extraction des claims`
- `fix(etudiant-app): gerer un token invalide en 401`
- `test(auth-core): ajouter un test de token expire`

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
- scan CVE dedie sur `pull_request` vers `main` et en nightly (`schedule`)
- Java 21
- commande: `mvn -B -ntp -f pom.xml clean verify`
- scan CVE bloqueur: `-DfailBuildOnCVSS=7` (High/Critical)

Verification locale recommandee avant PR (securite):

```powershell
mvn -B -ntp -f pom.xml org.owasp:dependency-check-maven:12.1.0:check -Dformat=HTML -Dformat=JSON -DfailBuildOnCVSS=7
```

## Regles d'hygiene

- Ne pas commiter `target/`
- Ne pas commiter de secrets (`.env`, `*.pem`, `*.key`)
- Garder les warnings techniques sous controle (deprecation, config)


