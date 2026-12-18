# Rebel Alliance Mission Planner

Projet réalisé par Mathis Huard et Alla-Eddine Boukabou.

Cette API permet de consulter le catalogue de l’Alliance rebelle, de créer des missions et de les clôturer. Les missions sont sauvegardées dans un fichier JSON et les vaisseaux proviennent par défaut de SWAPI.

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

## Catalogue

Les planètes et les personnages sont définis en mémoire. Pour choisir la source des vaisseaux, utiliser `VAISSEAUX_SOURCE` :

- `swapi` (par défaut) charge la première page de vaisseaux depuis SWAPI.
- `memory` utilise le catalogue intégré et permet de lancer l’application sans accès à SWAPI.

`SWAPI_BASE_URL` permet de changer l’adresse du service, par exemple pour utiliser un clone local. L’adresse par défaut est `https://swapi.dev/api`. Dans `application.yml`, `spring.http.clients.connect-timeout` vaut `1s` et `spring.http.clients.read-timeout` vaut `2s`.

## Documentation de l'API
### GET /api/personnages
Récupérer la liste des personnage
Exemple curl : 

curl -X 'GET' \
  'http://localhost:8080/api/personnages' \
  -H 'accept: */*'

### GET /api/vaisseaux
Récupérer la liste des vehicules
Exemple curl : 

curl -X 'GET' \
  'http://localhost:8080/api/vaisseaux' \
  -H 'accept: */*'

### GET /api/planetes
Récupérer la liste des planetes 
Exemple curl : 

curl -X 'GET' \
  'http://localhost:8080/api/planetes' \
  -H 'accept: */*'

### GET /api/missions
Récupérer la liste des missions
Exemple curl : 

curl -X 'GET' \
  'http://localhost:8080/api/missions' \
  -H 'accept: */*'

### GET /api/missions/{id}
Récupérer une mission par son identifiant
Exemple curl : 

curl -X 'GET' \
  'http://localhost:8080/api/missions/1' \
  -H 'accept: */*'

### POST /api/missions
Créer une nouvelle mission
Exemple curl : 

curl -X 'POST' \
  'http://localhost:8080/api/missions' \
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

### POST /api/missions/{id}/complete

Clôture une mission active et libère son vaisseau.

curl -X 'POST' \
  'http://localhost:8080/api/missions/1/complete' \
  -H 'accept: */*'


## Stockage des missions

`MISSION_STOCKAGE` sélectionne le stockage des missions. La valeur par défaut, `file`, conserve les missions après redémarrage. La valeur `memory` les conserve jusqu’à l’arrêt de l’application. `MISSION_FICHIER` permet de changer le chemin de sauvegarde, qui vaut `./data/missions.json` par défaut. La limite de missions actives est fixée à 4 par `mission.max-missions-actives` dans `application.yml`.

Le fichier JSON contient un tableau `missions` sous la forme `{"missions":[]}`. Chaque mission contient `id`, `nom`, `planete`, `vaisseau`, `equipage` et `termine`.

Si le fichier est absent, l’application démarre avec une liste vide et crée le dossier et le fichier à la première sauvegarde.
