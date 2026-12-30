package org.refactoring_kata.order_processor;

import java.util.Optional;

public class OrderRepositoryFake implements OrderRepository {

    @Override
    public void save(Order order) {

    }

    @Override
    public Optional<Order> findById(String id) {
        return Optional.empty();
    }
}
