package org.refactoring_kata.order_service;

public sealed interface OrderEvent permits OrderPlaced, OrderCancelled, OrderShipped {

    void visit(OrderEventListener visitor);
}
