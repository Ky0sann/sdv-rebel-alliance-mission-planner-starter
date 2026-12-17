# Journée 1

## 1. Où vit chaque règle métier ?

R1 est vérifiée dans `MissionService.createMission`, qui consulte les catalogues pour retrouver la planète, le vaisseau et chaque membre de l’équipage.

R2 est vérifiée dans le constructeur de `Mission`, car le vaisseau et l’équipage suffisent pour calculer si la capacité est dépassée.

R3 est vérifiée dans `MissionService`, car savoir si le vaisseau est déjà engagé demande de consulter les missions enregistrées via `MissionRepository`.

## 2. Qui génère l’identifiant d’une mission et pourquoi ?

`MissionService.createMission` génère l’identifiant au moment de construire la mission avec `missions.findAll().size() + 1`.
Ce choix permet de donner son identifiant à la mission dès sa création.

Cette stratégie suffit pour le socle, où les créations se font successivement et où aucune mission n’est supprimée.

## ⭐ Bonus
Une mission devrait seulement stocker que les identifiants et non les noms, car les nom peuvent être modifiés ou dupliqués ce qui peut créer une certaine confusion au niveau des données. Tandis que les identifiant eux sont uniques et fixes, permetant de référé directement vers une valeur précise, même si par derrière le nom a été modifié.   

# Journée 2
## Question de conception A
La liste des missions est un objet JSON. Si on voudrait ajouter un total ou une pagination, de nouveaux attributs "total" et "pageNumber" seront ajouter dans la response body.  

## Question de conception B
Utiliser le code HTTP 409 (Conflict) lorsqu'un vaisseau est déjà engagé. La requête est valide, mais ne peut pas être traitée en raison de l'état actuel de la ressource.

Utiliser le code HTTP 422 (Unprocessable Content) lorsque l'équipage dépasse la capacité du vaisseau. Le contenu et la syntaxe de la requête sont correctes, mais ne peut pas être traitée car elle enfreint une règle métier.

On utilise POST /api/missions/{id}/complete plutôt que de laisser le client modifier le statut, parce que le serveur doit vérifier que la mission peut encore être terminée avant de libérer son vaisseau.