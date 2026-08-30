package com.banking.banking_app.services;

import com.banking.banking_app.models.CardBanking;
import com.banking.banking_app.repository.CardRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CardService {

    private final CardRepo cardRepo;

    public CardService(CardRepo cardRepo) {
        this.cardRepo = cardRepo;
    }

    public List<CardBanking> getAllCards() {
        return cardRepo.findAll();
    }

    public CardBanking getCardById(Long id) {
        return cardRepo.findById(id)
                .orElse(null);
    }

    public List<CardBanking> getCardsByAccountId(Long accountId) {
        return cardRepo.findByAccountBankingId(accountId);
    }

    public CardBanking createCard(CardBanking cardBanking) {
        return cardRepo.save(cardBanking);
    }

    public CardBanking updateCard(Long id, CardBanking cardDetails) {
        CardBanking card = getCardById(id);
        card.setIsActive(cardDetails.getIsActive());
        card.setCeilingDay(cardDetails.getCeilingDay());
        return cardRepo.save(card);
    }

    public void deleteCard(Long id) {
        cardRepo.deleteById(id);
    }

    public List<CardBanking> searchCards(String keyword) {

        return cardRepo.searchCards(keyword);
    }
    public void deleteCardsOfAccount(Long id){
        cardRepo.deleteAllInBatch(getCardsByAccountId(id));
    }
}