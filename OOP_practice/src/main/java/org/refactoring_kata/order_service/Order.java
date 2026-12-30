package org.refactoring_kata.order_service;

import java.math.BigDecimal;
import java.util.List;

public record Order (
        String id,
        String email,
        String phone,
        String customerId,
        BigDecimal total,
        List<String> items
) {

    @Override
    public List<String> items() {
        return List.copyOf( items);
    }
}