package com.doj0;

import com.doj0.service.Bank;
import com.doj0.ui.BankMenu;

/**
 * Hello world!
 *
 */
public class Main 
{
    public static void main( String[] args )
    {
        Bank bank = new Bank();
        BankMenu menu = new BankMenu(bank);

        menu.start();
    }
}
