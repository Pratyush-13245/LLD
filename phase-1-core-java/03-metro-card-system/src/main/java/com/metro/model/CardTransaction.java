
package com.metro.model;

import com.metro.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class CardTransaction {

    private final String id;
    private final TransactionType type;
    private final BigDecimal amount;
    private final Station fromStation;
    private final Station toStation;
    private final LocalDateTime timestamp;
    private final BigDecimal balanceAfter;

    // Recharge transaction
    private CardTransaction(TransactionType type, BigDecimal amount,
                            Station fromStation, Station toStation,
                            BigDecimal balanceAfter) {
        this.id = UUID.randomUUID().toString();
        this.type = type;
        this.amount = amount;
        this.fromStation = fromStation;
        this.toStation = toStation;
        this.timestamp = LocalDateTime.now();
        this.balanceAfter = balanceAfter;
    }


    // Journey transaction
    public static CardTransaction recharge(BigDecimal amount, BigDecimal balanceAfter) {
        return new CardTransaction(TransactionType.RECHARGE, amount, null, null, balanceAfter);
    }

    // Factory method 2: journey, so stations are mandatory
    public static CardTransaction journey(BigDecimal fare, Station from, Station to,
                                          BigDecimal balanceAfter) {
        return new CardTransaction(TransactionType.JOURNEY, fare, from, to, balanceAfter);
    }

    public String getId() {
        return id;
    }

    public TransactionType getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Station getFromStation() {
        return fromStation;
    }

    public Station getToStation() {
        return toStation;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public BigDecimal getBalanceAfter() {
        return balanceAfter;
    }
}
