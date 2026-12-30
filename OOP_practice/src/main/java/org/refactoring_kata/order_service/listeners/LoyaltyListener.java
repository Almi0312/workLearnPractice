package org.refactoring_kata.order_service.listeners;

import org.refactoring_kata.order_service.*;

public record LoyaltyListener(LoyaltyService loyaltyService)
implements OrderEventListener {

    @Override
    public void cancelOrder(OrderCancelled orderCancelled) {

    }

    @Override
    public void placeOrder(OrderPlaced orderPlaced) {
        loyaltyService.addPoints(orderPlaced.order());
    }

    @Override
    public void shipOrder(OrderShipped orderShipped) {

    }
}
