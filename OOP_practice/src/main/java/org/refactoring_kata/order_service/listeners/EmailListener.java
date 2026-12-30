package org.refactoring_kata.order_service.listeners;

import org.refactoring_kata.order_service.OrderCancelled;
import org.refactoring_kata.order_service.OrderEventListener;
import org.refactoring_kata.order_service.OrderPlaced;
import org.refactoring_kata.order_service.OrderShipped;

public record EmailListener() implements OrderEventListener {

    @Override
    public void placeOrder(OrderPlaced orderPlaced) {
        System.out.println("Order placed: " + orderPlaced.order().id());
    }

    @Override
    public void cancelOrder(OrderCancelled orderCancelled) {
        System.out.println("Order cancelled: " + orderCancelled.order().id());
    }

    @Override
    public void shipOrder(OrderShipped orderShipped) {
        System.out.println("Order shipped: " + orderShipped.order().id());
    }
}
