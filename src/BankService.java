public interface BankService {
    void createAccount(Account acc);
    void deposit(int accNo, double amount);
    void withdraw(int accNo, double amount) throws InsufficientBalanceException;
    double checkBalance(int accNo);
}
