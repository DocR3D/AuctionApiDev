package com.docr3d.auctionapi.bid.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

public record InputBidDTO(
                @Valid @Positive Long bidderId,
                @Valid @Positive Long value) {

}
