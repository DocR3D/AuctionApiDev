package com.docr3d.bankingapi.player;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.docr3d.auctionapi.exception.InsufficientFundsException;
import com.docr3d.auctionapi.player.Player;

class PlayerTest {
    @Test
    void shouldWithdrawMoneySuccessfully() {
        Player player = new Player("aaa", "aaabbb");
        player.addMoney(100L);
        player.reduceMoney(40L);
        assertEquals(60L, player.getWallet(), "Le solde restant devrait être de 60€");
    }

    @Test
    void shouldThrowExceptionWhenBalanceIsInsufficient() {
        Player player = new Player("aaa", "aaabbb");
        player.setWallet(50L);
        assertThrows(InsufficientFundsException.class, () -> {
            player.reduceMoney(60L);
        });
    }
}
