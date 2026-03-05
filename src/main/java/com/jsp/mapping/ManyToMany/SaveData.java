package com.jsp.mapping.ManyToMany;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;

public class SaveData {
    public static void main(String[] args) {

        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        EntityTransaction entityTransaction = entityManager.getTransaction();

        entityTransaction.begin();

        Subjects subjects1 = new Subjects();
        subjects1.setSubCode(101);
        subjects1.setSubName("Java");


        Subjects subjects2 = new Subjects();
        subjects2.setSubCode(102);
        subjects2.setSubName("SQL");

        Subjects subjects3 = new Subjects();
        subjects3.setSubCode(103);
        subjects3.setSubName("WEB TECH");

        List<Subjects> subjects = new ArrayList<Subjects>();
        subjects.add(subjects1);
        subjects.add(subjects2);
        subjects.add(subjects3);

        Students students = new Students();
        students.setName("Srini");
        students.setAge(24);
        students.setUsn(112);
        students.setSubjects(subjects);

        entityManager.persist(students);
        entityTransaction.commit();


    }
}
