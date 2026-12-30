package org.refactoring_kata.user_manager;

public record UserLogin(
        String email,
        String password
) {

    public UserLogin {
        if (email == null || !email.contains("@")) throw new IllegalArgumentException("Invalid email");
        if (password == null || password.length() < 8) throw new IllegalArgumentException("Password too short");

    }
}
