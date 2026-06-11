package com.docr3d.bankingapi;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.docr3d.auctionapi.AuctionapiApplication;

@SpringBootTest(classes = AuctionapiApplication.class)
class AuctionapiApplicationTests {

	@Autowired
	private com.docr3d.auctionapi.auction.AuctionService auctionService;
	@Autowired
	private com.docr3d.auctionapi.player.PlayerRepository playerRepository;
	@Autowired
	private com.docr3d.auctionapi.item.ItemRepository itemRepository;
	@Autowired
	private com.docr3d.auctionapi.auction.AuctionRepository auctionRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void shouldThrowExceptionWhenClosingAlreadyClosedAuction() {
		// Arrange
		com.docr3d.auctionapi.player.Player seller = playerRepository
				.save(new com.docr3d.auctionapi.player.Player("Seller", "seller1"));
		com.docr3d.auctionapi.item.Item item = itemRepository.save(new com.docr3d.auctionapi.item.Item("Item", "Desc"));
		com.docr3d.auctionapi.auction.Auction auction = auctionRepository
				.save(new com.docr3d.auctionapi.auction.Auction(item, seller, java.time.LocalDateTime.now().plusMinutes(30)));

		// Act
		auctionService.closeAuction(auction.getId()); // La première fois, ferme l'enchère

		// Assert
		// La deuxième fois, cela doit jeter une exception car elle est déjà fermée
		assertThrows(com.docr3d.auctionapi.exception.AuctionAlreadyOverException.class, () -> {
			auctionService.closeAuction(auction.getId());
		});
	}

}
