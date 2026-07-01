package main;

import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import model.Account;
import service.BankOperationImpl;
import service.BankOperations;
import task.DepositTask;
import task.WithdrawTask;

//In the below application maximum 5 users can deposite/withdraw simultaneously, then next will wait in queue.

public class ATMApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankOperations bank =
                new BankOperationImpl();
        //gfhgfghf

        ExecutorService executor =
                Executors.newFixedThreadPool(5);

        int choice;

        do {

            System.out.println("\n===== CHOOSE OPTION =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Search Account");
            System.out.println("5. Check Balance");
            System.out.println("0. Exit");
            System.out.println("=================");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:

                        System.out.print(
                                "Enter Account Number : ");
                        int accNo = sc.nextInt();

                        sc.nextLine();

                        System.out.print(
                                "Enter Account Holder Name : ");
                        String name = sc.nextLine();

                        System.out.print(
                                "Enter Initial Balance : ");
                        double balance = sc.nextDouble();

                        Account account =
                                new Account(
                                        accNo,
                                        name,
                                        balance);

                        bank.addAccount(account);

                        break;

                    case 2:

                        System.out.print(
                                "Enter Account Number : ");
                        accNo = sc.nextInt();

                        System.out.print(
                                "Enter Amount : ");
                        double depositAmount =
                                sc.nextDouble();

                        executor.submit(
                                new DepositTask(
                                        bank,
                                        accNo,
                                        depositAmount));

                        break;

                    case 3:

                        System.out.print(
                                "Enter Account Number : ");
                        accNo = sc.nextInt();

                        System.out.print(
                                "Enter Amount : ");
                        double withdrawAmount =
                                sc.nextDouble();

                        executor.submit(
                                new WithdrawTask(
                                        bank,
                                        accNo,
                                        withdrawAmount));

                        break;

                    case 4:

                        System.out.print(
                                "Enter Account Number : ");
                        accNo = sc.nextInt();

                        System.out.println(
                                bank.searchAccount(accNo));

                        break;

                    case 5:

                        System.out.print(
                                "Enter Account Number : ");
                        accNo = sc.nextInt();

                        int finalAccNo = accNo;

                        Callable<Double> task =
                                () -> bank.checkBalance(
                                        finalAccNo);

                        Future<Double> future =
                                executor.submit(task);

                        System.out.println(
                                "Balance : "
                                        + future.get());

                        break;

                    case 0:

                        System.out.println(
                                "Thank You.");

                        break;

                    default:

                        System.out.println(
                                "Invalid Choice.");
                }

            } catch (Exception e) {

                System.out.println(
                        "Error : "
                                + e.getMessage());
            }

        } while (choice != 0);

        executor.shutdown();
        sc.close();
    }
}