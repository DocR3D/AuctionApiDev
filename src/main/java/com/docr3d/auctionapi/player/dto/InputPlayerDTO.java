package com.docr3d.auctionapi.player.dto;

import jakarta.validation.constraints.NotBlank;

public record InputPlayerDTO(
        @NotBlank String name,
        @NotBlank String customId) {
}
