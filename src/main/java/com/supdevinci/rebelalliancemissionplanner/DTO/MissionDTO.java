package com.supdevinci.rebelalliancemissionplanner.DTO;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;

public record MissionDTO(String nom, PlaneteDTO planete, VaisseauDTO vaisseau, List<String> equipage) {
    public static MissionDTO from(Mission a){
        return new MissionDTO(
                a.nom(),
                PlaneteDTO.from(a.planete()),
                VaisseauDTO.from(a.vaisseau()),
                a.equipage().stream().map(personnage -> personnage.nom()).toList()
        );
    }
}
