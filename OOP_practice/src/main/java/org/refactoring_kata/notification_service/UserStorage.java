package org.refactoring_kata.notification_service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UserStorage {

    private static final List<User> usersStorage;

    static {
        usersStorage = new ArrayList<>();
        usersStorage.add(new User("1", "concate@mail.ru", "89991234567"));
        usersStorage.add(new User("2", "truncate@gmail.com", "89991234569"));
    }

    public static List<User> getUsersStorage() {
        return Collections.unmodifiableList(usersStorage);
    }
}
