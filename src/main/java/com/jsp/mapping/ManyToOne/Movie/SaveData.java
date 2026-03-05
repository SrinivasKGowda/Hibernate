package com.jsp.mapping.ManyToOne.Movie;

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
        Movie movie = new Movie();
        movie.setMoiveName("Srini's Story");
        movie.setDirector("Srini");

        Review review = new Review();
        review.setReviewerName("srini");
        review.setComment("Super Movie");
        review.setRatings(4.99);
        review.setMovie(movie);


        Review review1 = new Review();
        review1.setReviewerName("shiv");
        review1.setComment("Sakat Movie");
        review1.setRatings(4.85);
        review1.setMovie(movie);


        entityManager.persist(movie);
        entityManager.persist(review);
        entityManager.persist(review1);
        entityTransaction.commit();

        entityManager.close();
        entityManagerFactory.close();
    }
}
