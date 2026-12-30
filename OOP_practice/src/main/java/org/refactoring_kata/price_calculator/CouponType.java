package org.refactoring_kata.price_calculator;

import java.math.BigDecimal;

public enum CouponType {
    PERCENT {
        public BigDecimal applyCoupon(BigDecimal couponValue, BigDecimal price) {
            if (price.signum() <= 0) {
                throw new RuntimeException("Сумма не подходит для купона");
            }
            BigDecimal fullPercentage = new BigDecimal("100");
            return price.multiply(fullPercentage.subtract(couponValue)).divide(fullPercentage);
        }
    }, FIXED {
        @Override
        public BigDecimal applyCoupon(BigDecimal couponValue, BigDecimal price) {
            if (price.signum() <= 0) {
                throw new RuntimeException("Сумма не подходит для купона");
            }
            return price.subtract(couponValue);
        }
    };

    public abstract BigDecimal applyCoupon(BigDecimal couponValue, BigDecimal total);
}
