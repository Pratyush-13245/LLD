package com.metro.service;

import com.metro.enums.CardType;
import com.metro.exceptions.*;
import com.metro.model.CardTransaction;
import com.metro.model.MetroCard;
import com.metro.model.Station;
import com.metro.repository.CardRepository;
import com.metro.repository.StationRepository;

import java.math.BigDecimal;
import java.util.List;

public class MetroSystem {

    private static final BigDecimal MIN_INITIAL_LOAD = new BigDecimal("100");
    private static final BigDecimal MIN_TAP_IN_BALANCE = new BigDecimal("20");
    private static final BigDecimal MAX_RECHARGE = new BigDecimal("5000");

    private final CardRepository cardRepository;
    private final StationRepository stationRepository;
    private final FareCalculator fareCalculator;
    private int cardCounter = 0;

    // dependencies come in through the constructor (you'll see this again as DIP on Day 6)
    public MetroSystem(CardRepository cardRepository,
                       StationRepository stationRepository,
                       FareCalculator fareCalculator) {
        this.cardRepository = cardRepository;
        this.stationRepository = stationRepository;
        this.fareCalculator = fareCalculator;
    }

    public void addStation(Station station) {
        stationRepository.save(station);
    }

    public MetroCard issueCard(String holderName, CardType type, BigDecimal initialLoad) {
        if (initialLoad == null || initialLoad.compareTo(MIN_INITIAL_LOAD) < 0) {
            throw new InvalidAmountException("Initial load must be at least ₹" + MIN_INITIAL_LOAD);
        }
        String cardNumber = "MC" + String.format("%04d", ++cardCounter);   // MC0001, MC0002...
        MetroCard card = new MetroCard(cardNumber, holderName, type);
        card.recharge(initialLoad);              // initial load is recorded in history
        cardRepository.saveCard(card);
        return card;
    }

    public void recharge(String cardNumber, BigDecimal amount) {
        validateRechargeAmount(amount);
        findCard(cardNumber).recharge(amount);
    }

    public void tapIn(String cardNumber, String stationId) {
        MetroCard card = findCard(cardNumber);
        Station station = findStation(stationId);
        if (card.getBalance().compareTo(MIN_TAP_IN_BALANCE) < 0) {
            throw new InsufficientBalanceException(
                    "Card " + cardNumber + " balance ₹" + card.getBalance()
                            + " is below the ₹" + MIN_TAP_IN_BALANCE + " needed to tap in");
        }
        card.tapIn(station);                     // card itself rejects a double tap-in
    }

    public BigDecimal tapOut(String cardNumber, String stationId) {
        MetroCard card = findCard(cardNumber);
        Station to = findStation(stationId);     // look up BEFORE changing card state
        Station from = card.tapOut();            // card itself rejects tap-out without tap-in
        BigDecimal fare = fareCalculator.calculateFare(from, to, card.getCardType());
        card.chargeFare(fare, from, to);
        return fare;
    }

    public BigDecimal getBalance(String cardNumber) {
        return findCard(cardNumber).getBalance();
    }

    public List<CardTransaction> getHistory(String cardNumber) {
        return findCard(cardNumber).getHistory();
    }

    // ---------- private helpers ----------

    private void validateRechargeAmount(BigDecimal amount) {
        if (amount == null
                || amount.compareTo(BigDecimal.ZERO) <= 0
                || amount.compareTo(MAX_RECHARGE) > 0) {
            throw new InvalidAmountException("Recharge must be > ₹0 and ≤ ₹" + MAX_RECHARGE);
        }
    }

    private MetroCard findCard(String cardNumber) {
        return cardRepository.findByCardNumber(cardNumber)
                .orElseThrow(() -> new CardNotFoundException("Card not found: " + cardNumber));
    }

    private Station findStation(String stationId) {
        return stationRepository.findById(stationId)
                .orElseThrow(() -> new StationNotFoundException("Station not found: " + stationId));
    }
}