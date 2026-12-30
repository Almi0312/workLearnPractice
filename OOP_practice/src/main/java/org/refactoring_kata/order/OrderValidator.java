package org.refactoring_kata.order;

public class OrderValidator {

        public boolean isValid(Order order) {
            return order.customerName() != null
                    && !order.customerName().isEmpty()
                    && order.price() > 0
                    && order.quantity() > 0;
        }
    }