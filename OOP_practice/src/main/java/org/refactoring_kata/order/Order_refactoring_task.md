## «Класс-швейцарский нож» (SRP, самая большая)

### Цель: 
понять принцип единственной ответственности (SRP — Single Responsibility Principle) — что класс должен делать одну вещь.

```java
public class Order {
    private String customerName;
    private double price;
    private int quantity;
    private boolean isPaid;

    public Order(String customerName, double price, int quantity, boolean isPaid) {
        this.customerName = customerName;
        this.price = price;
        this.quantity = quantity;
        this.isPaid = isPaid;
    }

    public String generateReceipt() {
        double total = price * quantity;
        double tax = total * 0.2;
        double finalTotal = total + tax;

        String receipt = "Customer: " + customerName + "\n";
        receipt += "Price per item: " + price + "\n";
        receipt += "Quantity: " + quantity + "\n";
        receipt += "Subtotal: " + total + "\n";
        receipt += "Tax (20%): " + tax + "\n";
        receipt += "Total: " + finalTotal + "\n";
        if (isPaid) {
            receipt += "Status: PAID\n";
        } else {
            receipt += "Status: UNPAID\n";
        }
        return receipt;
    }

    public boolean isValid() {
        if (customerName == null || customerName.isEmpty()) return false;
        if (price <= 0) return false;
        if (quantity <= 0) return false;
        return true;
    }

    public void saveToFile() {
        System.out.println("Saving order for " + customerName + "...");
    }
}
```

### Что не так (много чего!):

- Класс Order одновременно хранит данные, проверяет их, формирует чек и сохраняет в файл. Четыре разных ответственности в одном месте.
- Магические числа: 0.2 — какая-то ставка налога.
- generateReceipt — очень длинный, много конкатенации строк (лучше StringBuilder — но это уже второй шаг).
- Если поменяется формат чека — правишь «заказ». Если изменится способ сохранения — тоже «заказ». Плохо.

### Задание (по шагам, не пытайся всё сразу!):
1. Извлеки валидацию в отдельный класс OrderValidator (или метод в нём). Order просто вызывает его. 
2. Извлеки формирование чека в класс ReceiptFormatter. Он принимает Order и возвращает строку. 
3. Извлеки сохранение в класс OrderRepository (пусть просто печатает в консоль). 
4. Вынеси ставку налога в константу TAX_RATE. 
5. После каждого шага — проверь, что программа работает так же, как раньше.