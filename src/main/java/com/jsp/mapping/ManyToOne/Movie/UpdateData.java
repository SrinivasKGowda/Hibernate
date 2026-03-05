package com.jsp.mapping.ManyToOne.Movie;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class UpdateData {
    public static void main(String[] args) {

        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        EntityTransaction entityTransaction = entityManager.getTransaction();

        entityTransaction.begin();
        Review review = entityManager.find(Review.class,7);
                if(review!=null){
                    review.setRatings(5.00);
                    review.setComment("its super movie");
                }

                entityTransaction.commit();
    }
}
