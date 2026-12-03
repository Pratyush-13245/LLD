
package com.metro.model;

import com.metro.enums.CardTypes;

import java.math.BigDecimal;

public class MetroCard {

    private final String id;
    private final String holderName;
    private final String cardNumber;
    private final CardTypes cardType;

    private BigDecimal balance;
    private boolean journeyInProgress;

    public MetroCard(
            String id,
            String holderName,
            String cardNumber,
            BigDecimal initialBalance,
            CardTypes cardType
    ) {
        this.id = id;
        this.holderName = holderName;
        this.cardNumber = cardNumber;
        this.balance = initialBalance;
        this.cardType = cardType;
        this.journeyInProgress = false;
    }

    public String getId() {
        return id;
    }

    public String getHolderName() {
        return holderName;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public CardTypes getCardType() {
        return cardType;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public boolean isJourneyInProgress() {
        return journeyInProgress;
    }

    public void addBalance(BigDecimal amount) {
        this.balance = this.balance.add(amount);
    }

    public void deductFare(BigDecimal fare) {
        this.balance = this.balance.subtract(fare);
    }

    public void startJourney() {
        this.journeyInProgress = true;
    }

    public void completeJourney() {
        this.journeyInProgress = false;
    }
}
