package service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import exception.AccountNotFoundException;
import exception.InsufficientBalanceException;
import model.Account;

public class BankOperationImpl implements BankOperations {

    private final Map<Integer, Account> accounts =
            new ConcurrentHashMap<>();
    //ConcurrentHashMap is used in Java when multiple threads need to read from and 
    //write to a map concurrently without causing data corruption.
    @Override
    public void addAccount(Account account) {

        accounts.put(account.getAccountNumber(),
                account);

        System.out.println("Account Created Successfully.");
    }

    @Override
    public void depositMoney(int accountNumber,
                             double amount)
            throws AccountNotFoundException {

        Account account =
                searchAccount(accountNumber);

        account.deposit(amount);

        System.out.println("Amount Deposited Successfully.");
    }

    @Override
    public void withdrawMoney(int accountNumber,
                              double amount)
            throws AccountNotFoundException,
            InsufficientBalanceException {

        Account account =
                searchAccount(accountNumber);

        account.withdraw(amount);

        System.out.println("Amount Withdrawn Successfully.");
    }

    @Override
    public Account searchAccount(int accountNumber)
            throws AccountNotFoundException {

        Account account =
                accounts.get(accountNumber);

        if (account == null) {
            throw new AccountNotFoundException(
                    "Account Not Found.");
        }

        return account;
    }

    @Override
    public double checkBalance(int accountNumber)
            throws AccountNotFoundException {

        return searchAccount(accountNumber)
                .getBalance();
    }
}