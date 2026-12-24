package org.refactoring_kata.order_processor;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

public record Order(
        String id,
        String customerId,
        String email,
        BigDecimal total,
        OrderStatus status,
        List<OrderItem> items
) {
    public Order {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Поле id должно быть проинициализировано и не пусто");
        }
        if (customerId == null || customerId.isEmpty()) {
            throw new IllegalArgumentException("Поле customerId должно быть проинициализировано и не пусто");
        }
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Поле email должно быть проинициализировано и не пусто");
        }
        if (total == null || total.signum() <= 0) {
            throw new IllegalArgumentException("Поле v должно быть проинициализировано или положительным");
        }
        if (status == null) {
            throw new IllegalArgumentException("Поле status должно быть проинициализировано");
        }
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Поле items должно быть проинициализировано и не пусто");
        }
    }

    public Order changeStatus(OrderStatus orderStatus) {
        return new Order(id, customerId, email, total, orderStatus, items);
    }

    @Override
    public List<OrderItem> items() {
        return Collections.unmodifiableList(items);
    }
}