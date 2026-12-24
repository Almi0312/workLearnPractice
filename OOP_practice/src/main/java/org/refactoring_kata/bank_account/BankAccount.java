package org.refactoring_kata.bank_account;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static org.refactoring_kata.bank_account.Validate.requirePositive;

public class BankAccount {
    private final String accountNumber;
    private BigDecimal balance;
    private final List<String> transactionHistory;

    public BankAccount(String accountNumber) {
        this(accountNumber, BigDecimal.ZERO);
    }

    public BankAccount(String accountNumber, BigDecimal balance) {
        this(accountNumber, balance, new ArrayList<>());
    }

    public BankAccount(String accountNumber, BigDecimal balance, List<String> transactionHistory) {
        if (accountNumber == null || accountNumber.isEmpty()) throw new IllegalArgumentException("Идентификатор не должен быть пустым");
        if (balance== null || balance.signum() < 0) throw new IllegalArgumentException("Баланс должен быть больше 0");
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.transactionHistory = new ArrayList<>(transactionHistory);
    }

    public void deposit(BigDecimal amount) {
        deposit(amount, "Deposit: " + amount);
    }

    public synchronized void deposit(BigDecimal amount, String infoByHistory) {
        requirePositive(amount);
        balance = balance.add(amount);
        transactionHistory.add(infoByHistory);
    }

    public void withdraw(BigDecimal amount) {
        withdraw(amount, "Withdraw: " + amount);
    }

    public synchronized void withdraw(BigDecimal amount, String infoByHistory) {
        requirePositive(amount);
        if (balance.compareTo(amount) < 0) throw new IllegalStateException("Операция не выполнена");
        balance = balance.subtract(amount);
        transactionHistory.add(infoByHistory);
    }

    public String printStatement() {
        StringBuilder sb = new StringBuilder();
        sb.append("Account: ").append(accountNumber).append("\n");
        sb.append("Balance: ").append(balance).append("\n");
        for (String t : transactionHistory) {
            sb.append(t).append("\n");
        }
        return sb.toString();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public List<String> getTransactionHistory() {
        return List.copyOf(transactionHistory);
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        BankAccount that = (BankAccount) object;
        return Objects.equals(accountNumber, that.accountNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountNumber);
    }
}
