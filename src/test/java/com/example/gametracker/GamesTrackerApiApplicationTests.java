package com.example.gametracker;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class GamesTrackerApiApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnRootMessage() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("API rodando com sucesso!"));
    }

    @Test
    void shouldCheckApiHealth() throws Exception {
        mockMvc.perform(get("/api/v1/games-tracker/check"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message").value("Game Tracker API is checked and running successfully!"));
    }

    @Test
    void shouldCreateAndListGames() throws Exception {
        String payload = "{\"id\":1,\"name\":\"The Witcher 3\",\"genre\":\"RPG\",\"platform\":\"PC\",\"rating\":4.8,\"status\":\"played\"}";

        mockMvc.perform(post("/api/v1/games-tracker/games")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Game created successfully!: id=1 name='The Witcher 3' genre='RPG' platform='PC' rating=4.8 status='played'"));

        mockMvc.perform(get("/api/v1/games-tracker/games"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.games[0].name").value("The Witcher 3"));
    }
}
