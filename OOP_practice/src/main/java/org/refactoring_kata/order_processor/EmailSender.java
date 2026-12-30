package org.refactoring_kata.order_processor;

public interface EmailSender {
    void send(String email, String text);
}
