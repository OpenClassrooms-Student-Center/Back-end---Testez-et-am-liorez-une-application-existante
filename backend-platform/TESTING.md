# TESTING

## Objectif

Documenter le plan de test du prototype backend et les verifications minimales a executer avant livraison.

## Perimetre actuel

- Module `auth-core`
- Module `user-backend-app`
- Flux couvert: authentification JWT du domaine user (`/api/login`, `/api/me`)

## Strategie

- Tests unitaires sur la logique JWT (`auth-core`)
- Tests d'integration Spring sur le flux d'authentification user (`user-backend-app`)
- Execution globale via Maven au niveau du monorepo

## Cas critiques et criteres d'acceptation

| ID | Fonctionnalite | Type | Critere d'acceptation |
|---|---|---|---|
| T-01 | Generation de token JWT | Unitaire | Le token retourne est non vide |
| T-02 | Extraction du login depuis JWT | Unitaire | Le login extrait correspond a l'utilisateur authentifie |
| T-03 | Validation de token pour le bon utilisateur | Unitaire | `isTokenValid` retourne `true` |
| T-04 | Login API | Integration | `POST /api/login` retourne `200` + `token` |
| T-05 | Acces protege avec token valide | Integration | `GET /api/me` retourne `200` |
| T-06 | Acces protege sans token | Integration | `GET /api/me` retourne `401` |

## Commandes d'execution

Depuis la racine `backend-platform`:

```powershell
mvn -f pom.xml clean test
```

Execution module par module:

```powershell
mvn -f auth-core/pom.xml test
mvn -f user-backend-app/pom.xml test
```

## Resultat actuel connu

- Les tests unitaires de `JwtService` sont presentes dans `auth-core/src/test/java/com/youssefdev/authcore/jwt/JwtServiceTest.java`.
- Les tests d'integration du flux auth sont presentes dans `user-backend-app/src/test/java/com/youssefdev/user/AuthFlowIntegrationTest.java`.

## Couverture

- Etat actuel: mesure de couverture non activee dans la CI.
- Objectif de mission: atteindre un seuil de 70%+ et publier un rapport.
- Outil recommande: JaCoCo (rapport HTML/XML + seuil minimal).

### Commande cible (apres activation JaCoCo)

```powershell
mvn -f pom.xml clean verify
```

### Ecart a combler pour le rendu

- Ajouter des tests des fonctionnalites metier a venir (upload/download/partage).
- Ajouter des tests de robustesse auth (token invalide/expire/utilisateur different).
- Capturer un rapport de couverture date et l'inclure dans le dossier de livrables.

## Prochaine amelioration recommande

- Tests JWT de robustesse deja couverts: token invalide, utilisateur different.
- Reste a ajouter: test de token expire.


