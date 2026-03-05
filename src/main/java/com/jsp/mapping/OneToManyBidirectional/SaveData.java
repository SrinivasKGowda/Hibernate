package com.jsp.mapping.OneToManyBidirectional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import java.util.HashSet;
import java.util.Set;

public class SaveData {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        et.begin();

        BankHdfc bankHdfc = new BankHdfc();
        bankHdfc.setBankName("HDFC");
        bankHdfc.setAddress("TUMKUR");

        AccountHdfc account1 = new AccountHdfc();
        account1.setName("Srini");
        account1.setBalence(25700.2);

        AccountHdfc account2 = new AccountHdfc();
        account2.setName("Pavan");
        account2.setBalence(15880.2);

        // link account → bank
        account1.setBankHdfc(bankHdfc);
        account2.setBankHdfc(bankHdfc);

        Set<AccountHdfc> accounts = new HashSet<>();
        accounts.add(account1);
        accounts.add(account2);

        // link bank → accounts
        bankHdfc.setAccountHdfcs(accounts);

        em.persist(bankHdfc);

        et.commit();

        System.out.println("Data Saved Successfully");
    }
}