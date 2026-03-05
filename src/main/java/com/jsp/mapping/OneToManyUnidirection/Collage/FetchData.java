package com.jsp.mapping.OneToManyUnidirection.Collage;


import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FetchData {
    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        Collage collage = entityManager.find(Collage.class,112);
        if(collage!=null){
            System.out.println(collage.getCollageName());
            System.out.println(collage.getCollageCode());
            System.out.println(collage.getAddress());

            for (Branch branch : collage.getBranches()){
                System.out.println(branch);

            }
        }
    }
}
