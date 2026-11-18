package com.lucy.cinema_api;

import jakarta.persistence.*;

@Entity // says "this class is a database table"
@Table(name = "movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movie_id")
    private Integer movieId;

    private String title;
    private String genre;
    private Integer duration;

    @Column(name = "age_rating")
    private String ageRating;

    public Movie() {
    }

    public Integer getMovieId() {
        return movieId;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public Integer getDuration() {
        return duration;
    }

    public String getAgeRating() {
        return ageRating;
    }
}
