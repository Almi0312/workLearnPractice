package org.refactoring_kata.shopping_cart;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ShoppingCart {

    public static final BigDecimal
            DISCOUNT_THRESHOLD = new BigDecimal(100),
            DISCOUNT = new BigDecimal(10);

    private final List<Item> items;
    private final String customerEmail;
    private final ClientType clientType;

    public ShoppingCart(String customerEmail, ClientType clientType) {
        this(customerEmail, clientType, new ArrayList<>());
    }

    public ShoppingCart(String customerEmail, ClientType clientType, List<Item> items) {
        if (customerEmail == null || customerEmail.isEmpty())
            throw new IllegalArgumentException("email должен быть заполнен");
        Objects.requireNonNull(clientType, "Тип клиента должен быть заполнен");
        this.customerEmail = customerEmail;
        this.clientType = clientType;
        this.items = new ArrayList<>(items);
    }

    public ShoppingCart addItemInPlace(Item item) {
        Objects.requireNonNull(item, "Для добавления в корзину " + Item.class.getSimpleName() + " не должен быть null");
        items.add(item);
        return this;
    }

    public BigDecimal calculateTotal() {
        BigDecimal total = allItemsCalculate();
        total = clientType.discountCalculation(total);
        if (total.compareTo(DISCOUNT_THRESHOLD) > 0) {
            total = total.subtract(DISCOUNT);
        }
        return total;
    }

    public void checkout() {
        BigDecimal total = calculateTotal();
        System.out.println("Charging " + customerEmail + " $" + total);
        System.out.println("Sending receipt to " + customerEmail);
        items.clear();
    }

    public List<Item> getItems() {
        return List.copyOf(items);
    }


    private BigDecimal allItemsCalculate() {
        BigDecimal total = BigDecimal.ZERO;
        for (Item i : items) {
            total = total.add(i.price.multiply(new BigDecimal(i.quantity)));
        }
        return total;
    }

    public record Item(
            String name,
            BigDecimal price,
            int quantity
    ) {

        public Item {
            if (name == null || name.isEmpty()) {
                throw new IllegalArgumentException("У " + ShoppingCart.Item.class.getSimpleName() + " товара должно быть имя");
            }
            if (price == null || price.signum() <= 0) {
                throw new IllegalArgumentException("У " + ShoppingCart.Item.class.getSimpleName() + " должна быть реальная цена");
            }
            if (quantity <= 0) {
                throw new IllegalArgumentException("у " + ShoppingCart.Item.class.getSimpleName() + " должно быть задано количество");
            }
        }
    }
}