package com.docr3d.auctionapi.player.dto;

import java.util.List;

public record OutputPlayerDTO(
        Long id,
        String custom_Id,
        Long wallet,
        String name,
        List<Long> theAuctions) {
}
