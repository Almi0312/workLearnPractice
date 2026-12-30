## Shopping Cart 🛒

Домен: корзина интернет-магазина. Можно добавлять товары, оформлять заказ (checkout), считать итог.

Есть премиум-клиенты (скидка) и бесплатная доставка при большой сумме.

Checkout «списывает деньги» и «отправляет чек» (пока — заглушки).

```java
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    private List<Item> items = new ArrayList<>();
    private String customerEmail;
    private boolean isPremium;

    public void addItem(String name, double price, int qty) {
        items.add(new Item(name, price, qty));
    }

    public double calculateTotal() {
        double total = 0;
        for (Item i : items) {
            total += i.price * i.qty;
        }
        if (isPremium) {
            total = total * 0.9;
        }
        if (total > 100) {
            total = total - 10;
        }
        return total;
    }

    public void checkout() {
        double total = calculateTotal();
        System.out.println("Charging " + customerEmail + " $" + total);
        System.out.println("Sending receipt to " + customerEmail);
        items.clear();
    }

    public List<Item> getItems() {
        return items;
    }

    public static class Item {
        public String name;
        public double price;
        public int qty;

        public Item(String name, double price, int qty) {
            this.name = name;
            this.price = price;
            this.qty = qty;
        }
    }
}
```

