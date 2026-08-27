package com.banking.banking_app.controller;

import com.banking.banking_app.models.CardBanking;
import com.banking.banking_app.services.CardService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

//@CrossOrigin(origins = "http://localhost:3000/")
@RestController
@RequestMapping("/api/v1/cards")
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @GetMapping
    public ResponseEntity<List<CardBanking>> getAllCards() {
        return ResponseEntity.ok(cardService.getAllCards());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CardBanking> getCardById(@PathVariable Long id) {
        return ResponseEntity.ok(cardService.getCardById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<CardBanking>> searchCards(@RequestParam String keyword) {
        return ResponseEntity.ok(cardService.searchCards(keyword));
    }

    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<CardBanking>> getCardsByAccountId(@PathVariable Long accountId) {
        return ResponseEntity.ok(cardService.getCardsByAccountId(accountId));
    }

    @PostMapping
    public ResponseEntity<?> createCard(@RequestBody CardBanking cardBanking) {
        return new ResponseEntity<>(cardService.createCard(cardBanking), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CardBanking> updateCard(@PathVariable Long id, @RequestBody CardBanking cardBanking) {
        return ResponseEntity.ok(cardService.updateCard(id, cardBanking));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCard(@PathVariable Long id) {
        cardService.deleteCard(id);
        return ResponseEntity.noContent().build();
    }
}
