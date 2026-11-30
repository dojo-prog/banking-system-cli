package com.doj0.ui;

import java.util.Scanner;

import com.doj0.service.Bank;

public class BankMenu {
    
    private Bank bank; 
    private Scanner scanner; 

    public BankMenu(Bank bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    public void start() {}

}

/*
    Actions: 
    1. createAccount
    2. viewAllAccounts
    3. deposit
    4. withdraw
    5. transfer
    6. viewTransactionHistory
    7. exit
*/