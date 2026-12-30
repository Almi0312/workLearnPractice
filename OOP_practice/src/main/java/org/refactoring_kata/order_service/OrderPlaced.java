package org.refactoring_kata.order_service;

public record OrderPlaced(Order order) implements OrderEvent {

    @Override
    public void visit(OrderEventListener visitor) {
        visitor.placeOrder(this);
    }
}
