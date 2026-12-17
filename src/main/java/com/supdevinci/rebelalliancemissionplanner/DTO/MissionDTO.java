package com.supdevinci.rebelalliancemissionplanner.DTO;

import java.util.List;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

public record MissionDTO(int id, String nom, Planete planete, Vaisseau vaisseau, List<Personnage> equipage) {
    static MissionDTO from(Mission a){
        return new MissionDTO(a.id(), a.nom(), a.planete(), a.vaisseau(), a.equipage());
    }
}
