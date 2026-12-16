package org.refactoring_kata.order;

public class OrderService {

    private final OrderValidator orderValidator;
    private final OrderFormatter orderGenerate;
    private final OrderRepository orderRepository;

    public OrderService(OrderValidator orderValidator, OrderFormatter orderGenerate, OrderRepository orderRepository) {
        this.orderValidator = orderValidator;
        this.orderGenerate = orderGenerate;
        this.orderRepository = orderRepository;
    }

    public String placeOrder(Order order) {
        if (!orderValidator.isValid(order)) {
            throw new IllegalArgumentException("Заказ не валиден:\nТекущий заказ " + order);
        }
        String orderReceipt = orderGenerate.generateReceipt(order);
        orderRepository.save(order);
        return orderReceipt;
    }


}