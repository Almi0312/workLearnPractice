package org.refactoring_kata.order_service;

public record OrderCancelled(Order order) implements OrderEvent {

    @Override
    public void visit(OrderEventListener visitor) {
        visitor.cancelOrder(this);
    }
}
