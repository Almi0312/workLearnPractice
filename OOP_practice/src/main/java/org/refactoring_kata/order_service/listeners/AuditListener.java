package org.refactoring_kata.order_service.listeners;

import org.refactoring_kata.order_service.*;

public record AuditListener(AuditLog auditLog) implements OrderEventListener {

    @Override
    public void shipOrder(OrderShipped orderShipped) {
        auditLog.record("Order shipped: " + orderShipped.order().id());
    }

    @Override
    public void placeOrder(OrderPlaced orderPlaced) {
        auditLog.record("Order placed: " + orderPlaced.order().id());
    }

    @Override
    public void cancelOrder(OrderCancelled orderCancelled) {
        auditLog.record("Order canceled: " + orderCancelled.order().id());
    }
}