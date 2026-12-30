package org.refactoring_kata.notification_service;

public record User(
        String id,
        String email,
        String phone
) {
}