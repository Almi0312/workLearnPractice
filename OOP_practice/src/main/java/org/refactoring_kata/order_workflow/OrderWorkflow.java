package org.refactoring_kata.order_workflow;

public class OrderWorkflow {
    private OrderState current = OrderState.NEW;

    public void apply(OrderEvent event) {
        current = current.transition(event);
    }

    public OrderState getCurrent() {
        return current;
    }
}