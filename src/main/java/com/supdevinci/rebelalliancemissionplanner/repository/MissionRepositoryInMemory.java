package com.supdevinci.rebelalliancemissionplanner.repository;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class MissionRepositoryInMemory implements MissionRepository {
    private final Map<Integer, Mission> missions = new HashMap<>();

    @Override
    public void save(Mission mission) {
        missions.put(mission.id(), mission);
    }

    @Override
    public Optional<Mission> findById(int id) {
        return Optional.ofNullable(missions.get(id));
    }

    @Override
    public List<Mission> findAll() {
        return new ArrayList<>(missions.values());
    }
}
