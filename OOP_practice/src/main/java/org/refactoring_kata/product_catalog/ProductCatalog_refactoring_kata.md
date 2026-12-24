## ProductCatalog — кэширование и дублирование состояния

Домен: каталог товаров. Читает из «базы» (заглушка), кэширует в памяти. Обновляет товары. Есть отчёт по категории.

```java
public class ProductCatalog {

    private Map<String, Product> cache = new HashMap<>();
    private ProductDatabase database = new ProductDatabase();

    public Product getProduct(String id) {
        if (cache.containsKey(id)) {
            return cache.get(id);
        }
        Product product = database.findById(id);
        if (product != null) {
            cache.put(id, product);
        }
        return product;
    }

    public void updatePrice(String id, double newPrice) {
        Product product = database.findById(id);
        product.price = newPrice;
        database.save(product);
        cache.remove(id);   // инвалидация вручную
    }

    public void updateName(String id, String newName) {
        Product product = database.findById(id);
        product.name = newName;
        database.save(product);
        // кэш не инвалидируем — забыли
    }

    public double averagePrice(String category) {
        List<Product> all = database.findAll();
        double sum = 0;
        int count = 0;
        for (Product p : all) {
            if (p.category.equals(category)) {
                sum += p.price;
                count++;
            }
        }
        if (count == 0) return 0;
        return sum / count;
    }

    public List<Product> getByCategory(String category) {
        List<Product> result = new ArrayList<>();
        for (Product p : cache.values()) {
            if (p.category.equals(category)) {
                result.add(p);
            }
        }
        return result;
    }

    static class Product {
        String id;
        String name;
        String category;
        double price;
    }

    // Заглушки
    static class ProductDatabase {
        Product findById(String id) { return null; }
        void save(Product p) { }
        List<Product> findAll() { return new ArrayList<>(); }
    }
}
```