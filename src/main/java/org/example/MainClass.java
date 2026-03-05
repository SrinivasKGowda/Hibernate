package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class MainClass {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");

        EntityManager entityManager = entityManagerFactory.createEntityManager();

        EntityTransaction transaction = entityManager.getTransaction();

        RestoBar restoBar = new RestoBar();
        restoBar.setId(101);
        restoBar.setName("Srini's");
        restoBar.setLocation("Bengaluru");
        restoBar.setMenu("NON-VEG");
        restoBar.setMobileNum(101010120);
        restoBar.setOrder("Biriyani");

//        Car car = new Car();
//        car.setName("BMW");
//        car.setPrice(100000);

        transaction.begin();
        entityManager.persist(restoBar);
        transaction.commit();

        System.out.println("Data Inserted");
    }
}