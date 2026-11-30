package com.doj0.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.doj0.enums.TransactionType;
import com.doj0.exception.InsufficientFundsException;

public class BankAccount {
    private String accountNumber; 
    private String accountHolder; 
    private BigDecimal balance; 
    private List<Transaction> transactions;

    public BankAccount(String accountNumber, String accountHolder) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        balance = new BigDecimal(0);
        transactions = new ArrayList<>();
    }

    public BankAccount(String accountNumber, String accountHolder, BigDecimal initialBalance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        balance = initialBalance;
        transactions = new ArrayList<>();
    }

    public void deposit(BigDecimal amount) {
        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        
        if (balance.compareTo(amount) < 0) {
            throw new InsufficientFundsException(
                "Withdrawal amount cannot exceed current balance"
            );
        }

        balance = balance.subtract(amount);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void createTransaction(
        TransactionType type, 
        BigDecimal amount
    ) {        
        transactions.add(
            new Transaction(
                UUID.randomUUID(), 
                type, 
                amount
            )
        );
    }
}
