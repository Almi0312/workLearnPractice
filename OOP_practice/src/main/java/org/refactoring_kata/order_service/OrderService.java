package org.refactoring_kata.order_service;

public class OrderService {

    private final OrderEventListener[] orderEventListeners;

    public OrderService(OrderEventListener... orderEventListeners) {
        this.orderEventListeners = orderEventListeners;
    }

    public void placeOrder(OrderPlaced orderPlaced) {
        System.out.println("Saving order " + orderPlaced.order().id());
        for (OrderEventListener listener : orderEventListeners) {
            orderPlaced.visit(listener);
        }
    }

    public void cancelOrder(OrderCancelled orderCancelled) {
        System.out.println("Cancelling order " + orderCancelled.order().id());
        for (OrderEventListener listener : orderEventListeners) {
            orderCancelled.visit(listener);
        }
    }

    public void shipOrder(OrderShipped orderShipped) {
        System.out.println("Shipping order " + orderShipped.order().id());
        for (OrderEventListener listener : orderEventListeners) {
            orderShipped.visit(listener);
        }
    }
}