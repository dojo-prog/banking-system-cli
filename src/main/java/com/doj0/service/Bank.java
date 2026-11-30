package com.doj0.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.doj0.enums.TransactionType;
import com.doj0.exception.AccountNotFoundException;
import com.doj0.model.BankAccount;
import com.doj0.model.Transaction;

public class Bank {

    private Map<String, BankAccount> accounts; 
    private int nextAccountNumber = 100000;

    public Bank() {
        this.accounts = new HashMap<>();
    }

    public BankAccount createAccount(String accountHolder) {
        String accountNumber = generateAccountNumber();
        
        BankAccount newAcct = new BankAccount(
            accountNumber,
            accountHolder
        );

        accounts.put(accountNumber, newAcct);

        return newAcct;
    }

    public BankAccount createAccount(String accountHolder, BigDecimal intialBalance) {
        String accountNumber = generateAccountNumber();
        
        BankAccount newAcct = new BankAccount(
            accountNumber,
            accountHolder,
            intialBalance
        );

        accounts.put(accountNumber, newAcct);

        return newAcct;
    }
    
    public BankAccount findAccount(String accountNumber) {
        BankAccount account = accounts.get(accountNumber);

        if (account == null) {
            throw new AccountNotFoundException(
                "Account not found: " + accountNumber
            );
        }

        return account;
    }

    public List<BankAccount> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }

    public void deposit(
        String accountNumber, 
        BigDecimal amount
    ) {
        BankAccount account = findAccount(accountNumber);
        
        account.deposit(amount);

        account.createTransaction(TransactionType.DEPOSIT, amount);
    }

    public void withdraw(
        String accountNumber, 
        BigDecimal amount
    ) {
        BankAccount account = findAccount(accountNumber);
        
        account.withdraw(amount);
        
        account.createTransaction(TransactionType.WITHDRAW, amount);
    }

    public void transfer(
        String fromAccountNumber, 
        String toAccountNubmer, 
        BigDecimal amount
    ) {
        BankAccount from = findAccount(fromAccountNumber);
        BankAccount to = findAccount(toAccountNubmer);

        from.withdraw(amount);
        to.deposit(amount);

        from.createTransaction(TransactionType.TRANSFER, amount);
    }

    public List<Transaction> getAccountTransactionHistory(
        String accountNumber
    ) {
        BankAccount account = findAccount(accountNumber);

        return account.getTransactions();
    }

    // Helper

    private String generateAccountNumber() {
        return String.valueOf(nextAccountNumber++);
    }
}
