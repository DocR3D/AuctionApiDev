package com.docr3d.bankingapi.auction;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.docr3d.auctionapi.auction.Auction;
import com.docr3d.auctionapi.auction.AuctionRepository;
import com.docr3d.auctionapi.auction.AuctionService;
import com.docr3d.auctionapi.auction.dto.InputAuctionDTO;
import com.docr3d.auctionapi.auction.dto.OutputAuctionDTO;
import com.docr3d.auctionapi.bid.Bid;
import com.docr3d.auctionapi.item.Item;
import com.docr3d.auctionapi.item.ItemService;
import com.docr3d.auctionapi.player.Player;
import com.docr3d.auctionapi.player.PlayerService;

@ExtendWith(MockitoExtension.class)
class AuctionServiceTest {

    @Mock
    private AuctionRepository auctionRepository;

    @Mock
    private ItemService itemService;

    @Mock
    private PlayerService playerService;

    @InjectMocks
    private AuctionService auctionService;

    @Test
    void shouldCreateAuctionWithoutSeller() {
        // Arrange
        InputAuctionDTO input = new InputAuctionDTO(1L, null, 30);
        Item item = new Item("Planche de bois", "3 planches de bois");
        item.setId(1L);

        when(itemService.getItemByID(1L)).thenReturn(item);
        when(auctionRepository.save(any(Auction.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        OutputAuctionDTO result = auctionService.createAuction(input);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.theGood());
        assertNull(result.seller());
        assertTrue(result.isActif());
        verify(playerService, never()).getPlayerByID(any());
    }

    @Test
    void shouldCloseAuctionWithoutSeller() {
        // Arrange
        Item item = new Item("Planche de bois", "3 planches de bois");
        item.setId(1L);
        Auction auction = new Auction(item, null, java.time.LocalDateTime.now().plusMinutes(30));
        auction.setId(10L);

        Player bidder = new Player("Acheteur", "buyer1");
        bidder.setId(2L);
        Bid highestBid = new Bid(100L, bidder, auction);
        highestBid.setId(20L);
        auction.getTheBids().add(highestBid);

        when(auctionRepository.findById(10L)).thenReturn(Optional.of(auction));

        // Act
        auctionService.closeAuction(10L);

        // Assert
        assertFalse(auction.getIsActif());
        verify(playerService, never()).addMoneyToPlayer(any(), any());
    }

    @Test
    void shouldGetAllActiveAuctions() {
        // Arrange
        Item item = new Item("Planche de bois", "3 planches de bois");
        item.setId(1L);
        Auction auction1 = new Auction(item, null, java.time.LocalDateTime.now().plusMinutes(30));
        auction1.setId(10L);
        auction1.setIsActif(true);

        Auction auction2 = new Auction(item, null, java.time.LocalDateTime.now().plusMinutes(30));
        auction2.setId(11L);
        auction2.setIsActif(true);

        when(auctionRepository.findByIsActifTrue()).thenReturn(List.of(auction1, auction2));

        // Act
        List<OutputAuctionDTO> result = auctionService.getAllActiveAuctions();

        // Assert
        assertEquals(2, result.size());
        assertEquals(10L, result.get(0).id());
        assertEquals(11L, result.get(1).id());
    }
}
