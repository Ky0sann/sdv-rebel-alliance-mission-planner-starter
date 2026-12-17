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
## Question de conception
La liste des missions est un objet JSON. Si on voudrait ajouter un total ou une pagination, de nouveaux attributs "total" et "pageNumber" seront ajouter dans la response body.  
