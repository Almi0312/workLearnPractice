## OrderService —** события вместо прямых вызовов

Домен: обработка заказов. 

OrderService знает про все свои зависимости и вызывает их напрямую. 

Каждое действие требует обновления всех заинтересованных систем.

```java
public class OrderService {

    private final EmailSender emailSender = new EmailSender();
    private final SmsSender smsSender = new SmsSender();
    private final AuditLog auditListener = new AuditLog();
    private final InventoryService inventoryService = new InventoryService();
    private final LoyaltyService loyaltyService = new LoyaltyService();

    public void placeOrder(Order order) {
        System.out.println("Saving order " + order.id);
        emailSender.send(order.email, "Order placed: " + order.id);
        smsSender.send(order.phone, "Order placed: " + order.id);
        auditListener.record("Order placed: " + order.id);
        inventoryService.reserve(order.items);
        loyaltyService.addPoints(order.customerId, order.total);
    }

    public void cancelOrder(Order order) {
        System.out.println("Cancelling order " + order.id);
        emailSender.send(order.email, "Order cancelled: " + order.id);
        smsSender.send(order.phone, "Order cancelled: " + order.id);
        auditListener.record("Order cancelled: " + order.id);
        inventoryService.release(order.items);
        // loyalty — забыли
    }

    public void shipOrder(Order order) {
        System.out.println("Shipping order " + order.id);
        emailSender.send(order.email, "Order shipped: " + order.id);
        auditListener.record("Order shipped: " + order.id);
        // sms — не отправили
        inventoryService.markShipped(order.items);
    }

    static class Order { String id; String email; String phone; String customerId; long total; List<String> items; }
    static class EmailSender { void send(String email, String text) {} }
    static class SmsSender { void send(String phone, String text) {} }
    static class AuditLog { void record(String text) {} }
    static class InventoryService { void reserve(List<String> items) {} void release(List<String> items) {} void markShipped(List<String> items) {} }
    static class LoyaltyService { void addPoints(String customerId, long total) {} }
}
```