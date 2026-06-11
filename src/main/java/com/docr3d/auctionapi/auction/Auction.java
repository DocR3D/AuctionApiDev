package com.docr3d.auctionapi.auction;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import com.docr3d.auctionapi.bid.Bid;
import com.docr3d.auctionapi.exception.InvalidBidException;
import com.docr3d.auctionapi.item.Item;
import com.docr3d.auctionapi.player.Player;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Auction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @OneToOne
    private Item theGood;
    private LocalDateTime endTime;
    @OneToMany(mappedBy = "theAuction")
    private List<Bid> theBids = new ArrayList<Bid>();
    @ManyToOne
    private Player seller;

    private Boolean isActif = true;

    public Auction(Item theGood, Player seller, LocalDateTime endTime) {
        this.theGood = theGood;
        this.seller = seller;
        this.endTime = endTime;
    }

    public double getCurrentPrice() {
        if (this.theBids == null) {
            return 0;
        } else {
            return this.theBids.stream()
                    .mapToDouble(Bid::getOfferValue)
                    .max()
                    .orElse(0);
        }
    }

    public void validateNewBid(Bid theBid) {
        if (!this.isActif || LocalDateTime.now().isAfter(this.endTime)) {
            // Optionnel : tu peux garder une exception d'état ou utiliser
            // InvalidBidException
            throw new InvalidBidException("The auction is already closed");
        }

        if (theBid.getOfferValue() < this.getCurrentPrice()) {
            throw new InvalidBidException("Value is too low");
        }

        if (this.getSeller() != null && theBid.getTheBidder().equals(this.getSeller())) {
            throw new InvalidBidException("The bidder cannot be the owner of the auction");
        }
    }

    public Optional<Bid> getHighestBid() {
        if (this.getTheBids().isEmpty())
            return Optional.empty();
        else
            return this.theBids.stream()
                    .max(Comparator.comparing(Bid::getOfferValue));
    }

    public void refundOldBidder() {
        Optional<Bid> highestBid = getHighestBid();
        if (highestBid.isPresent()) {
            Player playerToRefund = highestBid.get().getTheBidder();
            Long amountToRefund = highestBid.get().getOfferValue();
            playerToRefund.addMoney(amountToRefund);
        }
    }

    public void addBid(Bid theBid) {
        this.theBids.add(theBid);
    }

}
