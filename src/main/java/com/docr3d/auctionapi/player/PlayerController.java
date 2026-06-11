package com.docr3d.auctionapi.player;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.docr3d.auctionapi.player.dto.InputPlayerDTO;
import com.docr3d.auctionapi.player.dto.OutputPlayerDTO;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService playerService;

    @GetMapping("/api/v1/player/{id}")
    public ResponseEntity<OutputPlayerDTO> getPlayer(@PathVariable Long id) {
        OutputPlayerDTO outputPlayerDTO = playerService.getPlayerDtoByID(id);
        return ResponseEntity.ok(outputPlayerDTO);
    }

    @PostMapping("/api/v1/player/{id}/deposit")
    public ResponseEntity<Long> depositToPlayer(@PathVariable Long id, @RequestBody @Valid Long value) {
        Long newWallet = playerService.addMoneyToPlayer(id, value);
        return ResponseEntity.ok(newWallet);
    }

        @PostMapping("/api/v1/player/{id}/withdraw")
    public ResponseEntity<Long> withdrawFromPlayer(@PathVariable Long id, @RequestBody @Valid Long value) {
        Long newWallet = playerService.reduceMoneyFromPlayer(id, value);
        return ResponseEntity.ok(newWallet);
    }

    @PostMapping("/api/v1/player/create")
    public ResponseEntity<OutputPlayerDTO> createPlayer(@RequestBody @Valid InputPlayerDTO inputPlayerDTO) {
        OutputPlayerDTO outputPlayerDTO = playerService.createPlayer(inputPlayerDTO);
        return ResponseEntity.ok(outputPlayerDTO);
    }

}
