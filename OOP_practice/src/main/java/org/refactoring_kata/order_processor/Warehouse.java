package org.refactoring_kata.order_processor;

public interface Warehouse {

    void reserve(String productId, int quantity);
    void release(String productId, int quantity);
}
