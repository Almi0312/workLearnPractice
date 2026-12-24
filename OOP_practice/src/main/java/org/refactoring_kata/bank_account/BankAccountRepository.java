package org.refactoring_kata.bank_account;

public class BankAccountRepository {

    public void saveToDatabase(BankAccount bankAccountDto) {
        System.out.println("Saving account " + bankAccountDto.getAccountNumber());
    }
}
