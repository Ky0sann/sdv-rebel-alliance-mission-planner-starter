package com.supdevinci.rebelalliancemissionplanner.service;

import com.supdevinci.rebelalliancemissionplanner.exception.MissionCrewExceedsLimitException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionVehiculeAlreadyDeployedException;
import com.supdevinci.rebelalliancemissionplanner.exception.PlanetMissingException;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MissionServiceTest {
    private MissionService missionService;

    @BeforeEach
    public void setUp() {
        missionService = new MissionService(new PlaneteRepositoryInMemory(), new PersonnageRepositoryInMemory(), new VaisseauRepositoryInMemory(), new MissionRepositoryInMemory());
    }

    @Test
    public void accepterUneMissionAvecUnVaisseauDisponible() {
        Mission mission = missionService.createMission("Mission 1", 1, 10, List.of(1, 5));
        assertEquals(mission, missionService.getMissionById(mission.id()));
        assertEquals(1, missionService.getAllMissions().size());
    }

    @Test
    public void refuserUneMissionAvecUnVaisseauDejaEngage() {
        Mission mission = missionService.createMission("Mission 1", 1, 10, List.of(1, 5));
        var result = assertThrows(MissionVehiculeAlreadyDeployedException.class, () -> {
            missionService.createMission("Mission 2", 1, 10, List.of(9, 13));
        });
        assertTrue(result.getMessage().contains("already deployed"));
    }

    @Test
    public void refuserUneMissionAvecUnEquipageTropGrand() {
        var result = assertThrows(MissionCrewExceedsLimitException.class, () -> {
            missionService.createMission("Mission 3", 1, 12, List.of(1, 5));
        });
        assertTrue(result.getMessage().contains("exceeded the vehicle's limit"));
    }

    @Test
    public void refuserUneMissionAvecUnePlaneteInexistante() {
        var result = assertThrows(PlanetMissingException.class, () -> {
            missionService.createMission("Mission 4", 999, 10, List.of(1, 5));
        });
        assertTrue(result.getMessage().contains("The planet is missing"));
    }

}
