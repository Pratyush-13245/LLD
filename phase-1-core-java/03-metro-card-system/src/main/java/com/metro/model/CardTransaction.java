
package com.metro.model;

import com.metro.enums.TransactionTypes;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CardTransaction {

    private final String id;
    private final TransactionTypes type;
    private final BigDecimal amount;
    private final Station fromStation;
    private final Station toStation;
    private final LocalDateTime timestamp;
    private final BigDecimal balanceAfter;

    // Recharge transaction
    public CardTransaction(
            String id,
            TransactionTypes type,
            BigDecimal amount,
            LocalDateTime timestamp,
            BigDecimal balanceAfter
    ) {
        this(id, type, amount, null, null, timestamp, balanceAfter);
    }

    // Journey transaction
    public CardTransaction(
            String id,
            TransactionTypes type,
            BigDecimal amount,
            Station fromStation,
            Station toStation,
            LocalDateTime timestamp,
            BigDecimal balanceAfter
    ) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.fromStation = fromStation;
        this.toStation = toStation;
        this.timestamp = timestamp;
        this.balanceAfter = balanceAfter;
    }

    public String getId() {
        return id;
    }

    public TransactionTypes getType() {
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
