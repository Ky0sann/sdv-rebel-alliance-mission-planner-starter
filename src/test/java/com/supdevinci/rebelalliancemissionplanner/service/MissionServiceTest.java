package com.supdevinci.rebelalliancemissionplanner.service;

import com.supdevinci.rebelalliancemissionplanner.exception.MissionCrewEmptyException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionCrewExceedsLimitException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionCrewMissingRequiredCharacterException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionNameMissingException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionVehiculeAlreadyDeployedException;
import com.supdevinci.rebelalliancemissionplanner.exception.PersonMissingException;
import com.supdevinci.rebelalliancemissionplanner.exception.PlanetMissingException;
import com.supdevinci.rebelalliancemissionplanner.exception.VehicleMissingException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionLimitReachedException;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.repository.MissionRepository;
import com.supdevinci.rebelalliancemissionplanner.repository.MissionRepositoryInMemory;
import com.supdevinci.rebelalliancemissionplanner.repository.PersonnageRepositoryInMemory;
import com.supdevinci.rebelalliancemissionplanner.repository.PlaneteRepositoryInMemory;
import com.supdevinci.rebelalliancemissionplanner.repository.VaisseauRepositoryInMemory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MissionServiceTest {
    private MissionService missionService;

    @BeforeEach
    public void setUp() {
        missionService = new MissionService(new PlaneteRepositoryInMemory(), new PersonnageRepositoryInMemory(), new VaisseauRepositoryInMemory(), new MissionRepositoryInMemory(), 4);
    }

    @Test
    public void accepterUneMissionAvecUnVaisseauDisponible() {
        Mission mission = missionService.createMission("Mission 1", 1, 10, List.of(13, 5));
        assertEquals(mission, missionService.getMissionById(mission.id()));
        assertEquals(1, missionService.getAllMissions().size());
    }

    @Test
    public void refuserUneMissionSansPersonnageRequis() {
        assertThrows(MissionCrewMissingRequiredCharacterException.class,
                () -> missionService.createMission("Mission 1", 1, 10, List.of(1, 5)));
    }

    @Test
    public void refuserUneMissionAvecUnVaisseauDejaEngage() {
        Mission mission = missionService.createMission("Mission 1", 1, 10, List.of(13, 5));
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

    @Test
    public void refuserUneMissionAvecUnPersonnageInexistant() {
        var result = assertThrows(PersonMissingException.class, () -> {
            missionService.createMission("Mission 5", 1, 10, List.of(999));
        });
        assertTrue(result.getMessage().contains("The person is missing"));
    }

    @Test
    public void refuserUneMissionAvecUnVaisseauInexistant() {
        var result = assertThrows(VehicleMissingException.class, () -> {
            missionService.createMission("Mission 6", 1, 999, List.of(1));
        });
        assertTrue(result.getMessage().contains("The vehicle is missing"));
    }

    @Test
    public void refuserUneMissionAvecUnNomVide() {
        var result = assertThrows(MissionNameMissingException.class, () -> {
            missionService.createMission("", 1, 17, List.of(1));
        });
        assertTrue(result.getMessage().contains("The mission name is missing"));
    }

    @Test
    public void refuserUneMissionAvecUnEquipageVide() {
        var result = assertThrows(MissionCrewEmptyException.class, () -> {
            missionService.createMission("Mission 7", 1, 17, List.of());
        });
        assertTrue(result.getMessage().contains("The mission crew is empty"));
    }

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

    @Test
    void refuserUneNouvelleMissionQuandLaLimiteConfigureeEstAtteinte() {
        Mission missionActive = missionService.createMission("Patrouille Falcon", 1, 10, List.of(13));

        MissionRepository depot = mock(MissionRepository.class);
        when(depot.findAll()).thenReturn(List.of(missionActive));

        MissionService service = new MissionService(
                new PlaneteRepositoryInMemory(),
                new PersonnageRepositoryInMemory(),
                new VaisseauRepositoryInMemory(),
                depot,
                1
        );

        assertThrows(MissionLimitReachedException.class, () ->
                service.createMission("Patrouille X-wing", 1, 12, List.of(1)));

        verify(depot, never()).save(any(Mission.class));
    }
}