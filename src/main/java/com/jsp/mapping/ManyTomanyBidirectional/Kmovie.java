package com.jsp.mapping.ManyTomanyBidirectional;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Kmovie {

    @Id
    private int movieId;
    private String movieName;
    private int budget;

    @ManyToMany
    @JoinTable(joinColumns = @JoinColumn(name = "myMovieId"),inverseJoinColumns = @JoinColumn(name = "myActorId"))
    private List<Kactor> kactors;

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public int getBudget() {
        return budget;
    }

    public void setBudget(int budget) {
        this.budget = budget;
    }

    public List<Kactor> getKactors() {
        return kactors;
    }

    public void setKactors(List<Kactor> kactors) {
        this.kactors = kactors;
    }
}
