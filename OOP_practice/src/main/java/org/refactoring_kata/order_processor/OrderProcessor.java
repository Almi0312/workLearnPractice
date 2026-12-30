package org.refactoring_kata.order_processor;

import java.util.Objects;

public class OrderProcessor {

    private final PaymentGateway paymentGateway;
    private final Warehouse warehouse;
    private final EmailSender emailSender;
    private final OrderRepository orderRepository;

    public OrderProcessor() {
        this.paymentGateway = new PaymentGatewayFake();
        this.warehouse = new WarehouseFake();
        this.emailSender = new EmailSenderFake();
        this.orderRepository = new OrderRepositoryFake();
    }

    public OrderProcessor(PaymentGateway paymentGateway,
                          Warehouse warehouse,
                          EmailSender emailSender,
                          OrderRepository orderRepository) {
        this.paymentGateway = paymentGateway;
        this.warehouse = warehouse;
        this.emailSender = emailSender;
        this.orderRepository = orderRepository;
    }

    public void process(Order order) {
        Objects.requireNonNull(order, "заказ не должен быть null");
        try {
            /* резерв товара */
            for (OrderItem item : order.items()) warehouse.reserve(item.productId(), item.quantity());
            boolean paid = paymentGateway.charge(order.customerId(), order.total());
            if (!paid) throw new RuntimeException("Payment failed");
            /* подтверждение */
            emailSender.send(order.email(), "Order " + order.id() + " confirmed, total " + order.total());
            /* статус */
            orderRepository.save(order.changeStatus(OrderStatus.PROCESSED));
        } catch (RuntimeException re) {
            orderRepository.findById(order.id()).ifPresent(o -> {
                paymentGateway.refund(o.customerId(), o.total());
                for (OrderItem item : order.items()) warehouse.release(item.productId(), item.quantity());
            });
        }
    }
}