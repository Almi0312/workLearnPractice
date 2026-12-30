package org.refactoring_kata.price_calculator;

import java.math.BigDecimal;
import java.util.Arrays;

public final class CouponParser {

    private CouponParser() {
    }

    public static Coupon parse(String raw) {
        if (raw == null || raw.isEmpty()) throw new IllegalArgumentException("Поле должно быть не пустым");
        CouponType couponType = Arrays.stream(CouponType.values())
                .filter(title -> raw.startsWith(title.name()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Известного купона " + raw + " нет"));
        String expAmount = raw.substring(couponType.name().length()).strip();
        if (!expAmount.chars().allMatch(Character::isDigit)) {
            throw new RuntimeException("После слова " + raw + " должен быть исключительно числовой набор");
        }
        return new Coupon(couponType, new BigDecimal(expAmount));
    }
}
