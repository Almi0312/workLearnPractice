## PriceCalculator — правила цены в одном месте

Домен: интернет-магазин.

Есть Order с basePrice, customerType ("REGULAR"/"PREMIUM"), coupon (строка вида "PERCENT10" / "FIXED50").

Нужно посчитать итоговую цену: скидка клиента, купон, налог, доставка, округление.

```java
public class PriceCalculator {

    public BigDecimal calculate(Order order) {
        BigDecimal price = order.basePrice;

        // скидка клиента
        if (order.customerType.equals("PREMIUM")) {
            price = price.multiply(new BigDecimal("0.9"));
        }

        // купон
        if (order.coupon != null) {
            if (order.coupon.startsWith("PERCENT")) {
                int percent = Integer.parseInt(order.coupon.substring(8));
                price = price.multiply(new BigDecimal(100 - percent))
                        .divide(new BigDecimal(100));
            } else if (order.coupon.startsWith("FIXED")) {
                int amount = Integer.parseInt(order.coupon.substring(6));
                price = price.subtract(new BigDecimal(amount));
            }
        }

        // налог
        price = price.add(price.multiply(new BigDecimal("0.2")));

        // доставка
        if (price.compareTo(new BigDecimal("100")) < 0) {
            price = price.add(new BigDecimal("10"));
        }

        // округление
        price = price.setScale(2, RoundingMode.HALF_UP);

        return price;
    }

    static class Order {
        BigDecimal basePrice;
        String customerType;
        String coupon;
    }
}
```