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
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MissionService {

    private final PlaneteRepository planetes;
    private final PersonnageRepository personnages;
    private final VaisseauRepository vaisseaux;
    private final MissionRepository missions;

    public MissionService(PlaneteRepository planetes, PersonnageRepository personnages, VaisseauRepository vaisseaux, MissionRepository missions) {
        this.planetes = planetes;
        this.personnages = personnages;
        this.vaisseaux = vaisseaux;
        this.missions = missions;
    }

    public Mission createMission(String nom, int idPlanete, int idVaisseau, List<Integer> idEquipage) {
        Planete planete = planetes.findById(idPlanete).orElseThrow(() -> new PlanetMissingException("id=" + idPlanete));
        Vaisseau vaisseau = vaisseaux.findById(idVaisseau).orElseThrow(() -> new VehicleMissingException("id=" + idVaisseau));
        List<Personnage> equipage = idEquipage.stream()
                .map(id -> personnages.findById(id).orElseThrow(() -> new PersonMissingException("id=" + id)))
                .toList();

        boolean dejaEngage = missions.findAll().stream()
                .anyMatch(mission -> mission.vaisseau().id() == vaisseau.id());

        if (dejaEngage) {
            throw new MissionVehiculeAlreadyDeployedException(vaisseau.nom());
        }

        List<Integer> personnagesRequis = vaisseau.personnagesRequis().orElse(List.of());
        if (!personnagesRequis.isEmpty()) {
            Set<Integer> idsEquipage = equipage.stream()
                    .map(Personnage::id)
                    .collect(Collectors.toSet());
            if (personnagesRequis.stream().noneMatch(idsEquipage::contains)) {
                throw new MissionCrewMissingRequiredCharacterException(vaisseau.nom());
            }
        }

        Mission mission = new Mission(missions.findAll().size() + 1, nom, planete, vaisseau, equipage);
        missions.save(mission);
        return mission;
    }

    public List<Mission> getAllMissions() {
        return missions.findAll();
    }

    public Mission getMissionById(int id) {
        return missions.findById(id).orElseThrow(() -> new MissionMissingException("id=" + id));
    }
}
