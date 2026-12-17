package com.supdevinci.rebelalliancemissionplanner.service;

import com.supdevinci.rebelalliancemissionplanner.exception.*;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import com.supdevinci.rebelalliancemissionplanner.repository.MissionRepository;
import com.supdevinci.rebelalliancemissionplanner.repository.PersonnageRepository;
import com.supdevinci.rebelalliancemissionplanner.repository.PlaneteRepository;
import com.supdevinci.rebelalliancemissionplanner.repository.VaisseauRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MissionService {

    private final PlaneteRepository planetes;
    private final PersonnageRepository personnages;
    private final VaisseauRepository vaisseaux;
    private final MissionRepository missions;
    private static final Logger LOG = LoggerFactory.getLogger(MissionService.class);

    private final int maxMissionsActives;

    public MissionService(PlaneteRepository planetes, PersonnageRepository personnages, VaisseauRepository vaisseaux, MissionRepository missions, @Value("${mission.max-missions-actives:4}") int maxMissionsActives) {
        this.planetes = planetes;
        this.personnages = personnages;
        this.vaisseaux = vaisseaux;
        this.missions = missions;
        this.maxMissionsActives = maxMissionsActives;
    }

    public Mission createMission(String nom, int idPlanete, int idVaisseau, List<Integer> idEquipage) {
        LOG.info(nom);
        Planete planete = planetes.findById(idPlanete).orElseThrow(() -> new PlanetMissingException("id=" + idPlanete));
        Vaisseau vaisseau = vaisseaux.findById(idVaisseau).orElseThrow(() -> new VehicleMissingException("id=" + idVaisseau));
        List<Personnage> equipage = idEquipage.stream()
                .map(id -> personnages.findById(id).orElseThrow(() -> new PersonMissingException("id=" + id)))
                .toList();

        List<Mission> missionsActives = missions.findAll().stream()
                .filter(mission -> !mission.termine())
                .toList();

        if (missionsActives .size() >= maxMissionsActives) {
            LOG.error("Erreur lors de la création de la mission. Le nombre maximum de missions actives a été atteint");
            throw new MissionLimitReachedException(maxMissionsActives);
        }

        boolean dejaEngage = missionsActives.stream()
                .anyMatch(mission -> mission.vaisseau().id() == vaisseau.id());

        if (dejaEngage) {
            LOG.error("Erreur lors de la création de la mission. Le vaisseau sélectionné est eja déployé");
            throw new MissionVehiculeAlreadyDeployedException(vaisseau.nom());
        }

        List<Integer> personnagesRequis = vaisseau.personnagesRequis().orElse(List.of());
        if (!personnagesRequis.isEmpty()) {
            Set<Integer> idsEquipage = equipage.stream()
                    .map(Personnage::id)
                    .collect(Collectors.toSet());
            if (personnagesRequis.stream().noneMatch(idsEquipage::contains)) {
                LOG.error("Erreur lors de la création de la mission. Le vaisseau necessite un pilote spécifique qui n'est pas présent dans l'équipage");
                throw new MissionCrewMissingRequiredCharacterException(vaisseau.nom());
            }
        }

        Mission mission = new Mission(missions.findAll().size() + 1, nom, planete, vaisseau, equipage, false);
        missions.save(mission);
        LOG.info("La mission a été créée avec succès");
        return mission;
    }

    public void completeMission(int id) {
        LOG.info("La mision avec l'id : " + id + " est terminée");
        missions.defineMissionAsDone(id);
    }

    public List<Mission> getAllMissions() {
        LOG.info("Récupération de toutes les missions");
        List<Mission> allMissions = missions.findAll();
        LOG.debug("{} missions trouvées", allMissions.size());
        return allMissions;
    }

    public Mission getMissionById(int id) {
        LOG.info("Récupération de la mission avec l'id : " + id);
        return missions.findById(id).orElseThrow(() -> new MissionMissingException("id=" + id));
    }
}
