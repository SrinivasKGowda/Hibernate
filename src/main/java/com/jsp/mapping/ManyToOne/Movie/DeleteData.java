package com.jsp.mapping.ManyToOne.Movie;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class DeleteData {
    public static void main(String[] args) {

        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction entityTransaction =entityManager.getTransaction();


        entityTransaction.begin();

        Review review = entityManager.find(Review.class,8);
        if(review!=null){
            entityManager.remove(review);
        }
        entityTransaction.commit();
    }
}
