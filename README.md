# Rebel Alliance Mission Planner · Starter

Point de départ du TP du module M1. L'énoncé est fourni à part (TP jour 1, 2 et 3).

## Technologies

- Java 25
- Spring Boot 4.2
- Maven (wrapper fourni)

## Lancer

Depuis IntelliJ IDEA (classe `RebelAllianceMissionPlannerApplication`), ou en ligne de commande :

```bash
mvnw.cmd spring-boot:run
mvnw.cmd clean test
```

## Ce que le starter fournit

Le **catalogue écrit en dur** du jour 1, réparti selon les couches vues en cours :

| Type (`model`) | Contrat (`repository`) | Implémentation en dur (`repository`) |
|---|---|---|
| `Vaisseau` (id, nom, capacité de passagers) | `VaisseauRepository` | `VaisseauRepositoryInMemory` |
| `Planete` (id, nom) | `PlaneteRepository` | `PlaneteRepositoryInMemory` |
| `Personnage` (id, nom) | `PersonnageRepository` | `PersonnageRepositoryInMemory` |

Les identifiants sont ceux de [SWAPI](https://swapi.dev). Les implémentations sont des beans Spring (`@Repository`) : il suffit de demander le contrat dans un constructeur.

> Les noms des classes, des attributs, des méthodes et des packages **ne sont pas imposés** : renommez, déplacez, complétez librement.

Tout le reste (missions, règles métier, API, persistance, client SWAPI) est à écrire.


# TP Jour 2
## Documentation de l'API
### GET /api/personnages
Récupérer la liste des personnage
Exemple curl : 

curl -X 'GET' \
  'http://localhost:8081/api/personnages' \
  -H 'accept: */*'

### GET /api/vaisseaux
Récupérer la liste des vehicules
Exemple curl : 

curl -X 'GET' \
  'http://localhost:8081/api/vaisseaux' \
  -H 'accept: */*'

### GET /api/planetes
Récupérer la liste des planetes 
Exemple curl : 

curl -X 'GET' \
  'http://localhost:8081/api/planetes' \
  -H 'accept: */*'

### GET /api/missions
Récupérer la liste des missions
Exemple curl : 

curl -X 'GET' \
  'http://localhost:8081/api/missions' \
  -H 'accept: */*'

### GET /api/missions/{id}
Récupérer une mission par son identifiant
Exemple curl : 

curl -X 'GET' \
  'http://localhost:8081/api/missions/1' \
  -H 'accept: */*'

### POST /api/missions
Créer une nouvelle mission
Exemple curl : 

curl -X 'POST' \
  'http://localhost:8081/api/missions' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -d '{
  "nom": "Reconnaissance de Yavin IV",
  "planete": {
    "id": 3,
    "nom": "Yavin IV"
  },
  "vaisseau": {
    "id": 12,
    "nom": "X-wing",
    "capacitePassagers": 0
  },
  "equipage": [
    {
      "id": 1,
      "nom": "Luke Skywalker"
    }
  ]
}'

## Stockage des missions

Dans `application.yml`, `mission.stockage` vaut `memory` par défaut. Avec `file`, les missions sont conservées après redémarrage. `mission.fichier` définit le chemin de sauvegarde (`./data/missions.json` par défaut).

Le fichier JSON contient un tableau `missions` sous la forme `{"missions":[]}`. Chaque mission contient `id`, `nom`, `planete`, `vaisseau`, `equipage` et `termine`.

Si le fichier est absent, l’application démarre avec une liste vide et crée le dossier et le fichier à la première sauvegarde.
