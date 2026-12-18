package com.supdevinci.rebelalliancemissionplanner.api;

import com.supdevinci.rebelalliancemissionplanner.exception.MissionAlreadyCompletedException;
import com.supdevinci.rebelalliancemissionplanner.service.MissionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.doThrow;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(MissionController.class)
public class MissionControllerTest {
    @Autowired
    MockMvc mockMvc;
    @MockitoBean
    MissionService missionService;

    @Test
    void renvoyer409QuandLaMissionEstDejaTerminee() throws Exception {
        // Given
        var erreur = new MissionAlreadyCompletedException();
        doThrow(erreur).when(missionService).completeMission(1);
        // When
        mockMvc.perform(post("/api/missions/1/complete"))
                // Then
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail").value(erreur.getMessage()));
    }
}
