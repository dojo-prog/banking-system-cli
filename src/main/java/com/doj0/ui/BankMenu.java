package com.doj0.ui;

import java.math.BigDecimal;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import javax.security.auth.login.AccountNotFoundException;

import com.doj0.enums.TransactionType;
import com.doj0.exception.InsufficientFundsException;
import com.doj0.model.BankAccount;
import com.doj0.model.Transaction;
import com.doj0.service.Bank;

public class BankMenu {
    
    private Bank bank; 
    private Scanner scanner; 

    public BankMenu(Bank bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean running = true;

        while (running) {
            displayMenu();

            try {
                System.out.print("Choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> handleCreateAccount();
                    case 2 -> handleViewAllAccounts();
                    case 3 -> handleDeposit();
                    case 4 -> handleWithdrawal();
                    case 5 -> handleTransfer();
                    case 6 -> handleViewTransactionHistory();
                    case 7 -> {
                        System.out.println("\nThank you for doing business with us!\n");
                        running = false;
                    }
                    default -> {
                        throw new InputMismatchException();
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("\nInvalid choice. Choose between 1-7\n");
            }
        }
    }

    public void displayMenu() {
        System.out.println("""

        ================================================
                    WELCOME TO DOJO BANK CLI
                        Pick an option below: 
        ================================================
        
            1. Create Account
            2. View All Acounts
            3. Deposit
            4. Withdraw
            5. Transfer
            6. View Transaction History
            7. Exit

        ================================================
        """);
    }

    public void handleCreateAccount() {
        System.out.println("\n===========================");
        System.out.println("      ACCOUNT CREATION       ");
        System.out.println("===========================\n");

        System.out.print("Enter Holder Name: ");
        String holderName = scanner.nextLine();

        BankAccount newAcct = bank.createAccount(holderName);

        System.out.println("\n=============================================");
        System.out.println("        Account successfully created!       \n");
        System.out.println(" Account Holder: " + holderName);
        System.out.println(" Account Number: " + newAcct.getAccountNumber() + "\n");
        System.out.println("=============================================\n");
    }

    public void handleViewAllAccounts() {
        List<BankAccount> accounts = bank.getAllAccounts();

        System.out.println("\n===========================");
        System.out.println("         ACCOUNTS            ");
        System.out.println("===========================\n");

        for (int i = 0; i < accounts.size(); i++) {
            BankAccount account = accounts.get(i);

            System.out.println(
                "Account No: " + 
                account.getAccountNumber() + 
                ", " + 
                "Account Holder: " + 
                account.getAccountHolder()
            );
        }
        System.out.println("\n===========================\n");
    }

    public void handleDeposit() {
        System.out.println("\n===========================");
        System.out.println("         DEPOSIT            ");
        System.out.println("===========================\n");

        
        try {
            System.out.print("Enter account number: ");
            String accountNumber = scanner.nextLine();

            BankAccount account = bank.findAccount(accountNumber);
            BigDecimal curBalance = account.getBalance();

            System.out.print("Enter deposit amount: ");
            Long amount = scanner.nextLong();
            scanner.nextLine();
            
            BigDecimal bdAmount = new BigDecimal(amount);

            account.deposit(bdAmount);

            account.createTransaction(TransactionType.DEPOSIT, bdAmount);

            System.out.println("\n=============================================");
            System.out.println("              Deposit Successful!");
            System.out.printf(" Account Number:    %s%n", account.getAccountNumber());
            System.out.printf(" Account Holder:    %s%n", account.getAccountHolder());
            System.out.printf(" Previous Balance:  %s%n", curBalance);
            System.out.printf(" New Balance:       %s%n", account.getBalance());
            System.out.println("=============================================\n");
        } 
        catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid input");
        }
    }

    public void handleWithdrawal() {
        System.out.println("\n===========================");
        System.out.println("         WITHDRAWAL            ");
        System.out.println("===========================\n");

        try {
            System.out.print("Enter account number: ");
            String accountNumber = scanner.nextLine();

            BankAccount account = bank.findAccount(accountNumber);
            BigDecimal curBalance = account.getBalance();

            System.out.print("Enter deposit amount: ");
            Long amount = scanner.nextLong();
            
            BigDecimal bdAmount = new BigDecimal(amount);

            account.withdraw(bdAmount);
            account.createTransaction(TransactionType.WITHDRAW, bdAmount);

            System.out.println("\n=============================================");
            System.out.println("             Withdrawal Successful!");
            System.out.printf(" Account Number:    %s%n", account.getAccountNumber());
            System.out.printf(" Account Holder:    %s%n", account.getAccountHolder());
            System.out.printf(" Previous Balance:  %s%n", curBalance);
            System.out.printf(" New Balance:       %s%n", account.getBalance());
            System.out.println("=============================================\n");
        } 
        catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }
        catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }

    public void handleTransfer() {
        try {
            System.out.print("Enter account number: ");
            String accountNumber = scanner.nextLine();

            BankAccount account = bank.findAccount(accountNumber);
            BigDecimal curBalance = account.getBalance();

            System.out.print("Enter deposit amount: ");
            Long amount = scanner.nextLong();
            
            scanner.nextLine();

            System.out.print("Enter account number to transfer to: ");
            String toAccountNumber = scanner.nextLine();

            BankAccount toAccount = bank.findAccount(accountNumber);

            BigDecimal bdAmount = new BigDecimal(amount);

            bank.transfer(
                accountNumber, 
                toAccountNumber, 
                bdAmount
            );
            account.createTransaction(TransactionType.TRANSFER, bdAmount);

            System.out.println("\n=============================================");
            System.out.println("              Transfer Successful!");
            System.out.printf(" Account Number:    %s%n", account.getAccountNumber());
            System.out.printf(" Account Holder:    %s%n", account.getAccountHolder());
            System.out.printf(" Previous Balance:  %s%n", curBalance);
            System.out.printf(" New Balance:       %s%n", account.getBalance());
            System.out.printf(" Receiver Account Number:    %s%n", toAccount.getAccountNumber());
            System.out.printf(" Receiver Account Holder:    %s%n", toAccount.getAccountNumber());
            System.out.println("=============================================\n");
        } 
        catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid input");
        }
    }

    public void handleViewTransactionHistory() {
        System.out.println("\n===========================");
        System.out.println("     Transaction History");
        System.out.println("===========================\n");

        try {
            System.out.print("Enter account number: ");
        
            BankAccount account = bank.findAccount(scanner.nextLine());

            List<Transaction> transactions = account.getTransactions();

            for (Transaction transaction : transactions) {
                System.out.printf("Id:           $s%n", transaction.geTransactionId());
                System.out.printf("Type:         $s%n", transaction.getTransactionType());
                System.out.printf("Amount:       $s%n", transaction.getAmount());
                System.out.printf("Timestamp:    $s%n", transaction.getTimeStamp());
                System.out.println();
            }
            System.out.println("===========================");
        } 
        catch (AccountNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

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