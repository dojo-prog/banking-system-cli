package com.doj0.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.doj0.model.BankAccount;
import com.doj0.model.Transaction;

public class Bank {

    private Map<String, BankAccount> accounts; 

    public Bank() {
        this.accounts = new HashMap<>();
    }

    public void createAccount() {}
    
    public BankAccount findAccount(String accountNumber) {
        return null;
    }

    public List<BankAccount> getAllAccounts() {
        return null;
    }

    public void deposit(String accountNumber, BigDecimal amount) {}

    public void withdraw(String accountNumber, BigDecimal amount) {}

    public void transfer(
        String fromAccountNumber, 
        String toAccountNubmer, 
        BigDecimal amount
    ) {}

    public List<Transaction> getAccountTransactionHistory(String accountNumber) {
        return null;
    }
}
