## «Магические числа и длинный метод» (warm-up)

**Цель**: научиться выносить константы, давать понятные имена и разбивать длинные методы.

```java
public class DiscountCalculator {
    public double calc(int type, double amount) {
        double result = 0;
        if (type == 1) {
            if (amount > 1000) {
                result = amount * 0.1;
            } else {
                result = amount * 0.05;
            }
        } else if (type == 2) {
            if (amount > 500) {
                result = amount * 0.15;
            } else {
                result = amount * 0.1;
            }
        } else if (type == 3) {
            result = amount * 0.2;
        } else {
            result = 0;
        }
        return result;
    }
}
```

Что не так?

<details>
<summary>Что означает type == 1? А 0.1?</summary>
Это магические числа.
</details> 

<details>
<summary>Метод calc - что он считает?</summary>
Имя ничего не говорит.
</details>

result = 0 в начале, потом присваивается в каждой ветке - можно проще (early return).

### Задание: 
отрефактори так, чтобы:

1. У каждого числа было имя (static final double VIP_DISCOUNT = 0.2; и т.д.). 
2. У типа клиента было понятное представление (можно enum, можно int + константы - на твой выбор). 
3. Метод стал короче и читался как «сказка». 
4. Ничего не сломалось - те же входы дают тот же результат.