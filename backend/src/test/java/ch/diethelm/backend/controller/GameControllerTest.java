package ch.diethelm.backend.controller;

import ch.diethelm.backend.model.Game;
import ch.diethelm.backend.service.GameService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GameController.class)
class GameControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private GameService gameService;

    @Test
    void sollZweiSpieleLiefernWennListeGefüllt() throws Exception {
        Game silksong = Game.builder().id(1L).title("Silksong")
                .releaseDate(LocalDate.of(2025, 9, 4)).build();
        Game r6 = Game.builder().id(2L).title("Rainbow Six Siege")
                .releaseDate(LocalDate.of(2015, 12, 1)).build();
        List<Game> liste = List.of(silksong, r6);
        when(gameService.getAllGames()).thenReturn(liste);
        mockMvc.perform(get("/api/games"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].title").value("PlaceholderTitel"));
    }

    @Test
    void sollTrefferLiefernWennSucheNachSilksong() throws Exception {
        Game silksong = Game.builder().id(1L).title("Silksong")
                .releaseDate(LocalDate.of(2025, 9, 4)).build();
        when(gameService.searchByTitle("silksong")).thenReturn(List.of(silksong));

        mockMvc.perform(get("/api/games/search").param("title", "silksong"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Silksong"));
    }

    @Test
    void soll404LiefernWennIdUnbekannt() throws Exception {
        long id = 99L;
        when(gameService.getGameById(id))
                .thenThrow(new NoSuchElementException("Spiel mit ID " + id + " nicht gefunden"));

        mockMvc.perform(get("/api/games/" + id))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Spiel mit ID " + id + " nicht gefunden"));
    }
}
