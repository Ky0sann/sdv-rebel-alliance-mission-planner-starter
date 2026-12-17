package com.supdevinci.rebelalliancemissionplanner.DTO;

import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

public record VaisseauDTO(int id, String nom, int capacitePassagers) {
    static VaisseauDTO from(Vaisseau a){
        return new VaisseauDTO(a.id(), a.nom(), a.capacitePassagers());
    }
}
