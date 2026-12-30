package org.refactoring_kata.order_processor;

public record OrderItem(
        String productId,
        int quantity
) {

    public OrderItem {
        if (productId == null || productId.isEmpty()) {
            throw new IllegalArgumentException("Поле productId должно быть проинициализировано и не пусто");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Поле quantity должно быть с положительным числом");
        }
    }
}