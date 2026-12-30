## User Manager

Домен: регистрация и вход пользователей.

Email + пароль.

Есть проверка при регистрации, вход, экспорт пользователей, просмотр лога действий. «Отправка письма» — заглушка.

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserManager {

    private Map<String, String> users = new HashMap<>(); // email -> password
    private List<String> log = new ArrayList<>();

    public String register(String email, String password, String confirmPassword) {
        log.add("Register attempt: " + email);

        if (email == null || !email.contains("@")) {
            return "Invalid email";
        }
        if (password == null || password.length() < 8) {
            return "Password too short";
        }
        if (!password.equals(confirmPassword)) {
            return "Passwords don't match";
        }
        if (users.containsKey(email)) {
            return "User already exists";
        }

        users.put(email, password);
        log.add("User registered: " + email);

        System.out.println("Sending welcome email to " + email);
        return "OK";
    }

    public boolean login(String email, String password) {
        log.add("Login attempt: " + email);
        String stored = users.get(email);
        if (stored != null && stored.equals(password)) {
            log.add("Login success: " + email);
            return true;
        }
        log.add("Login failed: " + email);
        return false;
    }

    public String exportUsers() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> e : users.entrySet()) {
            sb.append(e.getKey()).append(":").append(e.getValue()).append("\n");
        }
        return sb.toString();
    }

    public void printLog() {
        for (String l : log) {
            System.out.println(l);
        }
    }
}
```

### Твоя задача

Обязанности — список: «этот класс умеет…» (по одной фразе на обязанность).

Запахи и проблемы — что видишь: именование, дублирование, магия, хрупкость, инкапсуляция, безопасность, скрытые баги.

Приоритеты — что 🔴 (критично), что 🟡 (стоит поправить), что 🟢 (косметика/на будущее).

Вопросы — где не уверен, где нужно решение бизнеса.

Не рефактори пока. Присылай анализ — обсудим, поправлю, где нужно, и только потом код.