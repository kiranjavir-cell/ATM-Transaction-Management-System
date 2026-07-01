package task;

import service.BankOperations;

public class DepositTask implements Runnable {

    private BankOperations bank;
    private int accountNumber;
    private double amount;

    public DepositTask(BankOperations bank,
                       int accountNumber,
                       double amount) {
        this.bank = bank;
        this.accountNumber = accountNumber;
        this.amount = amount;
    }

    @Override
    public void run() {

        try {

            bank.depositMoney(accountNumber,
                    amount);

            System.out.println(
                    Thread.currentThread().getName()
                            + " deposited "
                            + amount);

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}