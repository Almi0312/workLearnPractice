package org.refactoring_kata.price_calculator;

import java.math.BigDecimal;

public enum CustomerType {
    PREMIUM {
        @Override
        public BigDecimal discount(BigDecimal price) {
            if (price.signum() <= 0) {
                throw new RuntimeException("Сумма не подходит расчета скидки");
            }
            return price.multiply(new BigDecimal("0.9"));
        }
    }, DEFAULT {
        @Override
        public BigDecimal discount(BigDecimal price) {
            if (price.signum() <= 0) {
                throw new RuntimeException("Сумма не подходит расчета скидки");
            }
            return price;
        }
    };

    public abstract BigDecimal discount(BigDecimal price);
}
