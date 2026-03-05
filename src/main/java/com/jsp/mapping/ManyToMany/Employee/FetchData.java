package com.jsp.mapping.ManyToMany.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class FetchData {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("dev");

        EntityManager em = emf.createEntityManager();

        Employee e = em.find(Employee.class,101);

        System.out.println(e.getEmpName());

        e.getProjects().forEach(p ->
                System.out.println(p.getProjectName()));
    }
}