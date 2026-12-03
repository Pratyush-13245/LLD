
package com.metro.enums;

import java.math.BigDecimal;

public enum CardTypes {

    STANDARD(new BigDecimal("0.00")),
    STUDENT(new BigDecimal("0.25")),
    SENIOR(new BigDecimal("0.50"));

    private final BigDecimal discount;

    CardTypes(BigDecimal discount) {
        this.discount = discount;
    }

    public BigDecimal getDiscount() {
        return discount;
    }
}
