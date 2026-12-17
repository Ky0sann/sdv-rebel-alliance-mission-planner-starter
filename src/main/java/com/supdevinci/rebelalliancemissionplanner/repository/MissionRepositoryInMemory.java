package com.supdevinci.rebelalliancemissionplanner.repository;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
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
}
