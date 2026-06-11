package com.docr3d.auctionapi.auction;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AuctionRepository extends JpaRepository<Auction, Long> {

    List<Auction> findByIsActifTrue();

}
