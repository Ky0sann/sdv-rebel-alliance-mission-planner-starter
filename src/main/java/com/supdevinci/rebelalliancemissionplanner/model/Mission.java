package com.supdevinci.rebelalliancemissionplanner.model;

import com.supdevinci.rebelalliancemissionplanner.exception.MissionCrewEmptyException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionCrewExceedsLimitException;
import com.supdevinci.rebelalliancemissionplanner.exception.MissionNameMissingException;

import java.util.List;

public record Mission(
        int id,
        String nom,
        Planete planete,
        Vaisseau vaisseau,
        List<Personnage> equipage,
        boolean termine) {
    public Mission {
        // BONUS : vérifier que le nom de la mission et l'équipage ne sont pas vides
        if (nom == null || nom.isBlank()) {
            throw new MissionNameMissingException();
        }

        if (equipage == null || equipage.isEmpty()) {
            throw new MissionCrewEmptyException();
        }
        equipage = List.copyOf(equipage);
        int maxCapacite = vaisseau.capacitePassagers() + 1;
        if (equipage.size() > maxCapacite) {
            throw new MissionCrewExceedsLimitException(equipage.size(), maxCapacite);
        }
    }
}
