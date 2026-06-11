package com.docr3d.auctionapi.item;

import org.springframework.stereotype.Service;

import com.docr3d.auctionapi.exception.ItemExistAlreadyException;
import com.docr3d.auctionapi.exception.ItemNotFoundException;
import com.docr3d.auctionapi.item.dto.InputItemDTO;
import com.docr3d.auctionapi.item.dto.OutputItemDTO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;

    public OutputItemDTO createItem(InputItemDTO itemDTO) {
        if (itemRepository.findByName(itemDTO.name()).isPresent()) {
            throw new ItemExistAlreadyException("Item already exists");
        }
        Item saved = itemRepository.save(new Item(itemDTO.name(), itemDTO.desc()));
        return convertToOutputDto(saved);
    }

    private OutputItemDTO convertToOutputDto(Item item) {
        return new OutputItemDTO(
                item.getId(),
                item.getName(),
                item.getDescription());
    }

    public Item getItemByName(String name) {
        return itemRepository.findByName(name).orElseThrow(() -> new ItemNotFoundException("Item not found"));
    }

    public Item getItemByID(Long id) {
        return itemRepository.findById(id).orElseThrow(() -> new ItemNotFoundException("Item not found"));
    }

}
