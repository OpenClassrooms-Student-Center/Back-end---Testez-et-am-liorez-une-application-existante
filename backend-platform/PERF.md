# PERF

## Objectif

Documenter une approche de verification de performance pour le prototype backend.

## Endpoint critique cible

Dans l'etat actuel du projet, endpoint critique principal:

- `POST /api/login`

A terme (mission complete):

- endpoint d'upload
- endpoint de download

## Metriques a suivre

- Temps de reponse (`p95`, `p99`)
- Debit (req/s)
- Taux d'erreur
- Utilisation CPU/memoire pendant le test

## Scenario de test minimal (prototype)

- 1 minute de charge stable
- 10 a 50 VU selon la machine locale
- Payload JSON de login valide

## Outils recommandes

- k6 (recommande mission)
- logs applicatifs structures pour corriger les goulots

## Exemple de script k6 (login)

```javascript
import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
  vus: 20,
  duration: '1m',
};

export default function () {
  const payload = JSON.stringify({ login: 'demo', password: 'demo123' });
  const params = { headers: { 'Content-Type': 'application/json' } };
  const res = http.post('http://localhost:8080/api/login', payload, params);
  check(res, {
    'status is 200': (r) => r.status === 200,
    'token exists': (r) => r.body && r.body.includes('token'),
  });
  sleep(1);
}
```

## Budget cible initial (a ajuster)

- `POST /api/login`: `p95 < 300 ms` en local
- Taux d'erreur: `< 1%`

## Etat actuel

- Aucun benchmark versionne pour l'instant.
- Action a faire: ajouter un dossier `perf/` avec scripts k6 et resultat date.

## Format de resultat attendu (rendu)

- Date d'execution du test
- Environnement de test (machine locale, JVM, profil)
- Parametres de charge (VU, duree)
- Metriques: p95, p99, req/s, taux d'erreur
- Conclusion: conforme/non conforme au budget cible
- Actions d'optimisation proposees


