## NotificationService — связность и расширяемость

Домен: сервис уведомлений.

Отправляет пользователю сообщение по каналу (email/SMS/push).

Пользователи «в базе» (заглушка).

Каналы могут добавляться. Логирование — часть работы.

```java
public class NotificationService {

    private final EmailSender emailSender = new EmailSender();
    private final SmsSender smsSender = new SmsSender();

    public void notify(String userId, String message, String channel) {
        if (channel.equals("email")) {
            User user = Database.getUser(userId);
            emailSender.send(user.email, message);
        } else if (channel.equals("sms")) {
            User user = Database.getUser(userId);
            smsSender.send(user.phone, message);
        } else if (channel.equals("push")) {
            User user = Database.getUser(userId);
            // push пока не реализован — TODO
            System.out.println("Push not implemented for " + user.email);
        } else {
            throw new IllegalArgumentException("Unknown channel: " + channel);
        }
        log(userId, channel, message);
    }

    public void broadcast(List<String> userIds, String message, String channel) {
        for (String id : userIds) {
            notify(id, message, channel);
        }
    }

    private void log(String userId, String channel, String message) {
        System.out.println("[LOG] " + userId + " -> " + channel + ": " + message);
    }

    // Заглушки
    static class EmailSender {
        void send(String email, String message) {
            System.out.println("Email to " + email + ": " + message);
        }
    }

    static class SmsSender {
        void send(String phone, String message) {
            System.out.println("SMS to " + phone + ": " + message);
        }
    }

    static class User {
        String email;
        String phone;
    }

    static class Database {
        static User getUser(String id) {
            return new User();
        }
    }
}
```