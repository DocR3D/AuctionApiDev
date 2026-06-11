package com.docr3d.auctionapi.player;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.docr3d.auctionapi.auction.Auction;
import com.docr3d.auctionapi.exception.PlayerExistAlreadyException;
import com.docr3d.auctionapi.exception.PlayerNotFoundException;
import com.docr3d.auctionapi.player.dto.InputPlayerDTO;
import com.docr3d.auctionapi.player.dto.OutputPlayerDTO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;

    public Player getPlayerByID(Long playerID) {
        return playerRepository.findById(playerID).orElseThrow(() -> new PlayerNotFoundException("Player Not Found"));
    }

    public OutputPlayerDTO getPlayerDtoByID(Long playerID) {
        Player player = getPlayerByID(playerID);
        return convertToOutputDto(player);
    }

    @Transactional
    public Long reduceMoneyFromPlayer(Long playerID, Long value) {
        Player thePlayer = this.getPlayerByID(playerID);
        thePlayer.reduceMoney(value);
        return thePlayer.getWallet();
    }

    @Transactional
    public Long addMoneyToPlayer(Long playerID, Long value) {
        Player thePlayer = this.getPlayerByID(playerID);
        thePlayer.addMoney(value);
        return thePlayer.getWallet();
    }

    public OutputPlayerDTO createPlayer(InputPlayerDTO inputPlayerDTO) {
        if (playerRepository.findByCustomId(inputPlayerDTO.customId()).isPresent()) {
            throw new PlayerExistAlreadyException("Player already exists");
        }
        Player player = new Player(inputPlayerDTO.name(), inputPlayerDTO.customId());
        Player saved = playerRepository.save(player);
        return convertToOutputDto(saved);
    }

    private OutputPlayerDTO convertToOutputDto(Player player) {
        List<Long> auctions = player.getTheAuctions() != null
                ? player.getTheAuctions().stream().map(Auction::getId).toList()
                : List.of();
        return new OutputPlayerDTO(
                player.getId(),
                player.getCustomId(),
                player.getWallet(),
                player.getName(),
                auctions);
    }

}
