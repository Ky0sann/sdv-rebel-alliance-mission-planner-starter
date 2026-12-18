package com.supdevinci.rebelalliancemissionplanner.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

// Fourni par le starter. Les noms (classes, attributs, méthodes, packages) ne sont pas imposés :
// renommez, déplacez, complétez ce dont vous avez besoin.
// Extrait de SWAPI : les identifiants sont ceux de SWAPI.
@Repository
@ConditionalOnProperty(name = "vaisseaux.source", havingValue = "memory")
public class VaisseauRepositoryInMemory implements VaisseauRepository {

    private static final Logger LOG = LoggerFactory.getLogger(VaisseauRepositoryInMemory.class);
    private static final List<Vaisseau> VAISSEAUX = List.of(
            new Vaisseau(10, "Millennium Falcon", 6, Optional.of(new ArrayList<>(){{
                add(13);
                add(14);
                add(25);
                add(31);
            }})),
            new Vaisseau(12, "X-wing", 0, Optional.of(new ArrayList<>(){{
                add(1);
                add(9);
                add(18);
                add(19);
            }})),
            new Vaisseau(17, "Rebel transport", 90, Optional.ofNullable(null)),
            new Vaisseau(9, "Death Star", 843342, Optional.ofNullable(null)));

    @Override
    public List<Vaisseau> findAll() {
        LOG.info("Recherche de tous les vaisseaux. Nombre de vaisseaux trouvés : {}", VAISSEAUX.size());
        return VAISSEAUX;
    }

    @Override
    public Optional<Vaisseau> findById(int id) {
        LOG.info("Recherche du vaisseau id={}", id);
        return VAISSEAUX.stream().filter(v -> v.id() == id).findFirst();
    }
}
