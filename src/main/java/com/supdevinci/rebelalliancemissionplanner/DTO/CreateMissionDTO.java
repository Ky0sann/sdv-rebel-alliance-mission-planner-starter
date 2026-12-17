package com.supdevinci.rebelalliancemissionplanner.DTO;

import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

import java.util.List;

public record CreateMissionDTO(String nom, Planete planete, Vaisseau vaisseau, List<Personnage> equipage) {
    public static CreateMissionDTO from(Mission a){
        return new CreateMissionDTO( a.nom(), a.planete(), a.vaisseau(), a.equipage());
    }
}
