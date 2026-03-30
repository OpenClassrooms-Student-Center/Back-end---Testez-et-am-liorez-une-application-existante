# MAINTENANCE

## Objectif

Definir une base de maintenance technique du prototype pour garantir sa stabilite dans le temps.

## Routine recommandee

### Hebdomadaire

- Verification des dependances (nouvelles versions/corrections)
- Revue des alertes de securite (CVE)
- Verification rapide des tests sur `develop`

### Mensuelle

- Mise a jour des dependances non critiques
- Revue des warnings de deprecation
- Revue de la documentation d'exploitation
- Reevaluation des risques securite/performance ouverts

## Procedure de mise a jour des dependances

1. Creer une branche `chore/deps-YYYY-MM`.
2. Mettre a jour les dependances (patch/minor d'abord).
3. Lancer les tests:

```powershell
mvn -f pom.xml clean test
```

4. Verifier les impacts de securite/performance.
5. Ouvrir une PR dediee avec plan de rollback.

## Gestion des incidents (minimal)

- Reproduire le probleme avec logs + contexte.
- Isoler la cause (module `auth-core` ou `etudiant-backend-app`).
- Corriger sur branche `fix/*`.
- Rejouer tests unitaires + integration.
- Deployer via procedure standard.

## Risques techniques connus

- Couverture de test globale a renforcer pour la mission.
- Endpoint metier de transfert de fichiers non encore implemente.
- Gestion des secrets a professionnaliser pour prod.

## Plan d'amelioration

1. Ajouter JaCoCo + seuil de couverture en CI.
2. Integrer scan CVE automatique.
3. Ajouter tests de non-regression sur les scenarios critiques.
4. Formaliser la release (tag + changelog).

## Critere de sortie de maintenance par release

- Tests `clean test` passent sur les deux modules.
- Aucun incident bloquant ouvert.
- Documentation d'exploitation synchronisee avec le code livre.


