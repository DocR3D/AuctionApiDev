package com.docr3d.bankingapi.item;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.docr3d.auctionapi.AuctionapiApplication;
import com.docr3d.auctionapi.item.ItemController;
import com.docr3d.auctionapi.item.ItemService;
import com.docr3d.auctionapi.item.dto.InputItemDTO;
import com.docr3d.auctionapi.item.dto.OutputItemDTO;
import tools.jackson.databind.ObjectMapper;

@WebMvcTest(ItemController.class)
@ContextConfiguration(classes = AuctionapiApplication.class)
class ItemControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ItemService itemService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateItemSuccessfully() throws Exception {
        InputItemDTO input = new InputItemDTO("Item A", "Super objet");
        OutputItemDTO output = new OutputItemDTO(1L, "Item A", "Super objet");

        when(itemService.createItem(any(InputItemDTO.class))).thenReturn(output);

        mockMvc.perform(post("/api/v1/item/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(input)))
                .andExpect(status().isOk())
                .andExpect(content().json(objectMapper.writeValueAsString(output)));
    }

    @Test
    void shouldReturnBadRequestWhenItemNameIsBlank() throws Exception {
        InputItemDTO invalidInput = new InputItemDTO("", "Super objet");

        mockMvc.perform(post("/api/v1/item/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidInput)))
                .andExpect(status().isBadRequest());
    }
}
