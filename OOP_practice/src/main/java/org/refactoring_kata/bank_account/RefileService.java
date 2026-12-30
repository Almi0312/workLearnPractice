package org.refactoring_kata.bank_account;

import java.math.BigDecimal;

import static org.refactoring_kata.bank_account.Validate.requirePositive;

public class RefileService {

    public synchronized void transfer(BankAccount from, BankAccount to, BigDecimal amount) {
        if (from == null || to == null) throw new IllegalArgumentException("Вместо " + BankAccount.class.getSimpleName() + " передан null");
        if (from.equals(to)) throw new IllegalArgumentException("Переданы одинаковые "+ BankAccount.class.getSimpleName());
        requirePositive(amount);
        if (from.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Операция не выполнена. На счете недостаточно средств");
        }
        from.withdraw(amount, "Transfer to " + to.getAccountNumber() + ": " + amount);
        BigDecimal beforeBalance = to.getBalance();
        try {
            to.deposit(amount, "Transfer from " + from.getAccountNumber() + ": " + amount);
        } catch (RuntimeException e) {
            from.deposit(amount, "Transfer rollback: " + amount);
            if (beforeBalance.compareTo(to.getBalance()) != 0) {
                to.withdraw(amount, "Transfer rollback: " + amount);
            }
            throw e;
        }
    }
}
