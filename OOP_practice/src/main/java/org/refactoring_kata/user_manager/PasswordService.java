package org.refactoring_kata.user_manager;

import com.password4j.Password;

public class PasswordService {

    public String hasHash(String plainPassword) {
        return Password.hash(plainPassword).withArgon2().getResult();
    }

    public boolean checkPassword(String plainPassword, String hashedPassword) {
        return Password.check(plainPassword, hashedPassword).withArgon2();

    }
}
