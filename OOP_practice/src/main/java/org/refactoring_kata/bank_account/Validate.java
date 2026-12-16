package org.refactoring_kata.bank_account;

import java.math.BigDecimal;

public class Validate {

    public static void requirePositive(BigDecimal amountBD) {
        if (amountBD != null && amountBD.signum() <= 0) {
            throw new IllegalArgumentException("Сумма списания должна быть больше 0");
        }
    }
}
