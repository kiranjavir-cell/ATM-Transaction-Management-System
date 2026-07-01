package service;

import exception.AccountNotFoundException;
import exception.InsufficientBalanceException;
import model.Account;

public interface BankOperations {

    void addAccount(Account account);

    void depositMoney(int accountNumber, double amount)
            throws AccountNotFoundException;

    void withdrawMoney(int accountNumber, double amount)
            throws AccountNotFoundException,
            InsufficientBalanceException;

    Account searchAccount(int accountNumber)
            throws AccountNotFoundException;

    double checkBalance(int accountNumber)
            throws AccountNotFoundException;
}