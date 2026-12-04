package com.metro.app;

import com.metro.enums.CardType;
import com.metro.model.CardTransaction;
import com.metro.model.MetroCard;
import com.metro.model.Station;
import com.metro.repository.CardRepository;
import com.metro.repository.StationRepository;
import com.metro.service.FareCalculator;
import com.metro.service.MetroSystem;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        MetroSystem metro = new MetroSystem(
                new CardRepository(), new StationRepository(), new FareCalculator());

        // ---------- 1. Seed stations + issue cards ----------
        section("1. Setup");
        metro.addStation(new Station("S1", "Central", 1));
        metro.addStation(new Station("S2", "Market", 1));
        metro.addStation(new Station("S3", "University", 2));
        metro.addStation(new Station("S4", "Airport", 3));
        metro.addStation(new Station("S5", "Stadium", 3));
        metro.addStation(new Station("S6", "Riverside", 4));
        metro.addStation(new Station("S7", "Depot", 4));

        MetroCard a = metro.issueCard("Aman", CardType.STANDARD, new BigDecimal("200"));
        MetroCard b = metro.issueCard("Bhavna", CardType.STUDENT, new BigDecimal("200"));
        MetroCard c = metro.issueCard("Chirag", CardType.STANDARD, new BigDecimal("100"));
        System.out.println("Issued " + a.getCardNumber() + ", " + b.getCardNumber() + ", " + c.getCardNumber());

        // ---------- 2. Same journey, different card types ----------
        section("2. Zone 1 -> Zone 3 on STANDARD vs STUDENT");
        travel(metro, a, "S1", "S4");   // expect 20.00
        travel(metro, b, "S1", "S4");   // expect 15.00

        // ---------- 3. Double tap-in ----------
        section("3. Double tap-in");
        metro.tapIn(a.getCardNumber(), "S1");
        expectFailure(() -> metro.tapIn(a.getCardNumber(), "S2"));
        metro.tapOut(a.getCardNumber(), "S2");          // finish the open journey cleanly

        // ---------- 4. Tap-out without tap-in ----------
        section("4. Tap-out without tap-in");
        expectFailure(() -> metro.tapOut(b.getCardNumber(), "S3"));

        // ---------- 5. Invalid recharges ----------
        section("5. Invalid recharges");
        expectFailure(() -> metro.recharge(a.getCardNumber(), BigDecimal.ZERO));
        expectFailure(() -> metro.recharge(a.getCardNumber(), new BigDecimal("6000")));

        // ---------- 6. Go negative, then get blocked ----------
        section("6. Balance goes negative, tap-in blocked");
        travel(metro, c, "S1", "S6");   // 25 -> 75
        travel(metro, c, "S1", "S7");   // 25 -> 50
        travel(metro, c, "S1", "S2");   // 10 -> 40
        travel(metro, c, "S1", "S4");   // 20 -> 20
        travel(metro, c, "S1", "S6");   // 25 -> -5   (allowed in at exactly 20)
        expectFailure(() -> metro.tapIn(c.getCardNumber(), "S1"));

        // ---------- 7. Recharge and travel again ----------
        section("7. Recharge unblocks the card");
        metro.recharge(c.getCardNumber(), new BigDecimal("100"));
        System.out.println("Balance after recharge: " + metro.getBalance(c.getCardNumber()));
        travel(metro, c, "S3", "S5");

        // ---------- 8. Histories ----------
        section("8. Histories");
        printHistory(metro, a);
        printHistory(metro, b);
        printHistory(metro, c);

        // bonus: unknown card
        section("Bonus: unknown card");
        expectFailure(() -> metro.getBalance("MC9999"));
    }

    // ---------- helpers ----------

    private static void travel(MetroSystem metro, MetroCard card, String from, String to) {
        metro.tapIn(card.getCardNumber(), from);
        BigDecimal fare = metro.tapOut(card.getCardNumber(), to);
        System.out.printf("%s (%s) %s -> %s | fare %s | balance %s%n",
                card.getCardNumber(), card.getCardType(), from, to, fare,
                metro.getBalance(card.getCardNumber()));
    }

    private static void expectFailure(Runnable action) {
        try {
            action.run();
            System.out.println("❌ Expected a failure, but it succeeded");
        } catch (RuntimeException e) {
            System.out.println("✅ " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    private static void printHistory(MetroSystem metro, MetroCard card) {
        System.out.println("-- " + card.getCardNumber() + " " + card.getHolderName()
                + " (" + card.getCardType() + ")");
        for (CardTransaction t : metro.getHistory(card.getCardNumber())) {
            System.out.println("   " + t);
        }
    }

    private static void section(String title) {
        System.out.println("\n===== " + title + " =====");
    }
}