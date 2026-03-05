package com.jsp.mapping.OneToManyUnidirection.Collage;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;

public class Driver {

    public static void main(String[] args) {


    EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
    EntityManager entityManager = entityManagerFactory.createEntityManager();

    EntityTransaction entityTransaction = entityManager.getTransaction();

    Branch branch1 = new Branch();
    branch1.setBranchName("EIE");
    branch1.setNumberOfStudents(65);

    Branch branch2 = new Branch();
    branch2.setBranchName("ISC");
    branch2.setNumberOfStudents(162);


        Branch branch3 = new Branch();
        branch3.setBranchName("CSE");
        branch3.setNumberOfStudents(162);



        Collage collage = new Collage();
        collage.getCollageCode();
        collage.setCollageName("SIT TUMKUR");
        collage.setAddress("TUMKUR");
        collage.getBranches().add(branch1);
        collage.getBranches().add(branch2);
        collage.getBranches().add(branch3);
        collage.setBranches(collage.getBranches());

        entityTransaction.begin();
//        entityManager.persist(branch1);
//        entityManager.persist(branch2);
//        entityManager.persist(branch3);
        entityManager.persist(collage);
        entityTransaction.commit();





    }
}
