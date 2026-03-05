package com.jsp.mapping.ManyToOne;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Driver {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("dev");

        EntityManager em = emf.createEntityManager();

        EntityTransaction et = em.getTransaction();

        // ORDER
        Order order = new Order();
        order.setName("Srini");
        order.setOrderDetails(
                "Srini ordered 2 iPhone 17 Pro Max and 1 MacBook");

        // PRODUCT 1
        Product product1 = new Product();
        product1.setProductName("iPhone 17 Pro Max");
        product1.setProductPrice(123500.00);
        product1.setOrder(order);

        // PRODUCT 2
        Product product2 = new Product();
        product2.setProductName("MacBook");
        product2.setProductPrice(500000.00);
        product2.setOrder(order);

        et.begin();

        em.persist(order);
        em.persist(product1);
        em.persist(product2);

        et.commit();

        em.close();
        emf.close();

        System.out.println("Data Inserted Successfully");
    }
}