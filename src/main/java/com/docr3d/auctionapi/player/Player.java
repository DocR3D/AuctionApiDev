package com.docr3d.auctionapi.player;

import java.util.ArrayList;
import java.util.List;

import com.docr3d.auctionapi.auction.Auction;
import com.docr3d.auctionapi.exception.InsufficientFundsException;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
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
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String customId;
    private Long wallet;
    private String name;
    @OneToMany(mappedBy = "seller")
    private List<Auction> theAuctions = new ArrayList<Auction>();

    public Player(String name, String customId) {
        this.customId = customId;
        this.name = name;
        this.wallet = 0L;
    }

    public void addMoney(Long value) {
        this.wallet = this.wallet + value;
    }

    public void reduceMoney(Long value) {
        if (wallet < value)
            throw new InsufficientFundsException("Not enough money to withdraw");
        else
            wallet = wallet - value;
    }

    public void addAuction(Auction theAuction) {
        this.theAuctions.add(theAuction);
    }
}
