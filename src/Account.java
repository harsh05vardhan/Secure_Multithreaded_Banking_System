import java.util.ArrayList;
import java.util.List;

public class Account {
    private final int accountNo;
    private final String holder;
    private double balance;
    private final List<Transaction> history = new ArrayList<>();

    public Account(int accountNo, String holder, double balance) {
        this.accountNo = accountNo;
        this.holder = holder;
        this.balance = balance;
    }

    public synchronized void deposit(double amount) {
        balance += amount;
        history.add(new Transaction(TransactionType.DEPOSIT, amount));
    }

    public synchronized void withdraw(double amount)
            throws InsufficientBalanceException {
        if (amount > balance)
            throw new InsufficientBalanceException("Balance too low!");

        balance -= amount;
        history.add(new Transaction(TransactionType.WITHDRAW, amount));
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getHistory() {
        return history;
    }
}
