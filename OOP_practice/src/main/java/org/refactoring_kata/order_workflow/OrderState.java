package org.refactoring_kata.order_workflow;

import java.util.Collections;
import java.util.Map;

import static org.refactoring_kata.order_workflow.OrderEvent.*;

public enum OrderState {
    NEW,
    PAID,
    SHIPPED,
    DELIVERED,
    CANCELLED,
    REFUNDED;

    private static final Map<OrderState, Map<OrderEvent, OrderState>> TRANSITIONS;

    static {
        TRANSITIONS = Map.ofEntries(
                Map.entry(NEW, Map.of(PAY, PAID, CANCEL, CANCELLED)),
                Map.entry(PAID, Map.of(ship, SHIPPED, refund, REFUNDED)),
                Map.entry(SHIPPED, Map.of(deliver, DELIVERED, refund, REFUNDED)),
                Map.entry(DELIVERED, Map.of(refund, REFUNDED)),
                Map.entry(CANCELLED, Collections.emptyMap()),
                Map.entry(REFUNDED, Collections.emptyMap())
        );
    }

    public OrderState transition(OrderEvent event) {
        OrderState state = TRANSITIONS.get(this).get(event);
        if (state == null) {
            throw new IllegalStateException("Cannot " + event + " from " + this);
        }
        return state;
    }
}
