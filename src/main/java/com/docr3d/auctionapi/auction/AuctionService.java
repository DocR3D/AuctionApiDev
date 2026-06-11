package com.docr3d.auctionapi.auction;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.docr3d.auctionapi.auction.dto.InputAuctionDTO;
import com.docr3d.auctionapi.auction.dto.OutputAuctionDTO;
import com.docr3d.auctionapi.bid.Bid;
import com.docr3d.auctionapi.exception.AuctionAlreadyOverException;
import com.docr3d.auctionapi.exception.AuctionNotFoundException;
import com.docr3d.auctionapi.item.Item;
import com.docr3d.auctionapi.item.ItemService;
import com.docr3d.auctionapi.player.Player;
import com.docr3d.auctionapi.player.PlayerService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuctionService {

    private final AuctionRepository auctionRepository;
    private final ItemService itemService;
    private final PlayerService playerService;

    public Auction getAuctionByID(Long id) {
        Auction theAuction = auctionRepository.findById(id)
                .orElseThrow(() -> new AuctionNotFoundException("Auction not found"));
        return theAuction;
    }

    public OutputAuctionDTO getAuctionDtoByID(Long id) {
        return convertToOutputDto(getAuctionByID(id));
    }

    public OutputAuctionDTO createAuction(InputAuctionDTO auctionDTO) {
        Item theItem = itemService.getItemByID(auctionDTO.itemID());
        Player theSeller = auctionDTO.sellerID() != null ? playerService.getPlayerByID(auctionDTO.sellerID()) : null;
        int duration = auctionDTO.duration();
        Auction theAuction = new Auction(theItem, theSeller, LocalDateTime.now().plusMinutes(duration));
        if (theSeller != null) {
            theSeller.addAuction(theAuction);
        }
        auctionRepository.save(theAuction);
        return convertToOutputDto(theAuction);
    }

    @Transactional
    public void closeAuction(Long auctionId) {
        Auction auction = getAuctionByID(auctionId);
        Optional<Bid> bestBid = auction.getHighestBid();
        if (!auction.getIsActif())
            throw new AuctionAlreadyOverException("The auction is already close");
        if (bestBid.isPresent() && auction.getSeller() != null) {
            Long value = bestBid.get().getOfferValue();
            auction.getSeller().addMoney(value);
        }
        auction.setIsActif(false);
    }

    private OutputAuctionDTO convertToOutputDto(Auction theAuction) {
        List<Long> theBids = theAuction.getTheBids().stream().map(Bid::getId).toList();
        Long sellerId = theAuction.getSeller() != null ? theAuction.getSeller().getId() : null;
        return new OutputAuctionDTO(theAuction.getId(), theAuction.getTheGood().getId(), theBids,
                sellerId, theAuction.getIsActif());
    }

    public List<OutputAuctionDTO> getAllActiveAuctions() {
        return auctionRepository.findByIsActifTrue().stream()
                .map(this::convertToOutputDto).toList();
    }

}
