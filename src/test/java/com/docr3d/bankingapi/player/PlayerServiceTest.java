package com.docr3d.bankingapi.player;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.docr3d.auctionapi.exception.PlayerExistAlreadyException;
import com.docr3d.auctionapi.exception.PlayerNotFoundException;
import com.docr3d.auctionapi.player.Player;
import com.docr3d.auctionapi.player.PlayerRepository;
import com.docr3d.auctionapi.player.PlayerService;
import com.docr3d.auctionapi.player.dto.InputPlayerDTO;
import com.docr3d.auctionapi.player.dto.OutputPlayerDTO;

@ExtendWith(MockitoExtension.class)
class PlayerServiceTest {

    @Mock
    private PlayerRepository playerRepository;

    @InjectMocks
    private PlayerService playerService;

    @Test
    void shouldGetPlayerByIDSuccessfully() {
        Player player = new Player("Player 1", "custom1");
        player.setId(123L);
        player.setWallet(100L);

        when(playerRepository.findById(123L)).thenReturn(Optional.of(player));

        Player result = playerService.getPlayerByID(123L);

        assertNotNull(result);
        assertEquals("Player 1", result.getName());
        assertEquals(100L, result.getWallet());
    }

    @Test
    void shouldThrowExceptionWhenPlayerByIDNotFound() {
        when(playerRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(PlayerNotFoundException.class, () -> playerService.getPlayerByID(999L));
    }

    @Test
    void shouldCreatePlayerSuccessfully() {
        InputPlayerDTO input = new InputPlayerDTO("Nouveau", "customNew");
        Player playerMock = new Player("Nouveau", "customNew");
        playerMock.setId(10L);
        playerMock.setWallet(0L);
        playerMock.setTheAuctions(new ArrayList<>());

        when(playerRepository.findByCustomId("customNew")).thenReturn(Optional.empty());
        when(playerRepository.save(any(Player.class))).thenReturn(playerMock);

        OutputPlayerDTO result = playerService.createPlayer(input);

        assertNotNull(result);
        assertEquals(10L, result.id());
        assertEquals("Nouveau", result.name());
        assertEquals("customNew", result.custom_Id());
        assertEquals(0L, result.wallet());
    }

    @Test
    void shouldThrowExceptionWhenCreatingExistingPlayer() {
        InputPlayerDTO input = new InputPlayerDTO("Nouveau", "customNew");
        Player existing = new Player("Nouveau", "customNew");

        when(playerRepository.findByCustomId("customNew")).thenReturn(Optional.of(existing));

        assertThrows(PlayerExistAlreadyException.class, () -> playerService.createPlayer(input));
    }

    @Test
    void shouldAddMoneyToPlayerCorrectly() {
        Player player = new Player("Player 1", "custom1");
        player.setId(123L);
        player.setWallet(100L);

        when(playerRepository.findById(123L)).thenReturn(Optional.of(player));

        Long newBalance = playerService.addMoneyToPlayer(123L, 50L);

        assertEquals(150L, newBalance);
        assertEquals(150L, player.getWallet());
    }

    @Test
    void shouldReduceMoneyFromPlayerCorrectly() {
        Player player = new Player("Player 1", "custom1");
        player.setId(123L);
        player.setWallet(100L);

        when(playerRepository.findById(123L)).thenReturn(Optional.of(player));

        Long newBalance = playerService.reduceMoneyFromPlayer(123L, 40L);

        assertEquals(60L, newBalance);
        assertEquals(60L, player.getWallet());
    }
}
