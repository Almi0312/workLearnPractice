package org.refactoring_kata.user_manager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserManager {

    private Map<String, String> users = new HashMap<>(); // email -> password
    private final Logger log = new Logger();

    public String register(String email, String password, String confirmPassword) {
        log.info("Register attempt: " + email);
        if (!password.equals(confirmPassword)) throw new IllegalArgumentException("Passwords don't match");
        users.computeIfAbsent(email, x ->
        {
            if (users.containsKey(email)) throw new IllegalArgumentException("User already exists");
            return password;
        });

        log.info("User registered: " + email);

        System.out.println("Sending welcome email to " + email);
        return "OK";
    }

    public boolean login(String email, String password) {
        log.info("Login attempt: ", email);
        String stored = users.get(email);
        if (stored != null && stored.equals(password)) {
            log.info("Login success: " + email);
            return true;
        }
        log.info("Login failed: " + email);
        return false;
    }

    public String exportUsers() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> e : users.entrySet()) {
            sb.append(e.getKey()).append(":").append(e.getValue()).append("\n");
        }
        return sb.toString();
    }

}