package org.refactoring_kata.notification_service;

import java.util.List;
import java.util.Map;

public class NotificationService {

    private final Map<Channel, Notification> senders;
    private final UserRepository userRepository;
    private final Logger log;

    public NotificationService(Map<Channel, Notification> senders, UserRepository userRepository, Logger logger) {
        this.senders = senders;
        this.userRepository = userRepository;
        this.log = logger;
    }

    public void notify(String userId, String message, Channel channel) {
        User user = userRepository.findById(userId);
        if (message == null || message.isEmpty()) throw new IllegalArgumentException("Сообщение не может быть пустым");
        Notification notification = senders.get(channel);
        if (notification == null) {
            throw new IllegalArgumentException("Такой вид оповещения не добавлен в хранилище для сервиса " + NotificationService.class.getSimpleName());
        }
        notification.send(user, message);
        log.info("%s -> %s : %s", user, channel, message);
    }

    public void broadcast(List<String> userIds, String message, Channel channel) {
        for (String id : userIds) {
            notify(id, message, channel);
        }
    }

    public enum Channel {
        EMAIL("email"),
        SMS("sms");

        private final String title;

        Channel(String title) {
            this.title = title;
        }

        @Override
        public String toString() {
            return title;
        }
    }
}