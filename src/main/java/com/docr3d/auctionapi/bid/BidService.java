package com.docr3d.auctionapi.bid;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.docr3d.auctionapi.auction.Auction;
import com.docr3d.auctionapi.auction.AuctionService;
import com.docr3d.auctionapi.bid.dto.InputBidDTO;
import com.docr3d.auctionapi.bid.dto.OutputBidDTO;
import com.docr3d.auctionapi.player.Player;
import com.docr3d.auctionapi.player.PlayerService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BidService {

    private final BidRepository bidRepository;
    private final AuctionService auctionService;
    private final PlayerService playerService;

    @Transactional
    public OutputBidDTO createBid(Long auctionId, InputBidDTO inputBid) {
        Auction auction = auctionService.getAuctionByID(auctionId);
        Bid theBid = createBidFromDto(auctionId, inputBid);
        auction.validateNewBid(theBid);
        auction.refundOldBidder();
        playerService.reduceMoneyFromPlayer(inputBid.bidderId(), inputBid.value());
        auction.addBid(theBid);
        return convertToOutputDto(bidRepository.save(theBid));
    }

    private Bid createBidFromDto(Long auctionId, InputBidDTO inputBid) {
        Player bidder = playerService.getPlayerByID(inputBid.bidderId());
        Auction auction = auctionService.getAuctionByID(auctionId);
        return new Bid(inputBid.value(), bidder, auction);
    }

    private OutputBidDTO convertToOutputDto(Bid inputBid) {
        return new OutputBidDTO(inputBid.getId(), inputBid.getTheAuction().getId(), inputBid.getTheBidder().getId(),
                inputBid.getOfferValue());
    }

}