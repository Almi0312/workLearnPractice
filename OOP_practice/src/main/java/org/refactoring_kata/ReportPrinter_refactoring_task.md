## «Дублирование кода» (DRY)

Цель: научиться видеть дубликаты и выносить общее в отдельный метод.

```java
import java.util.List;

public class ReportPrinter {
    public void printUserReport(List<String> users) {
        System.out.println("=== USER REPORT ===");
        System.out.println("Total users: " + users.size());
        for (int i = 0; i < users.size(); i++) {
            System.out.println((i + 1) + ". " + users.get(i));
        }
        System.out.println("===================");
    }

    public void printProductReport(List<String> products) {
        System.out.println("=== PRODUCT REPORT ===");
        System.out.println("Total products: " + products.size());
        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + ". " + products.get(i));
        }
        System.out.println("=====================");
    }
}
```

### Что не так:

- Два метода делают одно и то же с разными данными.
- Если захочешь поменять формат (например, ) вместо .) — придётся менять в двух местах и легко забыть.

### Задание:

1. Вынеси общую логику в отдельный приватный метод (например, printList).
2. Оба публичных метода должны использовать его — только заголовки/названия отличаются.

### Подумай:

Что общего и что разное? Разное должно остаться в отдельных методах, общее — в одном.

### Бонус-вопрос (для размышления):

А что если бы ты захотел печатать не String, а числа или объекты? Какой тип использовать?