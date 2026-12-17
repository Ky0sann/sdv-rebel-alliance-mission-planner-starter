package com.supdevinci.rebelalliancemissionplanner.DTO;

import com.supdevinci.rebelalliancemissionplanner.model.Planete;

public record PlaneteDTO(int id, String nom) {
    public static PlaneteDTO from(Planete a){
        return new PlaneteDTO(a.id(), a.nom());
    }
}
