package com.jsp.mapping.ManyToOne.Movie;

import jakarta.persistence.*;

@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "movie_sq")

    private int movieId;

    private String movieName;
    private String director;

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public String getMoiveName() {
        return movieName;
    }

    public void setMoiveName(String moiveName) {
        this.movieName = moiveName;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "movieId=" + movieId +
                ", movieName='" + movieName + '\'' +
                ", director='" + director + '\'' +
                '}';
    }
}
