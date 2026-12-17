package com.supdevinci.rebelalliancemissionplanner.DTO;

import com.supdevinci.rebelalliancemissionplanner.model.Personnage;

public record PersonnageDTO(int id, String nom) {
    public static PersonnageDTO from(Personnage a){
        return new PersonnageDTO(a.id(), a.nom());
    }
}
