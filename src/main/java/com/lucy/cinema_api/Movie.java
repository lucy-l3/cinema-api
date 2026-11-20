package com.lucy.cinema_api;

import jakarta.persistence.*;

/* java's picture of one row in the movies table
 * The table has title, genre, duration and so on,
 * so the class is matching fields. The annotations
 * (@Entity, @Column) tell Spring which class maps
 * to which table and which field maps to which column.
 * Without it, Spring wouldnt know what a row looks like,
 * and its why no code was written to turn rows into objects */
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
