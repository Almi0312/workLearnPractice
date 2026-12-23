package org.refactoring_kata.price_calculator;

import java.math.BigDecimal;

public record Coupon(
        CouponType couponType,
        BigDecimal numberValue
) {

    public CouponType getCouponType() {
        return couponType;
    }

    public BigDecimal calculateByCoupon(BigDecimal total) {
        return couponType.applyCoupon(numberValue, total);
    }
}
