package org.refactoring_kata.product_catalog;

public record Product(
        String id,
        String name,
        String category,
        double price
) {
}
