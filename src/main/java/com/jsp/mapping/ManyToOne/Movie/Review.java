package com.jsp.mapping.ManyToOne.Movie;

import jakarta.persistence.*;

@Entity
@Table(name = "my_movie_Review")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "review_sq")
    @SequenceGenerator(allocationSize = 1,initialValue = 1,name = "review_sq")
    private int reviewId;

    private String reviewerName;
    private String comment;
    private double ratings;

    @ManyToOne
    private Movie movie;

    public int getReviewId() {
        return reviewId;
    }

    public void setReviewId(int reviewId) {
        this.reviewId = reviewId;
    }

    public String getReviewerName() {
        return reviewerName;
    }

    public void setReviewerName(String reviewerName) {
        this.reviewerName = reviewerName;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public double getRatings() {
        return ratings;
    }

    public void setRatings(double ratings) {
        this.ratings = ratings;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    @Override
    public String toString() {
        return "Review{" +
                "reviewId=" + reviewId +
                ", reviewerName='" + reviewerName + '\'' +
                ", comment='" + comment + '\'' +
                ", ratings=" + ratings +
                ", movie=" + movie +
                '}';
    }
}

