package org.refactoring_kata.order_service.listeners;

import org.refactoring_kata.order_service.*;

public record InventoryListener(InventoryService inventoryService)
        implements OrderEventListener {

    @Override
    public void cancelOrder(OrderCancelled orderCancelled) {
        inventoryService.release(orderCancelled.order().items());
    }

    @Override
    public void placeOrder(OrderPlaced orderPlaced) {
        inventoryService.reserve(orderPlaced.order().items());
    }

    @Override
    public void shipOrder(OrderShipped orderShipped) {
        inventoryService.markShipped(orderShipped.order().items());
    }
}
