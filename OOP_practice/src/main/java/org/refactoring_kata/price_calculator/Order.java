package org.refactoring_kata.price_calculator;

import java.math.BigDecimal;

public record Order(
        BigDecimal basePrice,
        CustomerType customerType,
        Coupon coupon
) {
}
