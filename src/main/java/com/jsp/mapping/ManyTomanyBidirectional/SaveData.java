package com.jsp.mapping.ManyTomanyBidirectional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;

public class SaveData {

    public static void main(String[] args) {

        EntityManagerFactory entityManagerFactory =
                Persistence.createEntityManagerFactory("dev");

        EntityManager entityManager =
                entityManagerFactory.createEntityManager();

        EntityTransaction entityTransaction =
                entityManager.getTransaction();

        entityTransaction.begin();

        Kmovie kmovie = new Kmovie();
        kmovie.setMovieId(1);
        kmovie.setBudget(50);
        kmovie.setMovieName("Suryavamsha");

        Kactor kactor1 = new Kactor();
        kactor1.setaId(101);
        kactor1.setName("Vishnuvardhan");
        kactor1.setAge(55);
        kactor1.setInstaId("vishnu");

        Kactor kactor2 = new Kactor();
        kactor2.setaId(102);
        kactor2.setName("Yash");
        kactor2.setAge(35);
        kactor2.setInstaId("urYash");

        // Movie list for actors
        List<Kmovie> movieList = new ArrayList<>();
        movieList.add(kmovie);

        // Actor list for movie
        List<Kactor> actorList = new ArrayList<>();
        actorList.add(kactor1);
        actorList.add(kactor2);

        // Set relationships
        kmovie.setKactors(actorList);

        kactor1.setKmovies(movieList);
        kactor2.setKmovies(movieList);

        // Persist
        entityManager.persist(kmovie);
        entityManager.persist(kactor1);
        entityManager.persist(kactor2);

        entityTransaction.commit();
    }
}