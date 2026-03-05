package com.jsp.mapping.ManyToOne;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FindOrder {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory= Persistence.createEntityManagerFactory("dev");
        EntityManager entityManager=entityManagerFactory.createEntityManager();

        Product product = entityManager.find(Product.class,2);
        if(product!=null){
            System.out.println(product.getProductName());
            System.out.println(product.getProductPrice());
        }

        Order order = new Order();
        if(order!=null){
            System.out.println(order);
        }
        else {
            System.out.println("Order not found");
        }
    }
}
