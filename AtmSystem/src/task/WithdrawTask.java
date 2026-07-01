package task;

import service.BankOperations;

public class WithdrawTask implements Runnable {

    private BankOperations bank;
    private int accountNumber;
    private double amount;

    public WithdrawTask(BankOperations bank,
                        int accountNumber,
                        double amount) {

        this.bank = bank;
        this.accountNumber = accountNumber;
        this.amount = amount;
    }

    @Override
    public void run() {

        try {

            bank.withdrawMoney(accountNumber,
                    amount);

            System.out.println(
                    Thread.currentThread().getName()
                            + " withdrew "
                            + amount);

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }
}