package com.metro.service;

import com.metro.enums.CardTypes;
import com.metro.model.Station;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class FareCalculator {
    private static final BigDecimal BASE_FARE =
            new BigDecimal("10");

    private static final BigDecimal ZONE_CHARGE =
            new BigDecimal("5");

    private static final BigDecimal ONE =
            BigDecimal.ONE;

    public BigDecimal calculateFare( Station fromStation, Station toStation, CardTypes cardType)
    {
        int zoneDiff = Math.abs(fromStation.getZone() -  toStation.getZone());
        BigDecimal zoneFare = ZONE_CHARGE.multiply(
                BigDecimal.valueOf(zoneDiff)
        );

        BigDecimal baseFare = BASE_FARE.add(zoneFare);

        BigDecimal discount = cardType.getDiscount();

        BigDecimal finalFare = baseFare.multiply(
                ONE.subtract(discount)
        );

        return finalFare.setScale(2, RoundingMode.HALF_UP);
    }
}
