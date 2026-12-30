import org.junit.jupiter.api.Test;
import org.refactoring_kata.bank_account.BankAccount;
import org.refactoring_kata.bank_account.RefileService;

import java.math.BigDecimal;

public class BankAccountTest {

    @Test
    public void sdatest() {
        BankAccount bankAccount1 = new BankAccount("1");
        RefileService refileService = new RefileService();
        bankAccount1.deposit(BigDecimal.valueOf(200));
        bankAccount1.withdraw(BigDecimal.valueOf(300));
        BankAccount bankAccount2 = new BankAccount("1", BigDecimal.valueOf(300));
        refileService.transfer(bankAccount1, bankAccount2, BigDecimal.valueOf(200));
    }
}
