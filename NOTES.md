# Journée 1

## 1. Où vit chaque règle métier ?

R1 est vérifiée dans `MissionService.createMission`, qui consulte les catalogues pour retrouver la planète, le vaisseau et chaque membre de l’équipage.

R2 est vérifiée dans le constructeur de `Mission`, car le vaisseau et l’équipage suffisent pour calculer si la capacité est dépassée.

R3 est vérifiée dans `MissionService`, car savoir si le vaisseau est déjà engagé demande de consulter les missions enregistrées via `MissionRepository`.

## 2. Qui génère l’identifiant d’une mission et pourquoi ?

`MissionService.createMission` génère l’identifiant au moment de construire la mission avec `missions.findAll().size() + 1`.
Ce choix permet de donner son identifiant à la mission dès sa création.

Cette stratégie suffit pour le socle, où les créations se font successivement et où aucune mission n’est supprimée.