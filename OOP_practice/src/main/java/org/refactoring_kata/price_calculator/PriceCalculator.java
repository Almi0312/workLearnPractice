package org.refactoring_kata.price_calculator;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class PriceCalculator {

    public static final BigDecimal
            TAX = new BigDecimal("0.2"),
            FIX_TOTAL_BY_DELIVERY = new BigDecimal("100"),
            DELIVERY_PRICE = new BigDecimal("10");

    public BigDecimal calculate(Order order) {
        Objects.requireNonNull(order, "Передан null вместо заказа");
        BigDecimal price = order.customerType().discount(order.basePrice());
        price = order.coupon().calculateByCoupon(price);


        /* налог */
        price = price.add(price.multiply(TAX));

        /* доставка */
        if (price.compareTo(FIX_TOTAL_BY_DELIVERY) < 0) {
            price = price.add(DELIVERY_PRICE);
        }

        /* округление */
        price = price.setScale(2, RoundingMode.HALF_UP);

        return price;
    }
}
