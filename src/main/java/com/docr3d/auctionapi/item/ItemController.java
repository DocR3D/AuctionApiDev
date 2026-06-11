package com.docr3d.auctionapi.item;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.docr3d.auctionapi.item.dto.InputItemDTO;
import com.docr3d.auctionapi.item.dto.OutputItemDTO;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping("/api/v1/item/create")
    public ResponseEntity<OutputItemDTO> createItem(@RequestBody @Valid InputItemDTO itemDTO) {
        OutputItemDTO outputItem = itemService.createItem(itemDTO);
        return ResponseEntity.ok(outputItem);
    }

}
