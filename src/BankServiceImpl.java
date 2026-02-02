import java.util.concurrent.ConcurrentHashMap;

public class BankServiceImpl implements BankService {

    private ConcurrentHashMap<Integer, Account> accounts = new ConcurrentHashMap<>();

    public void createAccount(Account acc) {
        accounts.put(acc.hashCode(), acc);
    }

    private Account getAccount(int accNo) {
        Account acc = accounts.get(accNo);
        if (acc == null)
            throw new AccountNotFoundException("Account not found");
        return acc;
    }

    public void deposit(int accNo, double amount) {
        getAccount(accNo).deposit(amount);
    }

    public void withdraw(int accNo, double amount)
            throws InsufficientBalanceException {
        getAccount(accNo).withdraw(amount);
    }

    public double checkBalance(int accNo) {
        return getAccount(accNo).getBalance();
    }
}
