package com.metro.model;

import com.metro.enums.CardType;
import com.metro.exceptions.InvalidTapException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MetroCard {

    private final String cardNumber;
    private final String holderName;
    private final CardType cardType;
    private final List<CardTransaction> history = new ArrayList<>();

    private BigDecimal balance = BigDecimal.ZERO;
    private Station tapInStation;              // null = not in a journey

    public MetroCard(String cardNumber, String holderName, CardType cardType) {
        this.cardNumber = cardNumber;
        this.holderName = holderName;
        this.cardType = cardType;
    }

    // ---------- money: each change updates the balance AND records history ----------

    public void recharge(BigDecimal amount) {
        balance = balance.add(amount);
        history.add(CardTransaction.recharge(amount, balance));
    }

    public void chargeFare(BigDecimal fare, Station from, Station to) {
        balance = balance.subtract(fare);      // can go negative, by design
        history.add(CardTransaction.journey(fare, from, to, balance));
    }

    // ---------- journey state: the card rejects invalid taps itself ----------

    public void tapIn(Station station) {
        if (isInJourney()) {
            throw new InvalidTapException(
                    "Card " + cardNumber + " already tapped in at " + tapInStation.getName());
        }
        this.tapInStation = station;
    }

    /** Ends the journey and returns where it started, so the fare can be calculated. */
    public Station tapOut() {
        if (!isInJourney()) {
            throw new InvalidTapException("Card " + cardNumber + " has no active journey");
        }
        Station from = tapInStation;
        tapInStation = null;
        return from;
    }

    public boolean isInJourney() {
        return tapInStation != null;
    }

    // ---------- read-only getters ----------

    public String getCardNumber() { return cardNumber; }
    public String getHolderName() { return holderName; }
    public CardType getCardType() { return cardType; }
    public BigDecimal getBalance() { return balance; }

    public List<CardTransaction> getHistory() {
        return Collections.unmodifiableList(history);
    }
}