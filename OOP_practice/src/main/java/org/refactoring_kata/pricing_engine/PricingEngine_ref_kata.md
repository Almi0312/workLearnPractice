## PricingEngine — правила как коллаборация объектов

Домен: расчёт цены заказа. 

Есть базовые правила (скидка клиента, купон, налог, доставка), но появляются контекстно-зависимые — например,
- «скидка 5% только если в корзине больше 3 товаров», 
- «бесплатная доставка премиум-клиентам», 
- «купон не суммируется с другими скидками».

```java
public class PricingEngine {

    public BigDecimal calculate(Order order) {
        BigDecimal price = order.basePrice;

        // скидка клиента
        if (order.customerType.equals("PREMIUM")) {
            price = price.multiply(new BigDecimal("0.9"));
        }

        // купон
        if (order.coupon != null && !order.coupon.isEmpty()) {
            if (order.coupon.startsWith("PERCENT")) {
                int p = Integer.parseInt(order.coupon.substring(8));
                price = price.multiply(new BigDecimal(100 - p)).divide(new BigDecimal(100));
            } else if (order.coupon.startsWith("FIXED")) {
                int a = Integer.parseInt(order.coupon.substring(6));
                price = price.subtract(new BigDecimal(a));
            }
        }

        // скидка за количество
        if (order.items.size() > 3) {
            price = price.multiply(new BigDecimal("0.95"));
        }

        // налог
        price = price.add(price.multiply(new BigDecimal("0.2")));

        // доставка
        if (price.compareTo(new BigDecimal("100")) < 0 && !order.customerType.equals("PREMIUM")) {
            price = price.add(new BigDecimal("10"));
        }

        return price.setScale(2, RoundingMode.HALF_UP);
    }

    static class Order {
        BigDecimal basePrice;
        String customerType;
        String coupon;
        List<String> items;
    }
}
```