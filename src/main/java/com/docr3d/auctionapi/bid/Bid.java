package com.docr3d.auctionapi.bid;

import java.time.Instant;

import com.docr3d.auctionapi.auction.Auction;
import com.docr3d.auctionapi.player.Player;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Bid {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Auction theAuction;
    @ManyToOne
    private Player theBidder;
    private long offerValue;
    private Instant dateOfOffer;

    public Bid(long offerValue, Player theBidder, Auction theAuction) {
        this.offerValue = offerValue;
        this.dateOfOffer = Instant.now();
        this.theBidder = theBidder;
        this.theAuction = theAuction;
    }
}
