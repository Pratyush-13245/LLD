
package com.metro.enums;

import java.math.BigDecimal;

public enum CardType {

    STANDARD(new BigDecimal("0.00")),
    STUDENT(new BigDecimal("0.25")),
    SENIOR(new BigDecimal("0.50"));

    private final BigDecimal discount;

    CardType(BigDecimal discount) {
        this.discount = discount;
    }

    public BigDecimal getDiscount() {
        return discount;
    }
}
