package com.docr3d.bankingapi.bid;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.docr3d.auctionapi.auction.Auction;
import com.docr3d.auctionapi.auction.AuctionService;
import com.docr3d.auctionapi.bid.Bid;
import com.docr3d.auctionapi.bid.BidRepository;
import com.docr3d.auctionapi.bid.BidService;
import com.docr3d.auctionapi.bid.dto.InputBidDTO;
import com.docr3d.auctionapi.bid.dto.OutputBidDTO;
import com.docr3d.auctionapi.item.Item;
import com.docr3d.auctionapi.player.Player;
import com.docr3d.auctionapi.player.PlayerService;

@ExtendWith(MockitoExtension.class)
class BidServiceTest {

    @Mock
    private BidRepository bidRepository;

    @Mock
    private AuctionService auctionService;

    @Mock
    private PlayerService playerService;

    @InjectMocks
    private BidService bidService;

    @Test
    void shouldCreateBidSuccessfully() {
        // Arrange
        InputBidDTO input = new InputBidDTO(2L, 100L);

        Item item = new Item("Objet test", "Description test");
        Player seller = new Player("Vendeur", "seller1");
        Auction auction = new Auction(item, seller, java.time.LocalDateTime.now().plusMinutes(30));
        auction.setId(1L);
        auction.setTheBids(new ArrayList<>());

        Player bidder = new Player("Acheteur", "bidder1");
        bidder.setId(2L);
        bidder.setWallet(200L);

        Bid expectedBid = new Bid(100L, bidder, auction);
        expectedBid.setId(10L);

        when(auctionService.getAuctionByID(1L)).thenReturn(auction);
        when(playerService.getPlayerByID(2L)).thenReturn(bidder);
        when(bidRepository.save(any(Bid.class))).thenReturn(expectedBid);

        // Act
        OutputBidDTO result = bidService.createBid(1L, input);

        // Assert
        assertNotNull(result);
        assertEquals(10L, result.bidId());
        assertEquals(1L, result.auctionID());
        assertEquals(2L, result.bidderId());
        assertEquals(100L, result.value());

        verify(playerService).reduceMoneyFromPlayer(2L, 100L);
    }
}
