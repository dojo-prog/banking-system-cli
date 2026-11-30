package com.doj0.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private String accountNumber; 
    private String accountHolder; 
    private BigDecimal balance; 
    private List<Transaction> transactions;

    public BankAccount(String accountNumber, String accountHolder) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        transactions = new ArrayList<>();
    }

    public void deposit() {}
    public void withdraw() {}
    public void getBalance() {}

    public List<Transaction> getTransactions() {
        return null;
    }
}
