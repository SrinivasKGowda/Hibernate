package com.jsp.mapping.OneToManyUnidirection.Bank;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FetchDetails {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        Bank bank = entityManager.find(Bank.class,1);
        if(bank!=null){
            System.out.println(bank.getId());
            System.out.println(bank.getName());
            System.out.println(bank.getBranch());

            for (Account account : bank.getAccounts()){
                System.out.println(account);
            }

        }
    }
}
