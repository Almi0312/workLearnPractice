## Bank Account

Домен: банковский счёт. 

У счёта есть номер и баланс. 

Можно пополнять, снимать, переводить на другой счёт. 

Есть история операций и печать выписки. 

Счёт «сохраняется в базу» (пока — заглушка).

```java
import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    public String accountNumber;
    public double balance;
    public List<String> transactionHistory = new ArrayList<>();

    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposit: " + amount);
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            transactionHistory.add("Withdraw: " + amount);
        }
    }

    public void transfer(BankAccount to, double amount) {
        if (balance >= amount) {
            this.balance -= amount;
            to.balance += amount;
            this.transactionHistory.add("Transfer to " + to.accountNumber + ": " + amount);
            to.transactionHistory.add("Transfer from " + this.accountNumber + ": " + amount);
        }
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

    public void saveToDatabase() {
        System.out.println("Saving account " + accountNumber);
    }
}
```

