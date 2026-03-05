package com.jsp.generatedValue;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Driver {
    public static void main(String[] args) {

        EntityManagerFactory entityManagerFactory  =Persistence.createEntityManagerFactory("dev");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        EntityTransaction entityTransaction = entityManager.getTransaction();

        Sit sit = new Sit();
        sit.setName("Siddaganga");
        sit.setLocation("Tumkur");

        entityTransaction.begin();

        entityManager.persist(sit);

        entityTransaction.commit();

    }

}
