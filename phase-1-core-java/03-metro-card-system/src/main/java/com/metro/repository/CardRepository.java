package com.metro.repository;

import com.metro.model.MetroCard;

import java.util.HashMap;
import java.util.Map;

public class CardRepository {

    private final Map<String, MetroCard> cards = new HashMap<>();

    public void saveCard(MetroCard card) {
        cards.put(card.getCardNumber(), card);
    }
    public MetroCard findByCardNumber(String cardNumber) {
        return cards.get(cardNumber);
    }

    public boolean existsByCardNumber(String cardNumber) {
        return cards.containsKey(cardNumber);
    }
}
