package com.supdevinci.rebelalliancemissionplanner.model;

import com.supdevinci.rebelalliancemissionplanner.exception.MissionCrewExceedsLimitException;

import java.util.List;

public record Mission(
        int id,
        String nom,
        Planete planete,
        Vaisseau vaisseau,
        List<Personnage> equipage) {
    public Mission {
        equipage = List.copyOf(equipage);
        int maxCapacite = vaisseau.capacitePassagers() + 1;
        if (equipage.size() > maxCapacite) {
            throw new MissionCrewExceedsLimitException(equipage.size(), maxCapacite);
        }
    }
}
