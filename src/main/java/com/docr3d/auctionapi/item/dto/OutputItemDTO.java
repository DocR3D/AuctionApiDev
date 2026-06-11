package com.docr3d.auctionapi.item.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record OutputItemDTO(
        @Positive Long id,
        @NotBlank String name,
        String desc) {
}
