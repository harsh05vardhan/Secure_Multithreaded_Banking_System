import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {

        BankService service = new BankServiceImpl();
        Account acc = new Account(101, "Harsh", 2000);

        service.createAccount(acc);

        ExecutorService executor = Executors.newFixedThreadPool(3);

        executor.execute(new UserTask(service, acc.hashCode()));
        executor.execute(new UserTask(service, acc.hashCode()));
        executor.execute(new UserTask(service, acc.hashCode()));

        executor.shutdown();
    }
}
