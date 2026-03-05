package com.jsp.mapping.OneToManyUnidirection.Bank;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;

public class Driver {


    public static void main(String[] args) {

        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction entityTransaction = entityManager.getTransaction();

        Account account1 = new Account();
        account1.setName("Srini");
        account1.setBalence(200000);

        Account account2 = new Account();
        account2.setName("Abhi");
        account2.setBalence(25400000);

        Account account3 = new Account();
        account3.setName("Pavan");
        account3.setBalence(525255285);

        List<Account> accounts= new ArrayList<Account>();
        accounts.add(account1);
        accounts.add(account2);
        accounts.add(account3);

        Bank bank = new Bank();
        bank.setId();
        bank.setName("HDFC");
        bank.setBranch("TUMKUR");
        bank.setAccounts(accounts);

        entityTransaction.begin();
        entityManager.persist(account1);
        entityManager.persist(account2);
        entityManager.persist(account3);
        entityManager.persist(bank);
        entityTransaction.commit();

        System.out.println("Account  DATA has been Added");

    }
}
