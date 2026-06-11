package com.docr3d.auctionapi.bid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.docr3d.auctionapi.bid.dto.InputBidDTO;
import com.docr3d.auctionapi.bid.dto.OutputBidDTO;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
public class BidController {

    private final BidService bidService;

    @PostMapping("/api/v1/auctions/{id}/createBid")
    public ResponseEntity<OutputBidDTO> createBid(@PathVariable Long id, @RequestBody @Valid InputBidDTO inputBid) {
        return ResponseEntity.ok(bidService.createBid(id, inputBid));
    }
}
