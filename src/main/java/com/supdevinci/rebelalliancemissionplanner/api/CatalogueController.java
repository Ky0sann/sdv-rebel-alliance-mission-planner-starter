package com.supdevinci.rebelalliancemissionplanner.api;

import com.supdevinci.rebelalliancemissionplanner.DTO.PersonnageDTO;
import com.supdevinci.rebelalliancemissionplanner.DTO.PlaneteDTO;
import com.supdevinci.rebelalliancemissionplanner.DTO.VaisseauDTO;
import com.supdevinci.rebelalliancemissionplanner.repository.PersonnageRepository;
import com.supdevinci.rebelalliancemissionplanner.repository.PlaneteRepository;
import com.supdevinci.rebelalliancemissionplanner.repository.VaisseauRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CatalogueController {
    private final PlaneteRepository planetes;
    private final VaisseauRepository vaisseaux;
    private final PersonnageRepository personnages;

    public CatalogueController(PlaneteRepository planetes, VaisseauRepository vaisseaux, PersonnageRepository personnages) {
        this.planetes = planetes;
        this.vaisseaux = vaisseaux;
        this.personnages = personnages;
    }

    @GetMapping("/planetes")
    public List<PlaneteDTO> getPlanetes() {
        return planetes.findAll().stream()
                .map(PlaneteDTO::from)
                .toList();
    }

    @GetMapping("/vaisseaux")
    public List<VaisseauDTO> getVaisseaux() {
        return vaisseaux.findAll().stream()
                .map(VaisseauDTO::from)
                .toList();
    }

    @GetMapping("/personnages")
    public List<PersonnageDTO> getPersonnages() {
        return personnages.findAll().stream()
                .map(PersonnageDTO::from)
                .toList();
    }
}
