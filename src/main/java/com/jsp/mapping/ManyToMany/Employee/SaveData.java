package com.jsp.mapping.ManyToMany.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.ArrayList;
import java.util.List;

public class SaveData {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("dev");

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();

        Project p1 = new Project();
        p1.setProjectId(1);
        p1.setProjectName("Banking App");

        Project p2 = new Project();
        p2.setProjectId(2);
        p2.setProjectName("Ecommerce App");

        List<Project> projects = new ArrayList<>();
        projects.add(p1);
        projects.add(p2);

        Employee e = new Employee();
        e.setEmpId(101);
        e.setEmpName("Srini");
        e.setProjects(projects);

        em.persist(e);

        tx.commit();
    }
}