## OrderProcessor — побочные эффекты и идемпотентность<Не доделано>

Домен: обработка заказа. Проверяет, резервирует товар на складе, списывает деньги, отправляет подтверждение, сохраняет статус. Всё в одном методе.

```java
public class OrderProcessor {

    private final PaymentGateway paymentGateway = new PaymentGateway();
    private final Warehouse warehouse = new Warehouse();
    private final EmailSender emailSender = new EmailSender();
    private final OrderRepository orderRepository = new OrderRepository();

    public void process(Order order) {
        // проверка
        if (order.items == null || order.items.isEmpty()) {
            throw new IllegalArgumentException("Empty order");
        }
        if (order.email == null) {
            throw new IllegalArgumentException("Email required");
        }

        // резерв товара
        for (OrderItem item : order.items) {
            warehouse.reserve(item.productId, item.quantity);
        }

        // списание денег
        boolean paid = paymentGateway.charge(order.customerId, order.total);
        if (!paid) {
            throw new RuntimeException("Payment failed");
        }

        // подтверждение
        emailSender.send(order.email, "Order " + order.id + " confirmed, total " + order.total);

        // статус
        order.status = "PROCESSED";
        orderRepository.save(order);
    }

    static class Order {
        String id;
        String customerId;
        String email;
        double total;
        String status;
        List<OrderItem> items;
    }
    static class OrderItem {
        String productId;
        int quantity;
    }

    // Заглушки
    static class PaymentGateway { boolean charge(String customerId, double amount) { return true; } }
    static class Warehouse { void reserve(String productId, int quantity) { } }
    static class EmailSender { void send(String email, String text) { } }
    static class OrderRepository { void save(Order order) { } }
}
```