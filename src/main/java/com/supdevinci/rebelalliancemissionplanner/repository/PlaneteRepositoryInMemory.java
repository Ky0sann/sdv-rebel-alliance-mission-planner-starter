package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.service.MissionService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

// Fourni par le starter. Les noms (classes, attributs, méthodes, packages) ne sont pas imposés :
// renommez, déplacez, complétez ce dont vous avez besoin.
// Extrait de SWAPI : les identifiants sont ceux de SWAPI.
@Repository
public class PlaneteRepositoryInMemory implements PlaneteRepository {
    private static final Logger LOG = LoggerFactory.getLogger(PlaneteRepositoryInMemory.class);

    private static final List<Planete> PLANETES = List.of(
            new Planete(1, "Tatooine"),
            new Planete(2, "Alderaan"),
            new Planete(3, "Yavin IV"),
            new Planete(4, "Hoth"));

    @Override
    public List<Planete> findAll() {
        return PLANETES;
    }

    @Override
    public Optional<Planete> findById(int id) {
        LOG.info("Recherche de la planète id={}", id);
        return PLANETES.stream().filter(p -> p.id() == id).findFirst();
    }
}
