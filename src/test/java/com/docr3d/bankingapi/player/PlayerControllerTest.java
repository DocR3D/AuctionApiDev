package com.docr3d.bankingapi.player;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.docr3d.auctionapi.AuctionapiApplication;
import com.docr3d.auctionapi.exception.PlayerNotFoundException;
import com.docr3d.auctionapi.player.PlayerController;
import com.docr3d.auctionapi.player.PlayerService;
import com.docr3d.auctionapi.player.dto.InputPlayerDTO;
import com.docr3d.auctionapi.player.dto.OutputPlayerDTO;
import tools.jackson.databind.ObjectMapper;

@WebMvcTest(PlayerController.class)
@ContextConfiguration(classes = AuctionapiApplication.class)
class PlayerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PlayerService playerService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturnPlayerSuccessfully() throws Exception {
        OutputPlayerDTO output = new OutputPlayerDTO(123L, "custom123", 100L, "Test Player", List.of());
        when(playerService.getPlayerDtoByID(123L)).thenReturn(output);

        mockMvc.perform(get("/api/v1/player/123"))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(output)));
    }

    @Test
    void shouldReturnNotFoundWhenPlayerDoesNotExist() throws Exception {
        when(playerService.getPlayerDtoByID(999L)).thenThrow(new PlayerNotFoundException("Player Not Found"));

        mockMvc.perform(get("/api/v1/player/999"))
                .andExpect(status().isNotFound())
                .andExpect(content().string("Player Not Found"));
    }

    @Test
    void shouldCreatePlayerSuccessfully() throws Exception {
        InputPlayerDTO input = new InputPlayerDTO("New Player", "new_custom_id");
        OutputPlayerDTO output = new OutputPlayerDTO(1L, "new_custom_id", 0L, "New Player", List.of());

        when(playerService.createPlayer(any(InputPlayerDTO.class))).thenReturn(output);

        mockMvc.perform(post("/api/v1/player/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(output)));
    }

    @Test
    void shouldReturnBadRequestWhenNameIsBlank() throws Exception {
        InputPlayerDTO invalidInput = new InputPlayerDTO("", "custom_id");

        mockMvc.perform(post("/api/v1/player/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidInput)))
                .andExpect(status().isBadRequest());
    }
}
