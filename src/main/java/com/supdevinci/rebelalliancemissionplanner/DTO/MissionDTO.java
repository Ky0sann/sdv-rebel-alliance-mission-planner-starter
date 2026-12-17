package com.supdevinci.rebelalliancemissionplanner.DTO;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

public record MissionDTO(String nom, Planete planete, Vaisseau vaisseau, List<String> equipage) {
    public static MissionDTO from(Mission a){
        List<String> equipage = a.equipage().stream()
                .map(personnage -> personnage.nom())
                .toList();
        return new MissionDTO(a.nom(), a.planete(), a.vaisseau(), equipage);
    }
}
