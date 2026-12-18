package org.refactoring_kata.shopping_cart;

import java.math.BigDecimal;

public enum ClientType {
    REGULAR(new BigDecimal("1.0")),
    PREMIUM(new BigDecimal("0.9"));

    private final BigDecimal discountProcent;

    ClientType(BigDecimal discountProcent) {
        this.discountProcent = discountProcent;
    }

    public BigDecimal discountCalculation(BigDecimal total) {
        return total.multiply(discountProcent);
    }
}
