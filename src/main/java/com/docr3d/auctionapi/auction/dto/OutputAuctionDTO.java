package com.docr3d.auctionapi.auction.dto;

import java.util.List;

public record OutputAuctionDTO(long id,
        Long theGood,
        List<Long> theBids,
        Long seller,
        Boolean isActif) {

}
