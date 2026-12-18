package com.supdevinci.rebelalliancemissionplanner.repository;

import com.supdevinci.rebelalliancemissionplanner.exception.MissionAlreadyCompletedException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionMissingException;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.repository.model.FichierMissions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

@Repository
@ConditionalOnProperty(name = "mission.stockage", havingValue = "file")
public class MissionRepositoryJson implements MissionRepository {
    private final ObjectMapper objectMapper;
    private final Path filePath;

    public MissionRepositoryJson(ObjectMapper objectMapper, @Value("${mission.fichier}") Path filePath) {
        this.objectMapper = objectMapper;
        this.filePath = filePath;
    }

    @Override
    public void save(Mission mission) {
        Map<Integer, Mission> missions = lireMissionsParId();
        missions.put(mission.id(), mission);
        ecrireMissions(new ArrayList<>(missions.values()));
    }

    @Override
    public Optional<Mission> findById(int id) {
        return Optional.ofNullable(lireMissionsParId().get(id));
    }

    @Override
    public List<Mission> findAll() {
        return lireMissions();
    }

    @Override
    public void defineMissionAsDone(int id) {
        Map<Integer, Mission> missions = lireMissionsParId();
        Mission mission = missions.get(id);

        if (mission == null) {
            throw new MissionMissingException();
        }
        if (mission.termine()) {
            throw new MissionAlreadyCompletedException();
        }

        Mission missionTerminee = new Mission(
                mission.id(), mission.nom(), mission.planete(),
                mission.vaisseau(), mission.equipage(), true
        );

        missions.replace(id, missionTerminee);
        ecrireMissions(new ArrayList<>(missions.values()));
    }

    private List<Mission> lireMissions() {
        if (Files.notExists(filePath)) {
            return new ArrayList<>();
        }

        FichierMissions fichier = objectMapper.readValue(
                filePath.toFile(), FichierMissions.class
        );
        return new ArrayList<>(fichier.missions());
    }

    private Map<Integer, Mission> lireMissionsParId() {
        Map<Integer, Mission> missions = new LinkedHashMap<>();
        for (Mission mission : lireMissions()) {
            missions.put(mission.id(), mission);
        }
        return missions;
    }

    private void ecrireMissions(List<Mission> missions) {
        try {
            Files.createDirectories(filePath.getParent());
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Impossible de créer le dossier de sauvegarde des missions.", e
            );
        }

        objectMapper.writerWithDefaultPrettyPrinter()
                .writeValue(filePath.toFile(), new FichierMissions(missions));
    }
}
