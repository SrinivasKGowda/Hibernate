package com.jsp.mapping.ManyTomanyBidirectional;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

import java.util.List;

@Entity
public class Kactor {

    @Id
    private int aId;
    private String name;
    private int age;
    private String instaId;


    @ManyToMany(mappedBy = "kactors")
    private List<Kmovie> kmovies;

    public int getaId() {
        return aId;
    }

    public void setaId(int aId) {
        this.aId = aId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getInstaId() {
        return instaId;
    }

    public void setInstaId(String instaId) {
        this.instaId = instaId;
    }

    public List<Kmovie> getKmovies() {
        return kmovies;
    }

    public void setKmovies(List<Kmovie> kmovies) {
        this.kmovies = kmovies;
    }
}
