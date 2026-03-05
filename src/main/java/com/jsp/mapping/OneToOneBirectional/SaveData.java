package com.jsp.mapping.OneToOneBirectional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class SaveData {

    public static void main(String[] args) {

        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction entityTransaction = entityManager.getTransaction();

        entityTransaction.begin();

        Car car = new Car();
        car.setBrand("BMW");
        car.setColor("BLACK");

        Engine engine = new Engine();
        engine.setCc(250);
        engine.setModel(3000);

        car.setEngine(engine);
        engine.setCar(car);

        // Save only owner side
        entityManager.persist(car);
        entityManager.persist(engine);

        entityTransaction.commit();

        System.out.println("Data saved successfully");
    }
}