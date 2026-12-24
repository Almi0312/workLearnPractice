package org.refactoring_kata.order;

public record Order(
            String customerName,
            double price,
            int quantity,
            boolean isPaid
    ) {
    }