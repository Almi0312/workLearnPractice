## OrderWorkflow — конечный автомат в if/else

Домен: жизненный цикл заказа.

Статусы: `NEW`, `PAID`, `SHIPPED`, `DELIVERED`, `CANCELLED`, `REFUNDED`.

События: `pay`, `ship`, `deliver`, `cancel`, `refund`.

Некоторые переходы допустимы, некоторые — нет.

```java
public class OrderWorkflow {

    private String state = "NEW";

    public void apply(String event) {
        if (state.equals("NEW")) {
            if (event.equals("pay")) {
                state = "PAID";
                System.out.println("Payment received");
            } else if (event.equals("cancel")) {
                state = "CANCELLED";
                System.out.println("Cancelled");
            } else {
                throw new IllegalStateException("Cannot " + event + " from " + state);
            }
        } else if (state.equals("PAID")) {
            if (event.equals("ship")) {
                state = "SHIPPED";
                System.out.println("Shipped");
            } else if (event.equals("refund")) {
                state = "REFUNDED";
                System.out.println("Refunded");
            } else {
                throw new IllegalStateException("Cannot " + event + " from " + state);
            }
        } else if (state.equals("SHIPPED")) {
            if (event.equals("deliver")) {
                state = "DELIVERED";
                System.out.println("Delivered");
            } else if (event.equals("refund")) {
                state = "REFUNDED";
                System.out.println("Refunded");
            } else {
                throw new IllegalStateException("Cannot " + event + " from " + state);
            }
        } else if (state.equals("DELIVERED")) {
            if (event.equals("refund")) {
                state = "REFUNDED";
                System.out.println("Refunded");
            } else {
                throw new IllegalStateException("Cannot " + event + " from " + state);
            }
        } else if (state.equals("CANCELLED") || state.equals("REFUNDED")) {
            throw new IllegalStateException("Order is finished: " + state);
        }
    }

    public String getState() { return state; }
}
```