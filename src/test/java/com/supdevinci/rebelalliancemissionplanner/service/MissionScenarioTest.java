package com.supdevinci.rebelalliancemissionplanner.service;

import com.supdevinci.rebelalliancemissionplanner.exception.MissionCrewExceedsLimitException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionVehiculeAlreadyDeployedException;
import com.supdevinci.rebelalliancemissionplanner.exception.PlanetMissingException;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = "mission.stockage=memory")
class MissionScenarioTest {
    @Autowired
    private MissionService missionService;

    @Test
    void scenarioDeCreationDeRefusEtDeConsultation() {

        Mission mission1 = missionService.createMission("Mission 1", 2, 12, List.of(1));
        Mission mission2 = missionService.createMission("Mission 2", 3, 17, List.of(1, 5, 9));

        assertThrows(MissionVehiculeAlreadyDeployedException.class,
                () -> missionService.createMission("Seconde patrouille", 4, 12, List.of(9)));
        
        Mission mission3 = missionService.createMission("Mission 3", 1, 9, List.of(1, 5));

        assertThrows(PlanetMissingException.class,
                () -> missionService.createMission("Planete inconnue", 999, 12, List.of(1)));
        assertThrows(MissionCrewExceedsLimitException.class,
                () -> missionService.createMission("Equipage trop nombreux", 2, 10, List.of(1, 5, 9, 13, 14, 18, 19, 25,31)));


        assertEquals(mission1, missionService.getMissionById(mission1.id()));
        assertEquals(mission2, missionService.getMissionById(mission2.id()));
        assertEquals(mission3, missionService.getMissionById(mission3.id()));

        List<Mission> missions = missionService.getAllMissions();
        assertEquals(3, missions.size());
        assertTrue(missions.containsAll(List.of( mission1, mission2, mission3)));
    }
}
