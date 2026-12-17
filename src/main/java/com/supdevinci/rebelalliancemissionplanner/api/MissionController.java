package com.supdevinci.rebelalliancemissionplanner.api;

import com.supdevinci.rebelalliancemissionplanner.DTO.CreateMissionDTO;
import com.supdevinci.rebelalliancemissionplanner.DTO.MissionDTO;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.service.MissionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("api/missions")
public class MissionController {
    private final MissionService missionService;

    public MissionController(MissionService missionService) {
        this.missionService = missionService;
    }

    @GetMapping
    public List<MissionDTO> getMissions() {
        return missionService.getAllMissions().stream()
                .map(MissionDTO::from)
                .toList();
    }

    @GetMapping("/{id}")
    public MissionDTO getMission(@PathVariable("id") int id) {
        return MissionDTO.from(missionService.getMissionById(id));
    }

    @PostMapping
    public ResponseEntity<MissionDTO> createMission(@RequestBody CreateMissionDTO demande) {
        Mission mission = missionService.createMission(
                demande.nom(),
                demande.planete().id(),
                demande.vaisseau().id(),
                demande.equipage().stream().map(Personnage::id).toList()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .header("Location", "/api/missions/" + mission.id())
                .body(MissionDTO.from(mission));
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<Void> completeMission(@PathVariable("id") int id) {
        missionService.completeMission(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
