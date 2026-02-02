public class UserTask implements Runnable {

    private BankService service;
    private int accNo;

    public UserTask(BankService service, int accNo) {
        this.service = service;
        this.accNo = accNo;
    }

    @Override
    public void run() {
        try {
            service.deposit(accNo, 500);
            service.withdraw(accNo, 300);
            System.out.println(Thread.currentThread().getName() +
                    " Balance: ₹" + service.checkBalance(accNo));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
