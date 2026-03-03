package com.lpu;

import jakarta.persistence.*;
import java.util.*;

import OneToManyBidirectional.Bank;
import OneToManyBidirectional.Account;

public class BankAccountCRUDImp implements BankAccountCRUD {

    EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("dev");

    // ================= SAVE BANK =================
    @Override
    public void saveBank(Bank bank) {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        et.begin();
        em.persist(bank);
        et.commit();

        em.close();
        System.out.println("Bank saved successfully");
    }

    // ================= UPDATE BANK =================
    @Override
    public void updateBank(int id) {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Bank bank = em.find(Bank.class, id);

        if (bank != null) {
            et.begin();
            bank.setLocation("Updated Location");
            et.commit();
            System.out.println("Bank updated");
        } else {
            System.out.println("Bank not found");
        }

        em.close();
    }

    // ================= FIND BANK BY ID =================
    @Override
    public Bank findBankByID(int id) {

        EntityManager em = emf.createEntityManager();

        Bank bank = em.find(Bank.class, id);

        // Load accounts while session is open
        if (bank != null && bank.getAccounts() != null) {
            bank.getAccounts().size();
        }

        em.close();
        return bank;
    }

    // ================= FIND BANK BY NAME =================
    @Override
    public Bank findBankByName(String name) {

        EntityManager em = emf.createEntityManager();

        TypedQuery<Bank> query =
                em.createQuery(
                        "select b from Bank b where b.name = :nm",
                        Bank.class
                );

        query.setParameter("nm", name);

        List<Bank> list = query.getResultList();

        em.close();

        if (!list.isEmpty())
            return list.get(0);

        return null;
    }

    // ================= ASSIGN SINGLE ACCOUNT =================
    @Override
    public void assignAccountToBank(int bankId, Account newAccount) {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Bank bank = em.find(Bank.class, bankId);

        if (bank != null) {

            et.begin();

            newAccount.setBank(bank);   // owning side
            em.persist(newAccount);

            List<Account> accounts = bank.getAccounts();
            if (accounts == null) {
                accounts = new ArrayList<>();
            }
            accounts.add(newAccount);
            bank.setAccounts(accounts);

            et.commit();

            System.out.println("Account assigned to bank");
        } else {
            System.out.println("Bank not found");
        }

        em.close();
    }

    // ================= ASSIGN MULTIPLE ACCOUNTS =================
    @Override
    public void assignAccountToBank(int bankId, List<Account> accounts) {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Bank bank = em.find(Bank.class, bankId);

        if (bank != null) {

            et.begin();

            for (Account acc : accounts) {
                acc.setBank(bank);     // owning side
                em.persist(acc);
            }

            bank.setAccounts(accounts);

            et.commit();

            System.out.println("Multiple accounts assigned");
        }

        em.close();
    }

    // ================= FIND ALL ACCOUNTS IN BANK =================
    @Override
    public List<Account> findAllAccountsInBank(int bankId) {

        EntityManager em = emf.createEntityManager();

        Bank bank = em.find(Bank.class, bankId);

        if (bank != null) {
            List<Account> list = bank.getAccounts();
            em.close();
            return list;
        }

        em.close();
        return new ArrayList<>();
    }
}
