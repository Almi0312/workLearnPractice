package org.refactoring_kata.notification_service;

public class SmsNotification implements Notification {

    @Override
    public void send(User user, String message) {
        System.out.println("SMS to " + user.phone() + ": " + message);
    }
}
