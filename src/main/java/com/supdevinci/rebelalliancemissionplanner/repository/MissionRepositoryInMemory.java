package com.supdevinci.rebelalliancemissionplanner.repository;

import com.supdevinci.rebelalliancemissionplanner.exception.MissionAlreadyCompletedException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionMissingException;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@ConditionalOnProperty(name = "mission.stockage", havingValue = "memory")
public class MissionRepositoryInMemory implements MissionRepository {
    private final Map<Integer, Mission> missions = new HashMap<>();
    private static final Logger LOG = LoggerFactory.getLogger(MissionRepositoryInMemory.class);

    @Override
    public void save(Mission mission) {
        missions.put(mission.id(), mission);
    }

    @Override
    public Optional<Mission> findById(int id) {
        LOG.info("Recherche de la mission id={}", id);
        return Optional.ofNullable(missions.get(id));
    }

    @Override
    public List<Mission> findAll() {
        LOG.info("Recherche de toutes les missions. Nombre de missions trouvées : {}", missions.size());
        return new ArrayList<>(missions.values());
    }

    @Override 
    public void defineMissionAsDone(int id) {
        LOG.info("Marquage de la mission avec l'id : " + id + " comme terminée");
        Mission mission = missions.get(id);

        if (mission != null) {
            if (mission.termine()){
                LOG.warn("La mission avec l'id : " + id + " est déjà terminée");
                throw new MissionAlreadyCompletedException();
            } 
            Mission missionTerminee = new Mission(mission.id(), mission.nom(), mission.planete(), mission.vaisseau(), mission.equipage(), true);
            missions.replace(id, missionTerminee);
        }
        else{
            LOG.warn("Aucune mission trouvée avec l'id : " + id);
            throw new MissionMissingException();
        }
    }
}
