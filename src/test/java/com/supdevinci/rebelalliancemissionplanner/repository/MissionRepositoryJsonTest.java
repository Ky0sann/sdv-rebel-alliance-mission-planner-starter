package com.supdevinci.rebelalliancemissionplanner.repository;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.databind.json.JsonMapper;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class MissionRepositoryJsonTest {
    private static final Logger LOG = LoggerFactory.getLogger(MissionRepositoryJsonTest.class);
    @Test
    void conserveLaMissionEtSonEtatApresReouverture(@TempDir Path dossier) {
        // Given un dépôt de missions JSON
        Path fichier = dossier.resolve("data").resolve("missions.json");
        LOG.info("Fichier temporaire utilisé pour le test : {}", fichier);
        JsonMapper mapper = JsonMapper.builder().build();
        MissionRepositoryJson depot = new MissionRepositoryJson(mapper, fichier);

        assertTrue(depot.findAll().isEmpty());
        assertFalse(Files.exists(fichier.getParent()));

        // When on crée une mission et qu'on la sauvegarde
        Mission mission = new Mission(
                1,
                "Patrouille",
                new Planete(1, "Tatooine"),
                new Vaisseau(12, "X-wing", 0, Optional.of(List.of(1))),
                List.of(new Personnage(1, "Luke")),
                false
        );

        depot.save(mission);
        assertTrue(Files.isRegularFile(fichier));

        // Then on peut rouvrir le dépôt et retrouver la mission
        MissionRepositoryJson depotRouvert = new MissionRepositoryJson(mapper, fichier);
        List<Mission> missionsRelues = depotRouvert.findAll();
        LOG.info("Missions relues après réouverture du dépôt : {}", missionsRelues);
        assertEquals(List.of(mission), missionsRelues);
    }
}
