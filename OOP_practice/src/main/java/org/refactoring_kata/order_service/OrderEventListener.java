package org.refactoring_kata.order_service;

public interface OrderEventListener {

    void cancelOrder(OrderCancelled orderCancelled);

    void placeOrder(OrderPlaced orderPlaced);

    void shipOrder(OrderShipped orderShipped);

}
