package com.docr3d.auctionapi.bid.dto;

public record OutputBidDTO(
        Long bidId,
        Long auctionID,
        Long bidderId,
        Long value) {

}
