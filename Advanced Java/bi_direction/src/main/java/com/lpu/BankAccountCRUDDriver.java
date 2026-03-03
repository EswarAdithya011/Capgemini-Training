package com.lpu;

import OneToManyBidirectional.*;
import java.util.*;

public class BankAccountCRUDDriver {

    public static void main(String[] args) {

        BankAccountCRUD crud = new BankAccountCRUDImp();

        // ===== CREATE BANK =====
        Bank b = new Bank();
        b.setId(1051);
        b.setName("SBI");
        b.setLocation("Hyderabad");

        crud.saveBank(b);

        // ===== ADD ACCOUNT =====
        Account a1 = new Account();
        a1.setId(1111);
        a1.setName("Raja");
        a1.setBalance(5000);

        crud.assignAccountToBank(1011, a1);

        // ===== FETCH BANK =====
        Bank bank = crud.findBankByID(1111);
        System.out.println(bank.getName());

        // ===== FETCH ACCOUNTS =====
        List<Account> list = crud.findAllAccountsInBank(1011);

        for (Account a : list) {
            System.out.println(a.getName());
        }

        // ===== UPDATE =====
        crud.updateBank(101);
    }
}
