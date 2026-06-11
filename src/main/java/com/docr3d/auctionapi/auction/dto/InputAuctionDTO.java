package com.docr3d.auctionapi.auction.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

public record InputAuctionDTO(@Valid Long itemID,
        @Valid Long sellerID, @Positive int duration) {

}
