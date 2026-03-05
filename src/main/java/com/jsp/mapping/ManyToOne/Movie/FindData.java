package com.jsp.mapping.ManyToOne.Movie;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FindData {
    public static void main(String[] args) {

        EntityManagerFactory entityManagerFactory= Persistence.createEntityManagerFactory("dev");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        Review review = entityManager.find(Review.class,8);
        if(review!=null){
            System.out.println(review.getComment());
            System.out.println(review.getReviewerName());

            Movie movie= review.getMovie();
            System.out.println(movie.getMoiveName());
        }
        else {
            System.out.println("movie is not found");
        }
    }
}
