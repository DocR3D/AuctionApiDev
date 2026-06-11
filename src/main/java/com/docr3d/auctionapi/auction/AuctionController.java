package com.docr3d.auctionapi.auction;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.docr3d.auctionapi.auction.dto.InputAuctionDTO;
import com.docr3d.auctionapi.auction.dto.OutputAuctionDTO;

import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@Validated
public class AuctionController {

    private final AuctionService auctionService;

    @GetMapping("/api/v1/auctions/{id}/")
    public ResponseEntity<OutputAuctionDTO> getAuction(@PathVariable @Positive Long id) {
        return ResponseEntity.ok(auctionService.getAuctionDtoByID(id));
    }

    @PostMapping("/api/v1/auctions/create")
    public ResponseEntity<OutputAuctionDTO> createAuction(@RequestBody InputAuctionDTO auctionDTO) {
        OutputAuctionDTO output = auctionService.createAuction(auctionDTO);
        return ResponseEntity.ok(output);
    }

    @GetMapping("/api/v1/auctions/{id}/close")
    public HttpStatus closeAuction(@PathVariable @Positive Long id) {
        auctionService.closeAuction(id);
        return HttpStatus.OK;
    }

    @GetMapping("/api/v1/auctions/active")
    public ResponseEntity<List<OutputAuctionDTO>> getAllActivesAuctions() {
        return ResponseEntity.ok(auctionService.getAllActiveAuctions());
    }

}
