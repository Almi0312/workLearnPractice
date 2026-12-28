package org.refactoring_kata.order_service;

public record OrderShipped(Order order) implements OrderEvent {

    @Override
    public void visit(OrderEventListener visitor) {
        visitor.shipOrder(this);
    }
}
