package com.doj0.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.doj0.exception.AccountNotFoundException;
import com.doj0.model.BankAccount;

public class BankTest {
    private Bank bank; 

    @BeforeEach 
    void setup() {
        bank = new Bank();
    }

    @Test 
    public void createAccountShouldRegisterNewAccount() {
        BankAccount account = bank.createAccount(
            "John Doe",
            new BigDecimal("5000.00")
        );

        assertNotNull(account);
        assertEquals("John Doe", account.getAccountHolder());
        assertEquals(
            new BigDecimal("5000.00"),
            account.getBalance()
        );
    }

       @Test
    void findAccountShouldReturnExistingAccount() {

        BankAccount createdAccount = bank.createAccount(
            "John Doe",
            new BigDecimal("5000.00")
        );

        BankAccount foundAccount = bank.findAccount(
            createdAccount.getAccountNumber()
        );

        assertSame(createdAccount, foundAccount);
    }

    @Test
    void findAccountShouldThrowExceptionWhenAccountDoesNotExist() {

        assertThrows(
            AccountNotFoundException.class,
            () -> bank.findAccount("999999")
        );
    }

    @Test
    void depositShouldIncreaseAccountBalance() {

        BankAccount account = bank.createAccount(
            "John Doe",
            new BigDecimal("5000.00")
        );

        bank.deposit(
            account.getAccountNumber(),
            new BigDecimal("1000.00")
        );

        assertEquals(
            0,
            new BigDecimal("6000.00").compareTo(account.getBalance())
        );
    }

    @Test
    void withdrawShouldDecreaseAccountBalance() {

        BankAccount account = bank.createAccount(
            "John Doe",
            new BigDecimal("5000.00")
        );

        bank.withdraw(
            account.getAccountNumber(),
            new BigDecimal("1000.00")
        );

        assertEquals(
            0,
            new BigDecimal("4000.00").compareTo(account.getBalance())
        );
    }
}
