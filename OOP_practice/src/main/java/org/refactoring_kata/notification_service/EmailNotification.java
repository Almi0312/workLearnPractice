package org.refactoring_kata.notification_service;

public class EmailNotification implements Notification {

    @Override
    public void send(User user, String message) {
        System.out.println("Email to " + user.email() + ": " + message);
    }
}
