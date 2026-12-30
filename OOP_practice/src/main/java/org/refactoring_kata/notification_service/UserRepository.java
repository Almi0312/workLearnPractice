package org.refactoring_kata.notification_service;

public class UserRepository {

    public User findById(String id) {
        return UserStorage.getUsersStorage().stream().filter(user -> user.id().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Пользователь с id " + id + " не найден"));
    }
}
