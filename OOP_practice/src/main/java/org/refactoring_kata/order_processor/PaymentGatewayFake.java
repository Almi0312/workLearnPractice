package org.refactoring_kata.order_processor;

import java.math.BigDecimal;

public class PaymentGatewayFake implements PaymentGateway {


    @Override
    public boolean charge(String customerId, BigDecimal amount) {
        return true;
    }

    @Override
    public void refund(String customerId, BigDecimal amount) {

    }
}
