package com.doj0.model;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.doj0.exception.InsufficientFundsException;
import com.doj0.service.Bank;

public class BankAccountTest {

    @Test 
    public void depositShouldIncreaseBalance() {
        BankAccount account = new BankAccount(
            "100001", 
            "John Doe", 
            new BigDecimal(5000)
        );

        account.deposit(new BigDecimal(1000));

        assertEquals(
            new BigDecimal(6000),
            account.getBalance()
        );
    }

    @Test
    public void withdrawShouldThrowExceptionWhenInsufficentFunds() {
        BankAccount account = new BankAccount(
            "100001", 
            "John Doe", 
            new BigDecimal(5000)
        );

        assertThrows(
            InsufficientFundsException.class,
            () -> account.withdraw(new BigDecimal(10000))
        );
    }

  
@Test
public void transferShouldUpdateBothAccountBalances() {

    Bank bank = new Bank();

    BankAccount from = bank.createAccount(
        "John Doe",
        new BigDecimal("5000.00")
    );

    BankAccount to = bank.createAccount(
        "Jane Doe",
        new BigDecimal("5000.00")
    );

    bank.transfer(
        from.getAccountNumber(),
        to.getAccountNumber(),
        new BigDecimal("2000.00")
    );

    assertEquals(
        0,
        new BigDecimal("3000.00").compareTo(from.getBalance())
    );

    assertEquals(
        0,
        new BigDecimal("7000.00").compareTo(to.getBalance())
    );
}

}
