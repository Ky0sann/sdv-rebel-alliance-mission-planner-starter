package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.model.Personnage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

// Fourni par le starter. Les noms (classes, attributs, méthodes, packages) ne sont pas imposés :
// renommez, déplacez, complétez ce dont vous avez besoin.
// Extrait de SWAPI : les identifiants sont ceux de SWAPI.
@Repository
public class PersonnageRepositoryInMemory implements PersonnageRepository {
    private static final Logger LOG = LoggerFactory.getLogger(PersonnageRepositoryInMemory.class);

    private static final List<Personnage> PERSONNAGES = List.of(
            new Personnage(1, "Luke Skywalker"),
            new Personnage(5, "Leia Organa"),
            new Personnage(9, "Biggs Darklighter"),
            new Personnage(13, "Chewbacca"),
            new Personnage(14, "Han Solo"),
            new Personnage(18, "Wedge Antilles"),
            new Personnage(19, "Jek Tono Porkins"),
            new Personnage(25, "Lando Calrissian"),
            new Personnage(31, "Nien Nunb"));

    @Override
    public List<Personnage> findAll() {
        LOG.info("Recherche de tous les personnages. Nombre de personnages trouvés : {}", PERSONNAGES.size());
        return PERSONNAGES;
    }

    @Override
    public Optional<Personnage> findById(int id) {
        LOG.info("Recherche du personnage id={}", id);
        return PERSONNAGES.stream().filter(p -> p.id() == id).findFirst();
    }
}
