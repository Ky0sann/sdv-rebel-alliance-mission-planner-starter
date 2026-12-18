package com.supdevinci.rebelalliancemissionplanner.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = "mission.stockage=memory")
@AutoConfigureMockMvc
public class MissionApiScenarioTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void consulterLeCatalogueAtteindreLaLimitePuisReengagerLeFalcon() throws Exception {
        // Consulter le catalogue des planètes, vaisseaux et personnages pour s'assurer que l'API fonctionne
        mockMvc.perform(get("/api/planetes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nom").isString());

        mockMvc.perform(get("/api/vaisseaux"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nom").isString());

        mockMvc.perform(get("/api/personnages"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nom").isString());

        // Créer une mission avec le Falcon, puis créer d'autres missions pour atteindre la limite de 4 missions simultanées
        String locationFalcon = creerMission(
                "Mission Falcon", 10, "Millennium Falcon", 6, 13, "Chewbacca")
                .andExpect(status().isCreated())
                .andExpect(header().exists(HttpHeaders.LOCATION))
                .andReturn().getResponse().getHeader(HttpHeaders.LOCATION);

        assertNotNull(locationFalcon);

        creerMission("Mission X-wing", 12, "X-wing", 0, 1, "Luke Skywalker")
                .andExpect(status().isCreated());

        creerMission("Mission transport", 17, "Rebel transport", 90, 1, "Luke Skywalker")
                .andExpect(status().isCreated());

        creerMission("Mission Death Star", 9, "Death Star", 843342, 1, "Luke Skywalker")
                .andExpect(status().isCreated());

        // Essayer de créer une cinquième mission avec le Falcon, ce qui devrait échouer car il est déjà engagé dans la première mission
        creerMission("Deuxième mission Falcon", 10, "Millennium Falcon", 6, 13, "Chewbacca")
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail", containsString("4")));

        // Compléter la première mission avec le Falcon, puis créer une nouvelle mission avec le Falcon, ce qui devrait maintenant réussir
        mockMvc.perform(post(locationFalcon + "/complete"))
                .andExpect(status().isNoContent());

        creerMission("Deuxième mission Falcon", 10, "Millennium Falcon", 6, 13, "Chewbacca")
                .andExpect(status().isCreated());
    }

    private ResultActions creerMission(String nomMission, int idVaisseau, String nomVaisseau, int capacite, int idPilote, String nomPilote)
        throws Exception {
        // Construire le corps de la requête JSON pour créer une mission
        String body = """
                {
                  "nom": "%s",
                  "planete": { "id": 1, "nom": "Tatooine" },
                  "vaisseau": { "id": %d, "nom": "%s", "capacitePassagers": %d },
                  "equipage": [{ "id": %d, "nom": "%s" }]
                }
                """.formatted(nomMission, idVaisseau, nomVaisseau, capacite, idPilote, nomPilote);

        // Envoyer la requête POST pour créer la mission et retourner le résultat
        return mockMvc.perform(post("/api/missions")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body));
    }
}
