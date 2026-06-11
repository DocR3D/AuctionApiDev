package com.docr3d.auctionapi.item.dto;

import jakarta.validation.constraints.NotBlank;

public record InputItemDTO(
                @NotBlank String name,
                String desc) {
}
