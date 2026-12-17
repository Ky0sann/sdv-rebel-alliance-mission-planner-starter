package com.supdevinci.rebelalliancemissionplanner.repository;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;

import java.util.List;
import java.util.Optional;

public interface MissionRepository {
    void save(Mission mission);
    Optional<Mission> findById(int id);
    List<Mission> findAll();
    void defineMissionAsDone(int id);
}
